package com.re.bai03;

import com.bank.digital.transaction.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {
        // Không còn logic kiểm tra OTP ở đây nữa
        return "Rút tiền thành công: " + amount;
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        // Không còn logic kiểm tra OTP ở đây nữa
        return "Chuyển khoản thành công " + amount + " cho " + toUser;
    }

    // Hàm này KHÔNG gắn @RequiresOTP nên sẽ không bị AOP chặn lại
    public String getBalance() {
        return "Số dư của bạn là: 50,000,000 VND";
    }
}
