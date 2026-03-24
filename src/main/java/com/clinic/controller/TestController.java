package com.clinic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class TestController {

    @GetMapping("/courses")
    @ResponseBody
    public String testCourses() {
        return "<h1>Thành công!</h1><p>Đây là trang /courses - <b>Tất cả mọi người</b> đều có quyền xem (kể cả chưa đăng nhập).</p>";
    }

    @GetMapping("/enroll/test")
    @ResponseBody
    public String testEnroll() {
        return "<h1>Thành công!</h1><p>Đây là trang /enroll/test - <b>Chỉ có tài khoản PATIENT (Bệnh nhân)</b> mới được truy cập.</p>";
    }
}
