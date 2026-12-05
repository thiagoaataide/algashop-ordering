package com.algaworks.algashop.ordering.domain.model.customer;

import com.algaworks.algashop.ordering.domain.model.DomainExcpetion;
import com.algaworks.algashop.ordering.domain.model.ErrorMessages;

public class CustomerAlreadyHaveShoppingCartException extends DomainExcpetion {
    public CustomerAlreadyHaveShoppingCartException(CustomerId customerId) {
       super(String.format(ErrorMessages.ERROR_CUSTOMER_ALREADY_HAVE_SHOPPING_CART, customerId));
    }
}
