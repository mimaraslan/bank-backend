package com.mimaraslan.transfer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer, Long> {

    List<Transfer> findAllByOrderByTransferredAtDesc();

    @Query("SELECT t FROM Transfer t WHERE t.fromLedger.id = :ledgerId OR t.toLedger.id = :ledgerId ORDER BY t.transferredAt DESC")
    List<Transfer> findByLedgerId(@Param("ledgerId") Long ledgerId);

    @Query("SELECT t FROM Transfer t WHERE t.fromLedger.account.id = :accountId OR t.toLedger.account.id = :accountId ORDER BY t.transferredAt DESC")
    List<Transfer> findByAccountId(@Param("accountId") Long accountId);
}
