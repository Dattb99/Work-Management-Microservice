package com.bkacad.thuchanh.service_quanly_nguoidung.security.services;

import com.bkacad.thuchanh.service_quanly_nguoidung.entity.Status;
import com.bkacad.thuchanh.service_quanly_nguoidung.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

public class UserDetailsImpl implements UserDetails {
    private Long id;
    private String username;
    private String password;
    private Collection<? extends GrantedAuthority> authorities;
    private Status status;

    public UserDetailsImpl(Long id, String username, String password,
                           Collection<? extends GrantedAuthority> authorities, Status status) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.authorities = authorities;
        this.status = status;
    }

    public static UserDetailsImpl build(User user) {
        List<GrantedAuthority> auths = List.of(new SimpleGrantedAuthority(user.getRole().name()));
        return new UserDetailsImpl(
                user.getId(),
                user.getUsername(),
                user.getPassword(),
                auths,
                user.getStatus()
        );
    }

    public Long getId() { return id; }
    public Status getStatus() { return status; }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() { return authorities; }

    @Override
    public String getPassword() { return password; }

    @Override
    public String getUsername() { return username; }

    @Override
    public boolean isAccountNonExpired() {
        return true; // có thể chỉnh nếu muốn lock theo thời gian
    }

    @Override
    public boolean isAccountNonLocked() {
        // nếu status = INACTIVE => coi như locked
        return status != Status.INACTIVE;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // có thể check hạn token nếu cần
    }

    @Override
    public boolean isEnabled() {
        return status == Status.ACTIVE;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserDetailsImpl that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
