package org.example.ps44700_letrieuquocvinh_lab1.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController {

    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("message","Home");
        return "page";
    }

    @GetMapping("/poly/url0")
    public String url0(Model model){
        model.addAttribute("message","URL0");
        return "page";
    }

    @GetMapping("/poly/url1")
    public String url1(Model model){
        model.addAttribute("message","URL1");
        return "page";
    }

    @GetMapping("/poly/url2")
    public String url2(Model model){
        model.addAttribute("message","URL2");
        return "page";
    }

    @GetMapping("/poly/url3")
    public String url3(Model model){
        model.addAttribute("message","URL3");
        return "page";
    }

    @GetMapping("/poly/url4")
    public String url4(Model model){
        model.addAttribute("message","URL4");
        return "page";
    }

    @GetMapping("/admin")
    public String admin(){
        return "user-info";
    }
}