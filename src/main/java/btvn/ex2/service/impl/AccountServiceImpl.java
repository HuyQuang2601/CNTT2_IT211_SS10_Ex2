package btvn.ex2.service.impl;

import btvn.ex2.dto.AccountRequestDTO;
import btvn.ex2.entity.User;
import btvn.ex2.entity.UserAccount;
import btvn.ex2.repository.UserAccountRepository;
import btvn.ex2.repository.UserRepository;
import btvn.ex2.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {

    private final UserRepository userRepository;

    private final UserAccountRepository accountRepository;

    @Override
    public UserAccount createAccount(AccountRequestDTO requestDTO) {

        User user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy user với id={}", requestDTO.getUserId());
                    return new RuntimeException("User không tồn tại");
                });

        UserAccount account = UserAccount.builder()
                .user(user)
                .balance(requestDTO.getBalance())
                .build();

        log.info("Tạo account thành công cho userId={}", user.getId());

        return accountRepository.save(account);
    }
}