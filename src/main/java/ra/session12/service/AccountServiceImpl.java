package ra.session12.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ra.session12.config.jwt.JWTProvider;
import ra.session12.dto.request.LoginRequestDTO;
import ra.session12.dto.request.RegisterRequestDTO;
import ra.session12.dto.response.DataResponse;
import ra.session12.entity.Account;
import ra.session12.entity.Role;
import ra.session12.repository.AccountRepository;

@Service
@Lazy
public class AccountServiceImpl {
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    @Lazy
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JWTProvider jwtProvider;

    private final Logger logger = LoggerFactory.getLogger(AccountServiceImpl.class);

    public Account findByUsername(String username) {
        return accountRepository.findByUsername(username);
    }

    public ResponseEntity<DataResponse<?>> register(RegisterRequestDTO requestDTO) {
        Account account = Account.builder()
                .username(requestDTO.getUsername())
                .password(passwordEncoder.encode(requestDTO.getPassword()))
                .phoneNumber(requestDTO.getPhoneNumber())
                .fullName(requestDTO.getFullName())
                .role(Role.EMPLOYEE)
                .build();
        try {
            Account newAccount = accountRepository.save(account);
            DataResponse<Account> dataResponse = DataResponse
                    .<Account>builder()
                    .message("Register account successful")
                    .data(newAccount)
                    .status(201)
                    .build();
            return ResponseEntity.status(201).body(dataResponse);
        } catch (Exception e) {
            logger.error(e.getMessage());
            DataResponse<?> dataResponse = DataResponse
                    .builder()
                    .message("Register account failed: " + e.getMessage())
                    .status(400)
                    .build();
            return ResponseEntity.status(400).body(dataResponse);
        }
    }

    public ResponseEntity<DataResponse<?>> login(LoginRequestDTO requestDTO) {
        Account account = accountRepository.findByUsername(requestDTO.getUsername());
        if (account == null) {
            DataResponse<?> dataResponse = DataResponse
                    .builder()
                    .message("Login failed: Username or password is incorrect")
                    .status(400)
                    .build();
            logger.error(dataResponse.getMessage());
            return ResponseEntity.status(400).body(dataResponse);
        }
        if (passwordEncoder.matches(requestDTO.getPassword(), account.getPassword())) {
            DataResponse<String> dataResponse = DataResponse
                    .<String>builder()
                    .message("Login successful")
                    .data("accessToken: " + jwtProvider.generateToken(account.getUsername()))
                    .status(200)
                    .build();
            return ResponseEntity.ok(dataResponse);
        } else {
            DataResponse<?> dataResponse = DataResponse
                    .builder()
                    .message("Login failed: Username or password is incorrect")
                    .status(400)
                    .build();
            logger.error(dataResponse.getMessage());
            return ResponseEntity.status(400).body(dataResponse);
        }
    }
}

