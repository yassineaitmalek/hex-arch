package com.yatmk.test.ports.infrastructure;

import com.yatmk.test.ports.domain.test.TestCreation;
import com.yatmk.test.ports.domain.test.TestDTO;
import com.yatmk.test.ports.domain.test.TestUpdate;
import java.util.List;

/**
 * Business service port for Test domain operations.
 *
 * This interface defines the contract for creating, retrieving, auditing,
 * updating, and deleting Test entities within the hexagonal architecture.
 * Implementations should provide the business logic for each operation.
 */
public interface TestBusinessService {

	/**
	 * Creates a new test entity.
	 *
	 * @param creation
	 *            the test creation data
	 * @return the created test DTO
	 */
	public TestDTO create(TestCreation creation);

	/**
	 * Gets the audit history for a test by ID.
	 *
	 * @param id
	 *            the test ID
	 * @return the list of audit records
	 */
	public List<TestDTO> getAudit(Long id);

	/**
	 * Retrieves a test entity by its ID.
	 *
	 * @param id
	 *            the test ID
	 * @return the test DTO, or null if not found
	 */
	public TestDTO get(Long id);

	/**
	 * Deletes a test entity by ID.
	 *
	 * @param id
	 *            the test ID
	 */
	public void delete(Long id);

	/**
	 * Updates a test entity by ID.
	 *
	 * @param id
	 *            the test ID
	 * @param update
	 *            the update data
	 * @return the updated test DTO
	 */
	public TestDTO update(Long id, TestUpdate update);

}
