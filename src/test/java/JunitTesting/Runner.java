package JunitTesting;





//old version

//@RunWith(Cucumber.class)
//@CucumberOptions(features="D:\\New folder\\Cucumber\\src\\test\\resources\\CucumberJava\\HashMapCasesAdactin.feature",
//                                glue="Steps",
//                                stepNotifications= true,
//                                dryRun=true,
//                                tags="@Mahe006")

 

 

//@Suite
//@SelectClasspathResource("CucumberJava/HashMapCasesAdactin.feature")
//@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "Steps")
//@ConfigurationParameter(key = "STEP_NOTIFICATIONS_ENABLED_PROPERTY_NAME", value = "true")
//@ConfigurationParameter(key = "DRY_RUN_PROPERTY", value = "true")
//@IncludeTags("Mahe006")
//public class CucumberTest {
//}




//New Version
/*
@Suite
@SelectClasspathResource("Cucumber\\src\\test\\resources\\CucumberJava\\Restaraunt.feature")
@ConfigurationParameter(value = "Steps", key = "Steps")
@ConfigurationParameter(value = "true", key = "true")
@ConfigurationParameter(value = "true", key = "true")
@IncludeTags("Mahe006")*/

public class Runner {

}
