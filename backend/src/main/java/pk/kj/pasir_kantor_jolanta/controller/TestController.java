package pk.kj.pasir_kantor_jolanta.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@RestController
public class TestController {
    @GetMapping("/api/test")
    public String test() {
        return "Hello, World!";
    }

}