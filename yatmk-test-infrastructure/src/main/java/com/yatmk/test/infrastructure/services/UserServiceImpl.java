package com.yatmk.test.infrastructure.services;

import com.yatmk.test.ports.infrastructure.UserService;
import java.util.HashSet;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.keycloak.KeycloakSecurityContext;
import org.keycloak.representations.AccessToken;
import org.keycloak.representations.AccessToken.Access;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final KeycloakSecurityContext keycloakSecurityContext;

	@Override
	public String getCurrentUserId() {
		try {
			AccessToken token = keycloakSecurityContext.getToken();
			String userId = token.getSubject();
			return userId;
		} catch (Exception e) {
			return "anonymous";
		}

	}

	@Override
	public Set<String> getCurrentUserRoles() {
		try {
			AccessToken token = keycloakSecurityContext.getToken();
			Access realmAccess = token.getRealmAccess();
			Set<String> roles = realmAccess.getRoles();
			return roles;
		} catch (Exception e) {
			return new HashSet<>();
		}

	}

}
