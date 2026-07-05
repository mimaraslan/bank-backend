package com.mimaraslan.ledger;

import com.mimaraslan.account.exception.ResourceNotFoundException;
import com.mimaraslan.ledger.dto.LedgerRequest;
import com.mimaraslan.ledger.dto.LedgerResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts/{accountId}/ledgers")
public class LedgerController {

    private final LedgerService service;

    public LedgerController(LedgerService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<LedgerResponse> create(
            @PathVariable Long accountId,
            @RequestBody LedgerRequest request) {
        LedgerResponse created = service.create(accountId, request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<LedgerResponse>> getAll(@PathVariable Long accountId) {
        return ResponseEntity.ok(service.getAllByAccountId(accountId));
    }

    @GetMapping("/{ledgerId}")
    public ResponseEntity<LedgerResponse> getById(
            @PathVariable Long accountId,
            @PathVariable Long ledgerId) {
        return ResponseEntity.ok(service.getById(accountId, ledgerId));
    }

    @PutMapping("/{ledgerId}")
    public ResponseEntity<LedgerResponse> update(
            @PathVariable Long accountId,
            @PathVariable Long ledgerId,
            @RequestBody LedgerRequest request) {
        return ResponseEntity.ok(service.update(accountId, ledgerId, request));
    }

    @DeleteMapping("/{ledgerId}")
    public ResponseEntity<Void> delete(
            @PathVariable Long accountId,
            @PathVariable Long ledgerId) {
        service.delete(accountId, ledgerId);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleNotFound(ResourceNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
