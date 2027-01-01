package com.yatmk.test.adapter.input.rest.controllers.example;

import com.yatmk.test.common.excel.components.writer.SimpleExcelWriter;
import com.yatmk.test.ports.domain.test.TestDTO;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

public class TestSimpleExcelWriter extends SimpleExcelWriter<TestDTO> {

	public TestSimpleExcelWriter() {

		super(Arrays.asList("id", "str1", "str2", "str3", "str4"),
				LongStream.range(1, 1000).mapToObj(TestDTO::new).collect(Collectors.toList()), "TestModelSimple");
	}

	@Override
	public void writeRow(TestDTO entity, int row) {
		int column = 0;
		addLabel(column++, row, entity.getId());
		addLabel(column++, row, entity.getAttr1());
		addLabel(column++, row, entity.getAttr2());
		addLabel(column++, row, entity.getAttr3());
		addLabel(column++, row, entity.getAttr4());
	}

};
