package com.urbemunda.service.serviceImpl;

import com.urbemunda.entity.User;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


@Getter
@Setter
public class UserDetailsImpl implements UserDetails {


    private Long idUser;
    private String email;
    private String password;
    private boolean admin;
    private List<GrantedAuthority> authorities = new ArrayList<>();

    // Costruttore vuoto
    public UserDetailsImpl(){}

    // Costruttore
    public UserDetailsImpl(User user) {

        this.idUser = user.getId();
        this.email = user.getEmail();
        this.password = user.getPassword();
        this.admin = user.isAdmin();
        if(admin){
            this.authorities.add(new SimpleGrantedAuthority("ADMIN"));
        }else{
            this.authorities.add(new SimpleGrantedAuthority("USER"));
        }
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {return this.authorities;}

    @Override
    public String getUsername() {return this.email;}

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

}
