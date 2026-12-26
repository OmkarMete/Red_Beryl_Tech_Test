package com.jsp.quantity.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jsp.quantity.dto.PreorderDto;
import com.jsp.quantity.dto.UpdateQuantityRequest;
import com.jsp.quantity.service.PreorderService;
import com.jsp.quantity.exception.PreorderNotFoundException;
import com.jsp.quantity.exception.PreorderClosedException;

import jakarta.validation.Valid;

@RestController
public class UpdateController {

    private final PreorderService service;

    public UpdateController(PreorderService service) {
        this.service = service;
    }

    @PutMapping("/preorder/{id}")
    public ResponseEntity<PreorderDto> updateQuantity(
            @PathVariable("id") long id,
            @Valid @RequestBody UpdateQuantityRequest request) {

        if (id <= 0) {
            return ResponseEntity.badRequest().build();
        }

        try {
            PreorderDto dto = service.changeQuantity(
                    id, request.getQuantity());

            return ResponseEntity.ok(dto);

        } catch (PreorderNotFoundException e) {
            return ResponseEntity.notFound().build();

        } catch (PreorderClosedException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }
}