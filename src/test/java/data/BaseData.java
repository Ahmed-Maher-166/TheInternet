package data;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class BaseData {
FileInputStream stream=  null;

 public FileInputStream loadData(String Path) {
     String filePath= System.getProperty("user.dir")+Path;
	 File file = new File(filePath);
     if (!file.exists()) {
         throw new RuntimeException("Excel file not found: " + filePath);
         }

     try {
         stream = new FileInputStream(file);
     } catch (IOException e) {
         System.out.println("Error opening file: " + e.getMessage());
     }

     return stream;
	}
 public Object[][] getData(FileInputStream streams , int getSheetAt ,int skipRow) throws IOException{
     
	XSSFWorkbook workBook = new XSSFWorkbook(streams);
    XSSFSheet contactSheet = workBook.getSheetAt(getSheetAt);
    int nRows = contactSheet.getLastRowNum() + skipRow; // no header
    int nCols = contactSheet.getRow(0).getLastCellNum();

    Object[][] excelData = new Object[nRows][nCols];

    for (int i = 0; i < nRows; ++i) {
       XSSFRow currentRow = contactSheet.getRow(i);
       for (int j = 0; j < nCols; ++j) {
         if (currentRow.getCell(j) != null) {
             excelData[i][j] = currentRow.getCell(j).toString();
         } else {
             excelData[i][j] = "";  
         }
     }
 }	
		 workBook.close();
		 return excelData;
}


}
