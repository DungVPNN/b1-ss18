package re.jws_ss18_ex01.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/drinks")
public class DrinkController {

    @GetMapping
    public List<String> getDrinks() {
        return List.of("Trà sữa trân châu", "Matcha đá xay", "Hồng trà kem cheese");
    }
}
