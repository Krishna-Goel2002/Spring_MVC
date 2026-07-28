package com.kiit.controller;

import com.kiit.model.Player;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller // if we wish to return a webpage, we will use controller
public class HelloController {
@RequestMapping("/kiit")
    public String test(){
        return "test";//specify the name of the file without the extension
    }

    @RequestMapping("/home")
    public String home(){
    return "krishna";
    }

    @RequestMapping("/parameter")
    public String parameter(Model model){
    String playerName="Rohit Sharma";
    model.addAttribute("player",playerName);
    return "UserDefined";
    }
    @RequestMapping("/parameter1")
    public String parameter1(Model model){
    //String playerName="Rohit Sharma";
        Player p=new Player("Dhoni",7);
    model.addAttribute("player",p);
    return "play";
    }
}
