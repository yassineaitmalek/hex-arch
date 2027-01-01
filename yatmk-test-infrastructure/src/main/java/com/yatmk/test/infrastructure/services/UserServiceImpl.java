package com.yatmk.test.infrastructure.services;

import com.yatmk.test.ports.infrastructure.UserService;
import java.util.HashSet;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.keycloak.KeycloakSecurityContext;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final KeycloakSecurityContext keycloakSecurityContext;

	@Override
	public String getCurrentUserId() {
		try {
			return keycloakSecurityContext.getToken().getSubject();
		} catch (Exception e) {
			return "anonymous";
		}

	}

	@Override
	public Set<String> getCurrentUserRoles() {
		try {
			return keycloakSecurityContext.getToken().getRealmAccess().getRoles();
		} catch (Exception e) {
			return new HashSet<>();
		}

	}

}
