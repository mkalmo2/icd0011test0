package mvc;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Ctrl {

    @GetMapping("/")
    public String root() {
        return "root";
    }

    // kood tuleb siia ...

}