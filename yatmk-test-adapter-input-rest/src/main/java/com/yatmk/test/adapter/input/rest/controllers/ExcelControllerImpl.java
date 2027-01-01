package com.yatmk.test.adapter.input.rest.controllers;

import com.yatmk.test.adapter.input.rest.config.AbstractResponseController;
import com.yatmk.test.adapter.input.rest.controllers.example.TestSimpleExcelWriter;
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
import java.io.InputStream;
import lombok.RequiredArgsConstructor;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequiredArgsConstructor
public class ExcelControllerImpl implements ExcelController, AbstractResponseController {

	private final ExcelService excelService;

	@Override
	public ResponseEntity<byte[]> downloadSimpleXLSX() {
		SimpleExcelWriter<TestDTO> writer = new TestSimpleExcelWriter();

		ExcelSheetExporter excelSheetExporter = excelService.exportWorkBook(ExcelType.XLSX, "TestModelSimple", writer);

		return download(ApiDownloadInput.builder().bytes(excelSheetExporter.getBytes())
				.fileName(excelSheetExporter.getFileName()).ext(excelSheetExporter.getExt()).build());
	}

	@Override
	public ResponseEntity<ApiDataResponse<Object>> importSimpleXLSX(
			@ParameterObject @ModelAttribute FileInput fileDTO) {
		try (InputStream in = fileDTO.getFile().getInputStream()) {
			Object result = excelService.readExcel(in, ExcelType.XLSX, true);
			return ok(result);
		} catch (Exception e) {
			throw new ServerSideException(e);
		}
	}

}
