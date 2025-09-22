package utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {

    // DataProvider 1
    @DataProvider(name = "LoginData")
    public String[][] getData() throws IOException {
        String path = ".\\testData\\Opencart_LoginData.xlsx"; // taking Excel file from testData folder

        ExcelUtilities xlutil = new ExcelUtilities(path); // creating an object for ExcelUtilities

        int totalRows = xlutil.getRowCount("Sheet1");
        int totalCols = xlutil.getCellCount("Sheet1", 1);

        // created a two-dimensional array to store login data (user & password)
        String logindata[][] = new String[totalRows][totalCols];

        // read the data from Excel and store in two-dimensional array
        for (int i = 1; i <= totalRows; i++) { // rows start from 1 (assuming first row is header)
            for (int j = 0; j < totalCols; j++) { // columns start from 0
                logindata[i - 1][j] = xlutil.getCellData("Sheet1", i, j); // store data from Excel
            }
        }
        return logindata; // returning the two-dimensional array
    }

    // DataProvider 2

    // DataProvider 3

    // DataProvider 4
}
