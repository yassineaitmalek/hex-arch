package com.yatmk.test.common.excel.components.writer;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;

import lombok.Getter;

public abstract class SimpleExcelWriter<T> implements ExcelSheetWriter {

	@Getter
	private final List<String> header;

	@Getter
	private final List<T> lines;

	@Getter
	private final String sheetName;

	private Sheet sheet;

	private Workbook workbook;

	public SimpleExcelWriter(List<String> header, List<T> lines, String sheetName) {
		this.header = header;
		this.lines = lines;
		this.sheetName = sheetName;
	}

	public abstract void write(T entity, int row);

	@Override
	public void write(Workbook workbook) {
		Objects.requireNonNull(workbook, "Workbook cannot be null");
		this.workbook = workbook;
		Sheet sheet = workbook.createSheet(getSheetName());
		this.sheet = sheet;
		this.createHeader();
		this.createLines();
		autoSize();
	}

	private void autoSize() {
		if (Objects.isNull(sheet)) {
			return;
		}
		IntStream.range(0, sheet.getRow(0)
				.getPhysicalNumberOfCells())
				.forEach(sheet::autoSizeColumn);
	}

	private void createLines() {
		if (Objects.isNull(sheet)) {
			return;
		}
		if (Objects.isNull(lines) || lines.isEmpty()) {
			return;
		}
		int row = 1;
		for (T line : lines) {
			if (Objects.isNull(line)) {
				continue;
			}
			write(line, row);
			row++;
		}

	}

	private void createHeader() {
		if (Objects.isNull(sheet)) {
			return;
		}
		CellStyle style = style();
		int col = 0;
		int row = 0;
		List<String> headers = getHeader();
		if (Objects.isNull(headers) || headers.isEmpty()) {
			return;
		}
		for (String caption : headers) {
			addCaption(col, row, caption, style);
			col++;
		}
		sheet.setAutoFilter(new CellRangeAddress(0, 0, 0, headers.size() - 1));
	}

	private String print(Object attribute) {
		if (Objects.isNull(attribute)) {
			return "";
		}
		return attribute.toString();
	}

	private Row getOrCreateRow(int rowIndex) {
		if (Objects.isNull(sheet)) {
			throw new IllegalStateException("Sheet is null, cannot create row");
		}
		Row row = sheet.getRow(rowIndex);
		if (Objects.isNull(row)) {
			row = sheet.createRow(rowIndex);
		}
		return row;
	}

	private void addCaption(int column, int row, Object attribute, CellStyle style) {
		Row rowObj = getOrCreateRow(row);
		Cell cell = rowObj.createCell(column);
		cell.setCellValue(print(attribute));
		cell.setCellStyle(style);
	}

	public void addLabel(int column, int row, Object attribute) {
		Row rowObj = getOrCreateRow(row);
		Cell cell = rowObj.createCell(column);
		cell.setCellValue(print(attribute));

	}

	private Font font() {
		if (Objects.isNull(workbook)) {
			throw new IllegalArgumentException("Workbook cannot be null");
		}
		Font font = workbook.createFont();
		font.setColor(IndexedColors.BLACK.index);
		font.setBold(true);
		font.setFontHeight((short) 10);
		font.setFontHeightInPoints((short) 10);
		return font;
	}

	private CellStyle style() {
		if (Objects.isNull(workbook)) {
			throw new IllegalArgumentException("Workbook cannot be null");
		}
		CellStyle style = workbook.createCellStyle();
		style.setAlignment(HorizontalAlignment.CENTER);
		style.setFont(font());
		return style;
	}

	public static <T> SimpleExcelWriter<T> empty(List<String> newHeader, String newSheetName) {
		return new SimpleExcelWriter<T>(
				newHeader,
				Collections.emptyList(),
				newSheetName) {
			@Override
			public void write(T entity, int row) {
				// empty writer
			}

		};
	}

}
