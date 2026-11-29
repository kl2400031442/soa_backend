package com.klu.auth.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.klu.auth.dto.*;
import com.klu.auth.entity.User;
import com.klu.auth.repository.UserRepository;
import com.klu.auth.security.JwtService;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {
 @Mock UserRepository users; @Mock PasswordEncoder encoder; @Mock JwtService jwt;
 @Test void registerStoresEncodedPasswordAndReturnsToken() {
  AuthService service=new AuthService(users,encoder,jwt,false);
  RegisterRequest request=new RegisterRequest("student","pass","s@test.com","STUDENT");
  when(users.existsByUsername("student")).thenReturn(false); when(users.existsByEmail("s@test.com")).thenReturn(false);
  when(encoder.encode("pass")).thenReturn("hashed");
  when(users.save(any(User.class))).thenAnswer(i->{User u=i.getArgument(0);u.setId(7L);return u;});
  when(jwt.generateToken(7L,"student","STUDENT")).thenReturn("jwt-token");
  AuthResponse response=service.register(request);
  assertEquals("jwt-token",response.token()); assertEquals(7L,response.userId());
  verify(users).save(argThat(u->"hashed".equals(u.getPassword())&&"STUDENT".equals(u.getRole())));
 }
 @Test void duplicateRegistrationIsRejected(){
  AuthService service=new AuthService(users,encoder,jwt,false);
  when(users.existsByUsername("student")).thenReturn(true);
  assertThrows(IllegalArgumentException.class,()->service.register(new RegisterRequest("student","p","s@test.com","STUDENT")));
  verify(users,never()).save(any());
 }
 @Test void loginRejectsWrongPassword(){
  AuthService service=new AuthService(users,encoder,jwt,false); User u=new User();u.setPassword("hash");
  when(users.findByUsername("student")).thenReturn(Optional.of(u));when(encoder.matches("bad","hash")).thenReturn(false);
  assertThrows(IllegalArgumentException.class,()->service.login(new LoginRequest("student","bad")));
 }
}
