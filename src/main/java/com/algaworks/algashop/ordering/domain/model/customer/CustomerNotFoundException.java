package com.algaworks.algashop.ordering.domain.model.customer;

import com.algaworks.algashop.ordering.domain.model.DomainEntityNotFoundExcpetion;
import com.algaworks.algashop.ordering.domain.model.ErrorMessages;

public class CustomerNotFoundException extends DomainEntityNotFoundExcpetion {
    public CustomerNotFoundException() {
    }

    public CustomerNotFoundException(CustomerId customerId) {
        super(String.format(ErrorMessages.ERROR_CUSTOMER_NOT_FOUND, customerId));
    }
}
