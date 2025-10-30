package com.ads.custumer.dto;

import com.ads.custumer.model.customertype;
import com.ads.custumer.model.txidtype;
 
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;  
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class CustomerRequest {
    @NotBlank(message = "El nombre es obligatorio")
    private String name;
   
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Email inválido")
    private String email;
   
    private String phone;
    private String address;
   
    @NotBlank(message = "El taxId es obligatorio")
    private String taxId;
   
    @NotNull(message = "El tipo de taxId es obligatorio")
    private txidtype txidtype;
   
    private customertype customerType = customertype.REGULAR;
 
}