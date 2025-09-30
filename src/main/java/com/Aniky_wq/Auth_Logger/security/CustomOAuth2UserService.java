package com.Aniky_wq.Auth_Logger.security;

import com.Aniky_wq.Auth_Logger.model.User;
import com.Aniky_wq.Auth_Logger.security.strategy.OAuth2ProviderStrategy;
import com.Aniky_wq.Auth_Logger.service.UserService;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Map;

@Service
public class CustomOAuth2UserService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private final UserService userService;
    private final Map<String, OAuth2ProviderStrategy> strategies;

    public CustomOAuth2UserService(UserService userService, Map<String, OAuth2ProviderStrategy> strategies) {
        this.userService = userService;
        this.strategies = strategies;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {
        DefaultOAuth2UserService delegate = new DefaultOAuth2UserService();
        OAuth2User oauth2User = delegate.loadUser(userRequest);

        String registrationId = userRequest.getClientRegistration().getRegistrationId();
        OAuth2ProviderStrategy strategy = strategies.get(registrationId);

        if (strategy == null) {
            throw new IllegalArgumentException("No strategy found for provider: " + registrationId);
        }

        User user = strategy.processUser(oauth2User, registrationId);
        User existingUser = userService.findByProviderAndProviderId(user.getProvider(), user.getProviderId());
        if (existingUser == null) {
            user = userService.saveOrUpdateUser(user);
        } else {
            user = userService.saveOrUpdateUser(updateExistingUser(existingUser, user));
        }

        return new DefaultOAuth2User(
                Collections.singleton(new SimpleGrantedAuthority("ROLE_USER")),
                oauth2User.getAttributes(),
                "name"
        );
    }

    private User updateExistingUser(User existingUser, User newUser) {
        existingUser.setEmail(newUser.getEmail());
        existingUser.setName(newUser.getName());
        existingUser.setPicture(newUser.getPicture());
        return existingUser;
    }

}
