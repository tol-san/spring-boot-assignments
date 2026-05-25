package assingment.assignment1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;


@RestController
@RequestMapping("/api")
public class CoffeeController {
    private final BeanLists beanLists;

    public CoffeeController(BeanLists beanLists) {
        this.beanLists = beanLists;
    }

    @GetMapping("/coffees")
    public List<Coffee> getCoffees() {
        return beanLists.getBeans();
    }
}
