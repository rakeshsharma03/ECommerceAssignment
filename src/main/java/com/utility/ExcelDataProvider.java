package com.utility;

import org.testng.annotations.DataProvider;

public class ExcelDataProvider {

    ConfigReader config = new ConfigReader();

    @DataProvider(name = "LoginData")
    public Object[][] getLoginData() throws Exception {

        ExcelUtility excel = new ExcelUtility(
                config.getLoginExcelPath(),
                "Login");

        int rows = excel.getRowCount();

        Object[][] data = new Object[rows][2];

        for (int i = 1; i <= rows; i++) {

            data[i - 1][0] = excel.getCellData(i, 0);
            data[i - 1][1] = excel.getCellData(i, 1);

        }

        return data;
    }

    @DataProvider(name = "BillingData")
    public Object[][] getBillingData() throws Exception {

        ExcelUtility excel = new ExcelUtility(
                config.getBillingExcelPath(),
                "Billing");

        int rows = excel.getRowCount();

        Object[][] data = new Object[rows][11];

        for (int i = 1; i <= rows; i++) {

            for (int j = 0; j < 11; j++) {

                data[i - 1][j] = excel.getCellData(i, j);

            }

        }

        return data;
    }
}