package com.ijemoham.controller.hotItems;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/hot-items")
public class HotItemsController {

    @GetMapping()
    public String index(){
        return "hot-items/main";
    }

}
