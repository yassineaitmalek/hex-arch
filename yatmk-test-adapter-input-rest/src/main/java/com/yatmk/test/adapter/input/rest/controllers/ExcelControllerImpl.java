package com.yatmk.test.adapter.input.rest.controllers;

import java.io.InputStream;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RestController;

import com.yatmk.test.adapter.input.rest.config.AbstractResponseController;
import com.yatmk.test.common.excel.ExcelService;
import com.yatmk.test.common.excel.ExcelType;
import com.yatmk.test.common.excel.components.writer.ExcelSheetExporter;
import com.yatmk.test.common.excel.components.writer.SimpleExcelWriter;
import com.yatmk.test.ports.domain.dto.FileInput;
import com.yatmk.test.ports.domain.exception.ServerSideException;
import com.yatmk.test.ports.domain.presentation.ApiDataResponse;
import com.yatmk.test.ports.domain.presentation.ApiDownloadInput;
import com.yatmk.test.ports.domain.test.TestDTO;
import com.yatmk.test.ports.input.rest.ExcelController;

import lombok.RequiredArgsConstructor;

@Validated
@RestController
@RequiredArgsConstructor
public class ExcelControllerImpl implements ExcelController, AbstractResponseController {

	public static final String PATH = "/api/excel-io";

	private final ExcelService excelService;

	@Override
	public ResponseEntity<byte[]> downloadSimpleXLSX() {
		SimpleExcelWriter<TestDTO> writer = new SimpleExcelWriter<TestDTO>(
				Arrays.asList("id", "str1", "str2", "str3", "str4"),
				LongStream.range(1, 1000)
						.mapToObj(TestDTO::new)
						.collect(Collectors.toList()),
				"TestModelSimple"

		) {
			@Override
			public void write(TestDTO entity, int row) {
				int column = 0;
				addLabel(column++, row, entity.getId());
				addLabel(column++, row, entity.getAttr1());
				addLabel(column++, row, entity.getAttr2());
				addLabel(column++, row, entity.getAttr3());
				addLabel(column++, row, entity.getAttr4());
			}

		};

		ExcelSheetExporter excelSheetExporter = excelService.exportWorkBook(ExcelType.XLSX, "TestModelSimple", writer);

		return download(
				ApiDownloadInput.builder().bytes(excelSheetExporter.getBytes())
						.fileName(excelSheetExporter.getFileName()).ext(excelSheetExporter.getExt()).build());
	}

	@Override
	public ResponseEntity<ApiDataResponse<Object>> importSimpleXLSX(
			@ParameterObject @ModelAttribute FileInput fileDTO) {
		try (InputStream in = fileDTO.getFile().getInputStream()) {
			return ok(() -> excelService.readExcel(in, ExcelType.XLSX, true));
		} catch (Exception e) {
			throw new ServerSideException(e);
		}
	}

}
