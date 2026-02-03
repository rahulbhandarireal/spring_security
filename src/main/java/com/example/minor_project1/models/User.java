package com.example.minor_project1.models;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Entity
public class User implements UserDetails {

    public static final String DELIMITER = ":";

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(unique = true)
    private String username;

    private String password;

    private String authorities;
    //admin student


    private Integer sourceEntityId;

    @Enumerated(value = EnumType.STRING)
    private SourceEntityType sourceEntityType;


//    @OneToOne
//    @JoinColumn
//    private Student student;
//
//    @OneToOne
//    @JoinColumn
//    private Admin admin;


    public SourceEntityType getSourceEntityType() {
        return sourceEntityType;
    }

    public void setSourceEntityType(SourceEntityType sourceEntityType) {
        this.sourceEntityType = sourceEntityType;
    }

    public Integer getSourceEntityId() {
        return sourceEntityId;
    }

    public void setSourceEntityId(Integer sourceEntityId) {
        this.sourceEntityId = sourceEntityId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<GrantedAuthority> grantedAuthorities = new ArrayList<>();

        String[] authorities = this.authorities.split(DELIMITER);
        for (String authority : authorities) {
            SimpleGrantedAuthority sga = new SimpleGrantedAuthority(authority);
            grantedAuthorities.add(sga);
        }

        return grantedAuthorities;

    }

    public void setAuthorities(String authorities) {
        this.authorities = authorities;
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }
}
