package com.yatmk.test.adapter.input.rest.security;

import com.yatmk.test.ports.input.rest.abstractControllers.swagger.DefaultHeaders;
import java.io.IOException;
import java.util.Objects;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.KeycloakPrincipal;
import org.keycloak.KeycloakSecurityContext;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Slf4j
@Component
@Order(Ordered.LOWEST_PRECEDENCE)
@RequiredArgsConstructor
public class MdcFilter extends OncePerRequestFilter {

	private final KeycloakSecurityContext keycloakSecurityContext;

	public static final String REQUEST_ID_MDC_KEY = "requestId";

	public static final String REQUEST_PATH_MDC_KEY = "path";

	public static final String REQUEST_METHOD_MDC_KEY = "method";

	public static final String CURRENT_USER_ID_MDC_KEY = "currentUserId";

	@Override
	protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
			@NonNull FilterChain filterChain) throws ServletException, IOException {

		long startTime = System.currentTimeMillis();
		String requestId = getRequestId(request);

		try {

			MDC.put(REQUEST_ID_MDC_KEY, requestId);
			MDC.put(REQUEST_METHOD_MDC_KEY, request.getMethod());
			MDC.put(REQUEST_PATH_MDC_KEY, request.getRequestURI());
			MDC.put(CURRENT_USER_ID_MDC_KEY, getCurrentUserId());
			response.setHeader(DefaultHeaders.REQUEST_ID_HEADER, requestId);

			filterChain.doFilter(request, response);

		} finally {
			long timeTaken = System.currentTimeMillis() - startTime;
			log.info("FINISHED PROCESSING TIME TAKEN = {}ms WITH STATUS {}", timeTaken, response.getStatus());
			// Always clean up so pooled servlet threads don't leak MDC
			MDC.clear();
		}
	}

	private String getRequestId(HttpServletRequest request) {
		String requestId = request.getHeader(DefaultHeaders.REQUEST_ID_HEADER);
		if (Objects.isNull(requestId) || requestId.isBlank()) {
			requestId = java.util.UUID.randomUUID().toString();
			request.setAttribute(DefaultHeaders.REQUEST_ID_HEADER, requestId);
		}
		return requestId;
	}

	private String getCurrentUserId() {

		String undefindUserId = "undefined-user-id";
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
			return undefindUserId;
		}

		Object principal = auth.getPrincipal();
		if (principal instanceof KeycloakPrincipal<?> kp && kp.getKeycloakSecurityContext() != null
				&& kp.getKeycloakSecurityContext().getToken() != null) {
			String userId = kp.getKeycloakSecurityContext().getToken().getSubject();
			return Objects.nonNull(userId) ? userId : undefindUserId;
		}

		String userId = auth.getName();
		return Objects.nonNull(userId) ? userId : undefindUserId;
	}

}
