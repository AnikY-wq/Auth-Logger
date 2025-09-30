package com.Aniky_wq.Auth_Logger.security.strategy;

import com.Aniky_wq.Auth_Logger.model.User;
import org.springframework.security.oauth2.core.user.OAuth2User;

public interface OAuth2ProviderStrategy {
    User processUser(OAuth2User oAuth2User, String provider);
}
