package com.ads.custumer.repository;

import java.util.List;
import java.util.Optional;
 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 
import com.ads.custumer.model.Customer;
import com.ads.custumer.model.customertype;

 
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
   
    Optional<Customer> findByEmail(String email);
   
    Optional<Customer> findByCustomerCode(String customerCode);
   
    List<Customer> findByActive(Boolean active);
   
    List<Customer> findByCustomerType(customertype type);
   
    boolean existsByEmail(String email);
   
    boolean existsByTaxId(String taxId);
 
}