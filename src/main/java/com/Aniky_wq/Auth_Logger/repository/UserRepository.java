package com.Aniky_wq.Auth_Logger.repository;

import com.Aniky_wq.Auth_Logger.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {

    Optional<User> findByProviderAndProviderId(String provider, String providerId);

}
