Feature: To validate using with AdactinHotelApp
 
 
@regression  @Mahe002 
Scenario: To validate using with Login credentials
 
Given user starts with "chrome"  browser
And user Launch app with url  is "https://adactinhotelapp.com/"  
When user  into xpath is "//input[@name='username']" and text enters into "Mahesh0806"
And user  into xpath is "//input[@name='password']" and text enters into "Mahe@123"
Then user enters into click of Loginbutton is "//input[@type='Submit']"
And user that verify Title is "Adactin.com - Search Hotel"

 