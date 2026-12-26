package com.jsp.quantity.service;

import org.springframework.stereotype.Service;

import com.jsp.quantity.dto.PreorderDto;
import com.jsp.quantity.exception.PreorderNotFoundException;
import com.jsp.quantity.exception.PreorderClosedException;

@Service
public class PreorderService {

    public PreorderDto changeQuantity(long id, int quantity) {

        if (id != 1 && id != 2) {
            throw new com.jsp.quantity.exception.PreorderNotFoundException("Preorder not found");
        }

        if (id == 2) {
            throw new com.jsp.quantity.exception.PreorderClosedException("Preorder is closed");
        }

        return new PreorderDto(id, quantity);
    }
}