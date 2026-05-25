package btvn.ex2.controller;

import btvn.ex2.dto.AccountRequestDTO;
import btvn.ex2.entity.UserAccount;
import btvn.ex2.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public UserAccount createAccount(
            @Valid @RequestBody AccountRequestDTO requestDTO
    ) {

        return accountService.createAccount(requestDTO);
    }
}