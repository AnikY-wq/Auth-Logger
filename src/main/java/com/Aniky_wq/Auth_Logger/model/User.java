package com.Aniky_wq.Auth_Logger.model;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
@Data
@Builder
public class User {

    @Id
    private String id;

    private String provider;

    private String providerId;

    private String email;

    private String name;

    private String picture;
}