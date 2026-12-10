package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources" ,
                           glue = "com.ToolShopHybridFramework",
                           plugin = {"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" },
                           dryRun = false)
public class Runner extends AbstractTestNGCucumberTests
{



}
