package com.backend.splitwise.models;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.util.Date;

@Data
@MappedSuperclass //this is used to define baseClass contains persistent prop.

public class BaseModel {
    @Id //make id as primary
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected int id;

    @CreatedDate
    @Temporal(value = TemporalType.TIMESTAMP)
    protected Date createdAt;

    @LastModifiedDate
    @Temporal(value = TemporalType.TIMESTAMP)
    protected Date UpdatedAt;
}
