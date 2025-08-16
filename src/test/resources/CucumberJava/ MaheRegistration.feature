Feature: To validate using with AdactinHotelApp
 
 
@regression  @Mahe003 
Scenario Outline: To validate using with Login credentials
 
Given user starts with "chrome"  browser
And user Launch app with url  is "https://adactinhotelapp.com/"  
When user click of New Registration is "//a[text()='New User Register Here']" 
And user that verify Title is "Adactin.com - New User Registration" 
When user enters into a New Registration of details using key value

|username     |password   |Re-password|Full-name        |Email                     |captcha|
|Mahesh0806|Mahe@123|Mahe@123   |Prince Mahesh|mahesh@gmail.com| india    |
 
 
 

 

  
 

 