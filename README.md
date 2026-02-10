How to Run

Clone or download the project

Open it in an IDE (Eclipse / IntelliJ)

Ensure ChromeDriver is properly set up

Run the DemoMultipleNestedFrame class

📄 Code Explanation (High Level)

Opens the QSpiders iframe demo page

Clicks on Multiple iframe

Switches to the first iframe

Enters email and password

Switches back to default content

Switches to the second iframe

Enters username and password

Closes the browser

🌐 Demo URL Used
https://demoapps.qspiders.com/ui/frames?sublist=0
By using this project, you will understand:

How to locate iframes using CSS and XPath

How to switch between multiple iframes

When to use defaultContent() in SeleniumIframe/
 └── DemoMultipleNestedFrame.java
Features

Launches Chrome browser using Selenium WebDriver

Navigates to a demo page with multiple iframes

Switches between:

Main page

First iframe

Second iframe

Performs form input inside each iframe

Demonstrates use of:

switchTo().frame()

switchTo().defaultContent()
