package atelier5;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BonusMappingController {

    @GetMapping("/bonus-atelier5/{id}")
    public String lire() {
        return "Test du bonus";
    }
}