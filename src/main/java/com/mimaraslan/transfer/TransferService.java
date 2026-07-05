package com.mimaraslan.transfer;

import com.mimaraslan.transfer.dto.TransferRequest;
import com.mimaraslan.transfer.dto.TransferResponse;

import java.util.List;

public interface TransferService {

    TransferResponse transfer(TransferRequest request);

    List<TransferResponse> getAll(Long accountId, Long ledgerId);

    TransferResponse getById(Long id);
}
