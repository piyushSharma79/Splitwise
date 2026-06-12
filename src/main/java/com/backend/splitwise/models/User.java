package com.backend.splitwise.models;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class User extends BaseModel{
    private String name;
    private String password;
    private String phoneNumber;



}
