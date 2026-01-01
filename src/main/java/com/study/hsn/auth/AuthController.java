package com.study.hsn.auth;


import com.study.hsn.Config.TokenConfig;
import com.study.hsn.Usuario.Usuario;
import com.study.hsn.Usuario.UsuarioDTO;
import com.study.hsn.Usuario.UsuarioService;
import com.study.hsn.auth.request.LoginRequest;
import com.study.hsn.auth.request.RegisterRequest;
import com.study.hsn.auth.response.LoginResponse;
import com.study.hsn.auth.response.RegisterResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioService UserService;
    private final AuthenticationManager authenticationManager;
    private final TokenConfig tokenConfig;


    public AuthController(UsuarioService userService, AuthenticationManager authenticationManager, TokenConfig tokenConfig) {
        this.UserService = userService;
        this.authenticationManager = authenticationManager;
        this.tokenConfig = tokenConfig;
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request){

        UsernamePasswordAuthenticationToken userAndPass = new UsernamePasswordAuthenticationToken(request.email(), request.senha());
        Authentication authentication = authenticationManager.authenticate(userAndPass);

        Usuario user = (Usuario) authentication.getPrincipal();
        String token = tokenConfig.generateToken(user);

        return ResponseEntity.ok(new LoginResponse(token));
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest request){
        System.out.println("ok");
        UsuarioDTO dto = UserService.creatAccount(request);
        System.out.println("err");
        return ResponseEntity.status(HttpStatus.CREATED).body(new RegisterResponse(dto.getNome(),dto.getEmail()));
    }


}
