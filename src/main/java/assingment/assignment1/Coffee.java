package assingment.assignment1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Getter
@Setter
public class Coffee {
    private Integer code;
    private String name;
    private Double price;
    private Boolean isAvailable;
}
