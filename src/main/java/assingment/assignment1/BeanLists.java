package assingment.assignment1;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class BeanLists {
    private final Coffee bean1;
    private final Coffee bean2;
    private final Coffee bean3;

    public BeanLists(@Qualifier("beanCoffee1") Coffee bean1,
                     @Qualifier("beanCoffee2") Coffee bean2,
                     @Qualifier("beanCoffee3") Coffee bean3) {
        this.bean1 = bean1;
        this.bean2 = bean2;
        this.bean3 = bean3;
    }

    public List<Coffee> getBeans() {
        return Arrays.asList(bean1, bean2, bean3);
    }

}
