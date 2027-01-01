package com.yatmk.test.ports.infrastructure;

import java.util.Set;

public interface UserService {

	public String getCurrentUserId();

	public Set<String> getCurrentUserRoles();

}
