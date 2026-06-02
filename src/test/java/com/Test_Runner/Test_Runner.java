package com.Test_Runner;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import com.Base_Class.Base_Class;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(features="C:\\Users\\Admin\\eclpworksp\\CRM.Panel\\src\\test\\java\\com.Feature_File\\CRM.feature",
glue = {"com.Step_Definition"},
dryRun = false,
monochrome = !true, 
tags = " ",
plugin = {"pretty" ,"summary" , "html:target/cucumber-reports.html"})
public class Test_Runner {
	@BeforeClass
	public static void setup() {
		Base_Class.Browser_lauch();
		Base_Class.maximize();
	}
}
