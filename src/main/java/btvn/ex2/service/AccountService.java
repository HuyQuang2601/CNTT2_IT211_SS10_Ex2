package btvn.ex2.service;

import btvn.ex2.dto.AccountRequestDTO;
import btvn.ex2.entity.UserAccount;

public interface AccountService {

    UserAccount createAccount(AccountRequestDTO requestDTO);
}