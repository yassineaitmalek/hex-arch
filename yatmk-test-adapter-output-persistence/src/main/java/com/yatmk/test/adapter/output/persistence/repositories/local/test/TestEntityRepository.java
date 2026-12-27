package com.yatmk.test.adapter.output.persistence.repositories.local.test;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.modelmapper.ModelMapper;
import org.springframework.data.history.Revisions;
import org.springframework.stereotype.Repository;

import com.yatmk.test.adapter.output.persistence.mappers.TestEntityMapper;
import com.yatmk.test.adapter.output.persistence.models.local.TestEntity;
import com.yatmk.test.ports.domain.exception.ResourceNotFoundException;
import com.yatmk.test.ports.domain.test.TestCreation;
import com.yatmk.test.ports.domain.test.TestDTO;
import com.yatmk.test.ports.domain.test.TestUpdate;
import com.yatmk.test.ports.output.TestDAO;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class TestEntityRepository implements TestDAO {

	@PersistenceContext
	private final EntityManager entityManager;

	private final JpaTestEntityRepository jpaTestEntityRepository;

	private final ModelMapper modelMapper;

	private final TestEntityMapper testEntityMapper;

	private TestEntity getEntity(Long id) {
		Objects.requireNonNull(id, "id must not be null");
		Optional<TestEntity> testEntityOptional = jpaTestEntityRepository.findById(id);
		if (testEntityOptional.isEmpty()) {
			throw new ResourceNotFoundException("test with id " + id + " not found");
		}
		return testEntityOptional.get();
	}

	private List<TestEntity> getEntityRevisions(Long id) {
		Objects.requireNonNull(id, "id must not be null");
		Revisions<Long, TestEntity> revisions = jpaTestEntityRepository.findRevisions(id);
		if (Objects.isNull(revisions) || revisions.isEmpty()) {
			throw new ResourceNotFoundException("test with id " + id + " not found");
		}
		return revisions.stream()
				.map(e -> e.getEntity())
				.collect(Collectors.toList());
	}

	@Override
	public TestDTO save(TestCreation testCreation) {
		Objects.requireNonNull(testCreation, "testCreation must not be null");
		TestEntity testEntity = modelMapper.map(testCreation, TestEntity.class);
		Objects.requireNonNull(testEntity, "testEntity must not be null");
		jpaTestEntityRepository.save(testEntity);
		return testEntityMapper.toDTO(testEntity);
	}

	@Override
	public List<TestDTO> getAudit(Long id) {
		return this.getEntityRevisions(id)
				.stream()
				.filter(Objects::nonNull)
				.map(testEntityMapper::toDTO)
				.collect(Collectors.toList());

	}

	@Override
	public TestDTO get(Long id) {
		TestEntity testEntity = this.getEntity(id);
		return testEntityMapper.toDTO(testEntity);

	}

	@Override
	public void delete(Long id) {
		Objects.requireNonNull(id, "id must not be null");
		jpaTestEntityRepository.deleteById(id);
	}

	@Override
	public TestDTO update(Long id, TestUpdate update) {
		Objects.requireNonNull(update, "update must not be null");
		TestEntity testEntity = this.getEntity(id);
		modelMapper.map(update, testEntity);
		jpaTestEntityRepository.save(testEntity);
		return testEntityMapper.toDTO(testEntity);
	}

	public List<TestEntity> findAll() {
		TypedQuery<TestEntity> query = entityManager
				.createQuery("SELECT p FROM TestEntity p", TestEntity.class);
		return query.getResultList();
	}

	public TestEntity findById(Long id) {
		TypedQuery<TestEntity> query = entityManager.createQuery("SELECT p FROM TestEntity p where p.id = :id",
				TestEntity.class);
		query.setParameter("id", id);
		TestEntity testEntity = query.getSingleResult();

		if (Objects.isNull(testEntity)) {
			throw new ResourceNotFoundException("test with id " + id + " not found");
		}
		return testEntity;
	}

	public Long count() {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Long> cq = cb.createQuery(Long.class);
		Root<TestEntity> rt = cq.from(TestEntity.class);
		cq.select(cb.count(rt));
		return entityManager.createQuery(cq).getSingleResult();
	}

}
