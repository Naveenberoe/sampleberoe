package com.hybrid.framework.dataproviders;

import org.testng.annotations.DataProvider;

import com.hybrid.framework.utils.CsvDataUtil;
import com.hybrid.framework.utils.ExcelUtil;

public class TestDataProvider {

    @DataProvider(name = "excelData")
    public static Object[][] excelData() {
        return ExcelUtil.readSheet("testdata/login-data.xlsx", "Sheet1");
    }

    @DataProvider(name = "loginCsvData", parallel = false)
    public static Object[][] loginCsvData() {
        return CsvDataUtil.toDataProviderArray("testdata/login-data.csv");
    }
}
