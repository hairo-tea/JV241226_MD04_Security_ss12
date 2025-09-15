package ra.session12.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import ra.session12.entity.Account;
import ra.session12.service.AccountServiceImpl;

import java.util.List;

@Component
public class AccountDetailsService implements UserDetailsService {
    @Autowired
    private AccountServiceImpl accountService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Account account = accountService.findByUsername(username);
        if (account == null) {
            throw new UsernameNotFoundException("User not found withi username: " + username);
        } else {
            return AccountPrincipal.builder()
                    .account(account)
                    .authorities(List.of(() -> "ROLE_" + account.getRole().toString()))
                    .build();
        }
    }
}
