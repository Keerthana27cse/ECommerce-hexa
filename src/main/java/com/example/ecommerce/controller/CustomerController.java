package com.example.ecommerce.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.example.ecommerce.dto.CustomerPurchaseCountDto;
import com.example.ecommerce.service.CustomerService;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@AllArgsConstructor
@RequestMapping("/api/customer")
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/purchase/info")
    public List<CustomerPurchaseCountDto> getCustomerWithProductCount() {
        return customerService.getCustomerWithProductCount();
    }
    /*public responseentity<product>getprdtbyid(@pathvariable long id)
     * {
     * 
     * rerun p  roductservivce.getp(id)   * }
     * 
     * public  ResponsityEntity<page<Product>>get products(@GetMapping("@re")
     public String getMethodName(@RequestParam String param) {
         return new String();
         public  Responsit<List<Produts>>filet(@GetMapping("@reuestpaarm(rewiiued="fa")")
         public String getMethodName(@RequestParam String param) {
             return new String();
         }
         )
     }
     )


     
     */

}

