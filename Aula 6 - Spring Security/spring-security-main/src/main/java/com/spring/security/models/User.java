package com.spring.security.models;

import com.spring.security.enums.UserRole;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "USERS")
@Data
@NoArgsConstructor
public class User implements UserDetails {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String login;
   private String password;
   @Enumerated(EnumType.STRING)
   private UserRole role;

   public User(String login, String  password, UserRole role){
      this.login = login;
      this.password = password;
      this.role = role;
   }

   //Esse método precisa estar aqui, devido a implementação do UserDetails
   //Ele que vai definir as permissões de cada user com base no role
   //OBS: preciso desse ROLE_ no começo pro .hasRole funcionar em SecurityConfiguration
   @Override
   public Collection<? extends GrantedAuthority> getAuthorities() {
      if(this.role == UserRole.ADMIN) return
              List.of(new SimpleGrantedAuthority("ROLE_ADMIN"), new SimpleGrantedAuthority("ROLE_USER"));
      else return  List.of(new SimpleGrantedAuthority("ROLE_USER"));
   }

   @Override
   public String getUsername() {
      return login;
   }
}
