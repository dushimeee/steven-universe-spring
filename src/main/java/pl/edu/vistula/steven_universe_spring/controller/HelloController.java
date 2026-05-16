package pl.edu.vistula.steven_universe_spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    @GetMapping(value = "/")
    @ResponseBody
    public String hello() {
        return "We are the Crystal Gems! Welcome to my first Steven Universe Spring controller. ⭐";
    }

    @GetMapping(value = "/greeting")
    public String greeting(
            @RequestParam(name = "name", required = false, defaultValue = "friend") String name,
            Model model) {
        model.addAttribute("name", name);
        return "greeting";
    }
}