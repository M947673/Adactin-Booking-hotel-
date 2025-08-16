Feature: To validate using with AdactinHotelApp
 
 
@regression  @Mahe001 
Scenario Outline: To validate using with Login credentials
 
Given user starts with "chrome"  browser
And user Launch app with url  is "https://adactinhotelapp.com/"  
When user  into xpath is "//input[@name='username']" and text enters into "<username>"
And user  into xpath is "//input[@name='password']" and text enters into "<password>"
Then user enters into click of Loginbutton is "//input[@type='Submit']"
And user that verify Title is "<ExpTitle>"
 
 
Examples:
 
 |username     | password    |ExpTitle |
 |Mahesh0806 |Mahe@006 |Adactin.com - Hotel Reservation System |
 |Mahesh7809 | Mahe@123 |Adactin.com - Hotel Reservation System |
 |Mahesh7809 |Mahe@006|Adactin.com - Hotel Reservation System |
 |Mahesh0806| Mahe@123| Adactin.com - Search Hotel |
 
 

 