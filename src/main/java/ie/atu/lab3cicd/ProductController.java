package ie.atu.lab3cicd;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/product")
@RestController

public class ProductController {
    @GetMapping
    public String hello() {
        return "Hello";
    }
    @GetMapping("/getproduct")
    public Product getProduct()
    {
        Product myProduct = new Product("TV",499);
        return myProduct;
    }


}

