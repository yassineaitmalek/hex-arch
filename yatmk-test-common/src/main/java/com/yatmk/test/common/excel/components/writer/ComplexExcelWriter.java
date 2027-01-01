package com.yatmk.test.common.excel.components.writer;

import java.util.Objects;
import java.util.stream.IntStream;
import lombok.Getter;
import lombok.Setter;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;

@Getter
@Setter
public abstract class ComplexExcelWriter<T> implements ExcelSheetWriter {

	@Getter
	private final T entity;

	@Getter
	private final String sheetName;

	private Sheet sheet;

	private Workbook workbook;

	public ComplexExcelWriter(T entity, String sheetName) {
		this.entity = entity;
		this.sheetName = sheetName;
	}

	public abstract void writeSheet(T entity);

	@Override
	public void write(Workbook workbook) {
		Objects.requireNonNull(workbook, "Workbook cannot be null");
		this.workbook = workbook;
		Sheet sheet = workbook.createSheet(getSheetName());
		this.sheet = sheet;
		if (Objects.nonNull(entity)) {
			writeSheet(entity);
		}
		autoSize();
	}

	public void autoSize() {
		if (Objects.isNull(sheet)) {
			return;
		}
		IntStream.range(0, 11).forEach(sheet::autoSizeColumn);
	}

	public Font blackFont(short value) {
		if (Objects.isNull(workbook)) {
			throw new IllegalArgumentException("Workbook cannot be null");
		}
		Font font = workbook.createFont();
		font.setColor(IndexedColors.BLACK.index);
		font.setBold(true);
		font.setFontHeight((short) 10);
		font.setFontHeightInPoints(value);

		return font;
	}

	public Font whiteFont(Short value) {
		Font font = workbook.createFont();
		font.setColor(IndexedColors.WHITE.index);
		font.setBold(true);
		font.setFontHeight((short) 10);
		font.setFontHeightInPoints(value);

		return font;
	}

	public CellStyle styleOutside(Font font) {
		CellStyle style = workbook.createCellStyle();
		style.setAlignment(HorizontalAlignment.CENTER);
		style.setVerticalAlignment(VerticalAlignment.CENTER);
		style.setFont(font);
		style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		return style;
	}

	public CellStyle styleIntside(Font font) {
		CellStyle style = workbook.createCellStyle();
		style.setAlignment(HorizontalAlignment.CENTER);
		style.setVerticalAlignment(VerticalAlignment.CENTER);
		style.setFont(font);
		style.setFillForegroundColor(IndexedColors.YELLOW1.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		return style;
	}

	public CellStyle styleSubRow(Font font) {
		CellStyle style = workbook.createCellStyle();
		style.setAlignment(HorizontalAlignment.CENTER);
		style.setVerticalAlignment(VerticalAlignment.CENTER);
		style.setFont(font);
		style.setFillForegroundColor(IndexedColors.AQUA.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		return style;
	}

	public CellStyle styleNeutral(Font font) {
		CellStyle style = workbook.createCellStyle();
		style.setAlignment(HorizontalAlignment.CENTER);
		style.setVerticalAlignment(VerticalAlignment.CENTER);
		style.setFont(font);

		return style;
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

	public void addLabel(int column, int row, Object attribute, CellStyle style) {
		Row rowObj = getOrCreateRow(row);
		Cell cell = rowObj.createCell(column);
		cell.setCellValue(print(attribute));
		cell.setCellStyle(style);
	}

	public static <T> ComplexExcelWriter<T> empty(String newSheetName) {
		return new ComplexExcelWriter<T>(null, newSheetName) {
			@Override
			public void writeSheet(T entity) {
				// empty writer
			}

		};
	}
}
