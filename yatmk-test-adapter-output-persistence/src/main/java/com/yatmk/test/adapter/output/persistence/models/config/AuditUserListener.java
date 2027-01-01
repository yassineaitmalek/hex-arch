package com.yatmk.test.adapter.output.persistence.models.config;

import com.yatmk.test.ports.infrastructure.UserService;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AuditUserListener {

	private static volatile UserService userService;

	public AuditUserListener() {
		// Required by JPA/Hibernate fallback instantiation
	}

	@Autowired
	public AuditUserListener(UserService injectedUserService) {
		AuditUserListener.userService = injectedUserService;
	}

	@PrePersist
	public void onPrePersist(Object entity) {
		if (!(entity instanceof BaseEntity)) {
			return;
		}
		BaseEntity base = (BaseEntity) entity;
		String currentUser = resolveUser();
		if (base.getCreatedBy() == null) {
			base.setCreatedBy(currentUser);
		}
		base.setLastModifiedBy(currentUser);
	}

	@PreUpdate
	public void onPreUpdate(Object entity) {
		if (!(entity instanceof BaseEntity)) {
			return;
		}
		((BaseEntity) entity).setLastModifiedBy(resolveUser());
	}

	private String resolveUser() {
		return userService != null ? userService.getCurrentUserId() : "SYSTEM";
	}
}