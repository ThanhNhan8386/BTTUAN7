// Danh sách tên đăng nhập đã tồn tại (giả lập)
const existingUsernames = ['admin', 'user123', 'shopvn', 'test'];

// Danh sách email đã đăng ký (giả lập)
const existingEmails = ['admin@shopvn.vn', 'user@example.com', 'test@shopvn.vn'];

// Danh sách mã giới thiệu hợp lệ (giả lập)
const validReferralCodes = ['SHOPVN01', 'WELCOME1', 'NEWUSER2', 'PROMO123'];

// Lấy các elements
const form = document.getElementById('registerForm');
const registerBtn = document.getElementById('registerBtn');
const loginBtn = document.getElementById('loginBtn');
const modal = document.getElementById('termsModal');
const viewTermsLink = document.getElementById('viewTerms');
const closeModal = document.querySelector('.close');

// Validation functions
function validateFullName(name) {
    const regex = /^[a-zA-ZÀ-ỹ\s]{2,50}$/;
    return regex.test(name.trim());
}

function validateUsername(username) {
    const regex = /^[a-z][a-z0-9_]{4,19}$/;
    return regex.test(username) && !existingUsernames.includes(username);
}

function validateEmail(email) {
    const regex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return regex.test(email) && !existingEmails.includes(email);
}

function validatePhone(phone) {
    const regex = /^0\d{9}$/;
    return regex.test(phone);
}

