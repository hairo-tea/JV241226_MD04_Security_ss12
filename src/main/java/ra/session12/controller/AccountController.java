package ra.session12.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ra.session12.dto.request.LoginRequestDTO;
import ra.session12.dto.request.RegisterRequestDTO;
import ra.session12.dto.response.DataResponse;
import ra.session12.service.AccountServiceImpl;

@RestController
public class AccountController {
    @Autowired
    private AccountServiceImpl accountService;

    @PostMapping("/api/v1/accounts/register")
    public ResponseEntity<DataResponse<?>> register(@Valid @RequestBody RegisterRequestDTO registerRequestDTO) {
        return accountService.register(registerRequestDTO);
    }

    @PostMapping("/api/v1/accounts/login")
    public ResponseEntity<DataResponse<?>> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO) {
        return accountService.login(loginRequestDTO);
    }
}
