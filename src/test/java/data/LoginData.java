package data;

import java.io.FileInputStream;

public class LoginData extends BaseData{
	   private Object[][] getLoginData;

     public LoginData() {
    	 try {
    		   FileInputStream stram = loadData("\\src\\main\\java\\excel\\Admin.xlsx");
    		   getLoginData = getData(stram, 0, 1);
    	 }
    	 catch (Exception e) {
 	        System.out.println("Error loading Excel data: " + e.getMessage());
		}
     }
     public Object[][] getLoginData() {
         return getLoginData;
     }
}
