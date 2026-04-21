package com.b3_ss12.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Việc đưa thông số vào file cấu hình thay vì viết cứng trong code Java mang lại 3 lợi ích cực lớn:
 * Dễ dàng bảo trì (Maintainability): Khi bệnh viện đổi tên hoặc hotline,
 * bạn chỉ cần sửa duy nhất 1 dòng trong file .properties thay vì phải đi tìm và sửa ở hàng chục file .java.
 *
 * Tách biệt cấu hình và mã nguồn (Separation of Concerns): Code Java chỉ nên chứa logic nghiệp vụ,
 * còn các thông số môi trường (biến đổi theo từng nơi cài đặt) nên nằm riêng bên ngoài.
 *
 * Đa môi trường: Bạn có thể dễ dàng thay đổi địa chỉ Database khi chạy trên máy cá nhân (Local)
 * và khi đưa lên máy chủ thật (Production) mà không cần phải biên dịch lại mã nguồn.
 */

@Controller
public class HospitalController {
    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hotline;

    @GetMapping("/info")
    public String showInfo(Model model) {
        model.addAttribute("name", hospitalName);
        model.addAttribute("phone", hotline);

        return "hospital-info";
    }
}
