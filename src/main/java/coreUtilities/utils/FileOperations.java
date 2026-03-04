package coreUtilities.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;

public class FileOperations 
{
	public JSONParser jsonParser;
	public JSONObject jsonObject;
	public Fillo fillo;
	public Connection connection;
	public Properties properties;
	
	/**
     * This method is useful to read the excel sheet based on the Filename and sheet name. It'll return the values for the respective
     * sheet in {@link Map} where the first column name as a key and the value as per the value entered in econd column.
     * @param excelFilePath - {@link String} excel sheet location
     * @param sheetName - {@link String} Sheet name to read the excel
     * @return {@link Map}
     * @throws Exception
     */
	public Map<String, String> readExcelPOI(String excelFilePath, String sheetName) throws FilloException
    {
        Map<String, String> dataMap = new HashMap<>();

        try
        {
            FileInputStream fis = new FileInputStream(excelFilePath);
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            Iterator<Row> rows = sheet.iterator();

            boolean firstRow = true;

            while(rows.hasNext())
            {
                Row row = rows.next();

                Cell keyCell = row.getCell(0);
                Cell valueCell = row.getCell(1);

                if(keyCell == null || valueCell == null)
                    continue;

                String key = getCellValue(keyCell).trim();
                String value = getCellValue(valueCell).trim();

                // Skip header ONLY if header present
                if(firstRow && key.equalsIgnoreCase("key"))
                {
                    firstRow = false;
                    continue;
                }

                firstRow = false;

                if(!key.isEmpty())
                    dataMap.put(key, value);
            }

            workbook.close();
            fis.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        return dataMap;
    }

    private String getCellValue(Cell cell)
    {
        if(cell == null)
            return "";

        switch(cell.getCellType())
        {
            case STRING:
                return cell.getStringCellValue();

            case NUMERIC:
                if(DateUtil.isCellDateFormatted(cell))
                    return cell.getDateCellValue().toString();
                else
                    return String.valueOf((long)cell.getNumericCellValue());

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());

            case FORMULA:
                return cell.getCellFormula();

            case BLANK:
            default:
                return "";
        }
    }
}