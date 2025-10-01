package ie.atu.lab3cicd;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/product")
@RestController

public class ProductController {
    List<Product> myList = new ArrayList<>();

    @GetMapping
    public String hello() {
        return "Hello";
    }
    @GetMapping("/getproducts")
    public List<Product> getProduct()
    {
        Product myProduct = new Product("TV",499);
        return myList;
    }

    @GetMapping("productCount")
    public int getProductCount()
    {
        return myList.size();
    }

    @PostMapping("/addProduct")
    public Product addProduct(@Valid @RequestBody Product myProduct)
    {
        myList.add(myProduct);
        return myProduct;
    }





}

