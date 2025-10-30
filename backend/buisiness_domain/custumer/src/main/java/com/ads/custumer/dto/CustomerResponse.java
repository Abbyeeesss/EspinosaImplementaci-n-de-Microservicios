package com.ads.custumer.dto;
import java.time.LocalDateTime;
 
import com.ads.custumer.model.customertype;
import com.ads.custumer.model.txidtype;
 
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponse {
 
    private Long id;
    private String customerCode;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String taxId;
    private txidtype taxIdType;
    private customertype customerType;
    private Boolean active;
    private Float discount;
    private LocalDateTime createdAt;
}
 