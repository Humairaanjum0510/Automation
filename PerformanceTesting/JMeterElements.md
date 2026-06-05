Elements in JMeter -
The different component of Jmeter are called Elements.Each Element is designed for specific purpose


Thread Group 
-Collection of threads
-Each thread **represent one user**
-Eg : If u set number of threads as 100, JMeter will create and simulate 100 user requests to server under test

Samplers
-Samplers are **different type of request** send by Thread group
-The user request could be FTP Request, HTTP ,JDBC Request ,etc

Listeners
-It **shows results of test execution**
-Results can be in different format such as tree,table,graph or log file
-**Graph**= Display **server response time on graph**
-**Tree**= User request in basic **HTML format**
-**Table**= summary of test result in **table format**
-**Log**= Summary of test result in **text file**

Configuration Elements
Specify common variables used in Samplers


Step 1 : Start JMeter
Step 2 : Create TestPlan
Step 3 : Create Thread Group(Users)
Step 4 : Add a Sampler(HTTP)
Step 5 : Add Listeners(Result type)
Step 6 : Run Test Plan
Step 7 : Save Test Plan


