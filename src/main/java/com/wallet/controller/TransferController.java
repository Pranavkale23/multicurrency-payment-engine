package com.wallet.controller;

import com.wallet.dto.SplitTransferRequest;
import com.wallet.dto.TransactionResponse;
import com.wallet.dto.TransferRequest;
import com.wallet.service.TransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService transferService;

    @PostMapping
    public ResponseEntity<TransactionResponse> transfer(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody TransferRequest req) {
        Long userId = transferService.getUserIdByEmail(userDetails.getUsername());
        return ResponseEntity.ok(transferService.transfer(userId, userDetails.getUsername(), req));
    }

    @PostMapping("/split")
    public ResponseEntity<TransactionResponse> splitTransfer(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody SplitTransferRequest req) {
        Long userId = transferService.getUserIdByEmail(userDetails.getUsername());
        return ResponseEntity.ok(transferService.splitTransfer(req, userId));
    }
}