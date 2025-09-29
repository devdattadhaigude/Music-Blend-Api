package com.dev.MusicBlend.Controllers;

import com.dev.MusicBlend.Models.LogModel;
import com.dev.MusicBlend.Repo.LogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@RestController
public class PagesController {

    @Autowired
    LogRepository Log;
    LogModel Date = new LogModel();
    @GetMapping("/page")
    public ModelAndView myPage() {
        ModelAndView modelAndView = new ModelAndView("myPage");
        modelAndView.addObject("title", "My Page");
        modelAndView.addObject("message", "Welcome to my page!");
        return modelAndView;
    }

}
