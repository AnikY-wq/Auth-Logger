package com.Aniky_wq.Auth_Logger.security.strategy;

import com.Aniky_wq.Auth_Logger.model.User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;

@Component("github")
public class GitHubProviderStrategy implements OAuth2ProviderStrategy {

    @Override
    public User processUser(OAuth2User oauth2User, String provider) {
        Integer id = oauth2User.getAttribute("id");
        String providerId = id != null ? id.toString() : null;
        return User.builder()
                .provider(provider)
                .providerId(providerId)
                .email(oauth2User.getAttribute("email")) // Assumes scope includes user:email
                .name(oauth2User.getAttribute("name"))
                .picture(oauth2User.getAttribute("avatar_url"))
                .build();
    }
}