function validatePassword(password) {
    const hasUpperCase = /[A-Z]/.test(password);
    const hasLowerCase = /[a-z]/.test(password);
    const hasNumbers = /\d/.test(password);
    const hasSpecialChar = /[!@#$%^&*(),.?":{}|<>]/.test(password);
    const validLength = password.length >= 8 && password.length <= 32;
    
    return hasUpperCase && hasLowerCase && hasNumbers && hasSpecialChar && validLength;
}

function validateBirthDate(dateStr) {
    if (!dateStr) return true; // Không bắt buộc
    
    const regex = /^(\d{2})\/(\d{2})\/(\d{4})$/;
    const match = dateStr.match(regex);
    
    if (!match) return false;
    
    const day = parseInt(match[1]);
    const month = parseInt(match[2]);
    const year = parseInt(match[3]);
    
    const date = new Date(year, month - 1, day);
    if (date.getDate() !== day || date.getMonth() !== month - 1 || date.getFullYear() !== year) {
        return false;
    }
    
    const today = new Date();
    const age = today.getFullYear() - year;
    const monthDiff = today.getMonth() - (month - 1);
    const dayDiff = today.getDate() - day;
    
    let actualAge = age;
    if (monthDiff < 0 || (monthDiff === 0 && dayDiff < 0)) {
        actualAge--;
    }
    
    return actualAge >= 16 && actualAge < 100;
}

function validateReferralCode(code) {
    if (!code) return true; // Không bắt buộc
    
    const regex = /^[A-Z0-9]{8}$/;
    return regex.test(code) && validReferralCodes.includes(code);
}

// Show error message
function showError(fieldId, message) {
    const errorElement = document.getElementById(fieldId + 'Error');
    const inputElement = document.getElementById(fieldId);
    
    errorElement.textContent = message;
    inputElement.classList.add('error');
    inputElement.classList.remove('valid');
}

// Show success
function showSuccess(fieldId) {
    const errorElement = document.getElementById(fieldId + 'Error');
    const inputElement = document.getElementById(fieldId);
    
    errorElement.textContent = '';
    inputElement.classList.remove('error');
    inputElement.classList.add('valid');
}

// Validate individual field
function validateField(fieldId) {
    const field = document.getElementById(fieldId);
    const value = field.value.trim();
    
    switch (fieldId) {
        case 'fullName':
            if (!value) {
                showError(fieldId, 'Họ và tên là bắt buộc');
                return false;
            }
            if (!validateFullName(value)) {
                showError(fieldId, 'Họ và tên chỉ chứa chữ cái và dấu cách, độ dài 2-50 ký tự');
                return false;
            }
            showSuccess(fieldId);
            return true;
            
        case 'username':
            if (!value) {
                showError(fieldId, 'Tên đăng nhập là bắt buộc');
                return false;
            }
            if (!validateUsername(value)) {
                if (existingUsernames.includes(value)) {
                    showError(fieldId, 'Tên đăng nhập đã tồn tại');
                } else {
                    showError(fieldId, 'Tên đăng nhập phải bắt đầu bằng chữ cái, chỉ chứa chữ thường, số, dấu gạch dưới, độ dài 5-20 ký tự');
                }
                return false;
            }
            showSuccess(fieldId);
            return true;
            
        case 'email':
            if (!value) {
                showError(fieldId, 'Email là bắt buộc');
                return false;
            }
            if (!validateEmail(value)) {
                if (existingEmails.includes(value)) {
                    showError(fieldId, 'Email đã được đăng ký');
                } else {
                    showError(fieldId, 'Email không đúng định dạng');
                }
                return false;
            }
            showSuccess(fieldId);
            return true;
            
        case 'phone':
            if (!value) {
                showError(fieldId, 'Số điện thoại là bắt buộc');
                return false;
            }
            if (!validatePhone(value)) {
                showError(fieldId, 'Số điện thoại phải bắt đầu bằng 0 và gồm 10 chữ số');
                return false;
            }
            showSuccess(fieldId);
            return true;
            
        case 'password':
            if (!value) {
                showError(fieldId, 'Mật khẩu là bắt buộc');
                return false;
            }
            if (!validatePassword(value)) {
                showError(fieldId, 'Mật khẩu phải có 8-32 ký tự, bao gồm chữ hoa, chữ thường, số và ký tự đặc biệt');
                return false;
            }
            showSuccess(fieldId);
            return true;
            
        case 'confirmPassword':
            const password = document.getElementById('password').value;
            if (!value) {
                showError(fieldId, 'Xác nhận mật khẩu là bắt buộc');
                return false;
            }
            if (value !== password) {
                showError(fieldId, 'Mật khẩu xác nhận không khớp');
                return false;
            }
            showSuccess(fieldId);
            return true;
            
        case 'birthDate':
            if (value && !validateBirthDate(value)) {
                showError(fieldId, 'Ngày sinh không hợp lệ hoặc tuổi không từ 16-99');
                return false;
            }
            showSuccess(fieldId);
            return true;
            
        case 'referralCode':
            if (value && !validateReferralCode(value)) {
                showError(fieldId, 'Mã giới thiệu không hợp lệ (8 ký tự chữ hoa và số)');
                return false;
            }
            showSuccess(fieldId);
            return true;
    }
    
    return true;
}

// Check if form is valid
function checkFormValidity() {
    const requiredFields = ['fullName', 'username', 'email', 'phone', 'password', 'confirmPassword'];
    const agreeTerms = document.getElementById('agreeTerms').checked;
    
    let allValid = true;
    
    // Check required fields
    for (const fieldId of requiredFields) {
        const field = document.getElementById(fieldId);
        if (!field.value.trim() || field.classList.contains('error')) {
            allValid = false;
            break;
        }
    }
    
    // Check terms agreement
    if (!agreeTerms) {
        allValid = false;
    }
    
    registerBtn.disabled = !allValid;
}

// Add event listeners
document.getElementById('fullName').addEventListener('blur', () => {
    validateField('fullName');
    checkFormValidity();
});

document.getElementById('username').addEventListener('blur', () => {
    validateField('username');
    checkFormValidity();
});

document.getElementById('email').addEventListener('blur', () => {
    validateField('email');
    checkFormValidity();
});

document.getElementById('phone').addEventListener('blur', () => {
    validateField('phone');
    checkFormValidity();
});

document.getElementById('password').addEventListener('blur', () => {
    validateField('password');
    checkFormValidity();
});

document.getElementById('confirmPassword').addEventListener('blur', () => {
    validateField('confirmPassword');
    checkFormValidity();
});

document.getElementById('birthDate').addEventListener('blur', () => {
    validateField('birthDate');
    checkFormValidity();
});

document.getElementById('referralCode').addEventListener('blur', () => {
    validateField('referralCode');
    checkFormValidity();
});

document.getElementById('agreeTerms').addEventListener('change', () => {
    const agreeTerms = document.getElementById('agreeTerms');
    const errorElement = document.getElementById('agreeTermsError');
    
    if (!agreeTerms.checked) {
        errorElement.textContent = 'Bạn phải đồng ý với điều khoản sử dụng';
    } else {
        errorElement.textContent = '';
    }
    
    checkFormValidity();
});

// Real-time validation for better UX
['fullName', 'username', 'email', 'phone', 'password', 'confirmPassword', 'birthDate', 'referralCode'].forEach(fieldId => {
    document.getElementById(fieldId).addEventListener('input', () => {
        setTimeout(() => {
            validateField(fieldId);
            checkFormValidity();
        }, 300);
    });
});

// Form submission
form.addEventListener('submit', (e) => {
    e.preventDefault();
    
    // Validate all fields
    let allValid = true;
    const fields = ['fullName', 'username', 'email', 'phone', 'password', 'confirmPassword', 'birthDate', 'referralCode'];
    
    fields.forEach(fieldId => {
        if (!validateField(fieldId)) {
            allValid = false;
        }
    });
    
    const agreeTerms = document.getElementById('agreeTerms').checked;
    if (!agreeTerms) {
        showError('agreeTerms', 'Bạn phải đồng ý với điều khoản sử dụng');
        allValid = false;
    }
    
    if (allValid) {
        alert('Đăng ký thành công!');
        // Ở đây sẽ gửi dữ liệu lên server
    }
});

// Login button
loginBtn.addEventListener('click', () => {
    alert('Chuyển đến trang đăng nhập');
    // window.location.href = 'login.html';
});

// Modal functionality
viewTermsLink.addEventListener('click', (e) => {
    e.preventDefault();
    modal.style.display = 'block';
});

closeModal.addEventListener('click', () => {
    modal.style.display = 'none';
});

window.addEventListener('click', (e) => {
    if (e.target === modal) {
        modal.style.display = 'none';
    }
});

// Initial form validity check
checkFormValidity();