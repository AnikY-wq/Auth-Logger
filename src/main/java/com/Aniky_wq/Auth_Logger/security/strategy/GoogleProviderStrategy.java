package com.Aniky_wq.Auth_Logger.security.strategy;

import com.Aniky_wq.Auth_Logger.model.User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;

@Component("google")
public class GoogleProviderStrategy implements OAuth2ProviderStrategy {
    @Override
    public User processUser(OAuth2User oAuth2User, String provider) {
        return User.builder()
                .provider(provider)
                .providerId(oAuth2User.getAttribute("sub"))
                .email(oAuth2User.getAttribute("email"))
                .name(oAuth2User.getAttribute("name"))
                .picture(oAuth2User.getAttribute("picture"))
                .build();
    }
}
