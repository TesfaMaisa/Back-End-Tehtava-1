package harjoitukset.harjoitus1.web;

import java.util.Scanner;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping
@ResponseBody

public class MyController {
    Scanner input = new Scanner(System.in);
    @RequestMapping("index")
    @ResponseBody
    public String indexPage(){
        return "This is the main page";
    }

    @RequestMapping("contact")
    @ResponseBody
    public String contactPage(){
        return "This is the contact page";
    }

    @RequestMapping("hello")
    @ResponseBody
    public String requestPage(@RequestParam (name="name") String nimi, @RequestParam (name="location") String paikka){
        return "Tervetuloa " + paikka + ", " + nimi + "!";
    }
}
