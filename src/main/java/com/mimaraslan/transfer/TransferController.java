package com.mimaraslan.transfer;

import com.mimaraslan.transfer.dto.TransferRequest;
import com.mimaraslan.transfer.dto.TransferResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transfers")
public class TransferController {

    private final TransferService service;

    public TransferController(TransferService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TransferResponse> transfer(@RequestBody TransferRequest request) {
        TransferResponse created = service.transfer(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TransferResponse>> getAll(
            @RequestParam(required = false) Long accountId,
            @RequestParam(required = false) Long ledgerId) {
        return ResponseEntity.ok(service.getAll(accountId, ledgerId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransferResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }
}
