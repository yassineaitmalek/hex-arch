package com.yatmk.test.infrastructure.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.yatmk.test.ports.domain.test.TestCreation;
import com.yatmk.test.ports.domain.test.TestDTO;
import com.yatmk.test.ports.domain.test.TestUpdate;
import com.yatmk.test.ports.infrastructure.TestBusinessService;
import com.yatmk.test.ports.output.TestDAO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class TestBusinessServiceImpl implements TestBusinessService {

	private final TestDAO testDAO;

	@Override
	public TestDTO create(TestCreation creation) {
		return testDAO.save(creation);
	}

	@Override
	public List<TestDTO> getAudit(Long id) {
		return testDAO.getAudit(id);
	}

	@Override
	public TestDTO get(Long id) {
		return testDAO.get(id);
	}

	@Override
	public void delete(Long id) {
		testDAO.delete(id);
	}

	@Override
	public TestDTO update(Long id, TestUpdate update) {
		return testDAO.update(id, update);
	}

}
