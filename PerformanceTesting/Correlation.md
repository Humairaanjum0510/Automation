Correlation
It is process of exxtracting some value from response of step and reffering it into thr request of another subsequent step in c/as correlation
Referencing is done at run time dunamically so it is also called dynamic reference

Step 1-Extract dynamic value from the response of a step
Step 2-Refer extracted value in request of subsequent step

How to use Regular Expression Extractor for Correlation

. Step1: Create a Test Plan where you want to do dynamic referencing in Jmeter.
. Step2: Add Regular Expression Extractor in the Step from where response value(s) needs to be

extracted.

. Step3.Refer the extracted value(referred by Reference Name) into subsequent step.
. Step4. Run and Validate.

. You can use RegExp Tester in View Results Tree to test regular expressions directly on response data.

regexr.com