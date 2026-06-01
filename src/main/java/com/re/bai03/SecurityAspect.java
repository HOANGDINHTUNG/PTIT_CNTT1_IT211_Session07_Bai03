package com.re.bai03;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    // Pointcut quét TẤT CẢ các phương thức được gắn @RequiresOTP
    @Before("@annotation(com.bank.digital.transaction.annotation.RequiresOTP)")
    public void checkOtpSecurity(JoinPoint joinPoint) {

        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String[] parameterNames = signature.getParameterNames();
        Object[] args = joinPoint.getArgs();

        String extractedOtp = null;

        // Quét danh sách tham số để tìm tham số có tên là "otp"
        for (int i = 0; i < parameterNames.length; i++) {
            if ("otp".equals(parameterNames[i])) {
                extractedOtp = (String) args[i];
                break;
            }
        }

        // Xử lý bẫy dữ liệu: Không nhập OTP, null hoặc chuỗi rỗng
        if (extractedOtp == null || extractedOtp.trim().isEmpty()) {
            throw new IllegalArgumentException("!! GIAO DỊCH THẤT BẠI: Mã OTP không được để trống !!");
        }

        // Kiểm tra tính hợp lệ của OTP
        if (!verifyOtpLogic(extractedOtp)) {
            throw new SecurityException("!! GIAO DỊCH THẤT BẠI: Mã OTP không chính xác !!");
        }

        System.out.println("LOG: Xác thực OTP thành công. Cho phép thực hiện giao dịch.");
    }

    // Hàm giả lập logic kiểm tra OTP (Trong thực tế sẽ gọi đến một service mã hóa/DB)
    private boolean verifyOtpLogic(String otp) {
        return "123456".equals(otp);
    }
}