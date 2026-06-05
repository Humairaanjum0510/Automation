Logic Contoller
-Let you handle the order or processing Samplers/Requests in Thread
-It will decide "When & How" to send a reqquest to web server


If u want to run specific request for number of times add loop controller nd put request in it.

1)Simple Controller= Type of container
2)Modular Controller=   Container to have login multiple times,to call existing request
3)Test fragment
4)Include Contoller
5)Random Controller-Excute any request randomly
6)Random Order Contoller= excute all request in random order
7)Interleave Contoller= As loop runs,it excutes one request at a time in another another loop sequentially

eg
Random Controller
Adminlogin
userlogin
Interleave Controller
Registration
Booking

Loop 1=any 1 frm random and registartion
Loop 2=any 1 frm random and booking


8)Throughput Controller-Bui;d a Distributed Load Test
Create Different thred groups and alot home,register,bookng in it with 2,3,5 users
Same just use throughput controller instead of diffrent thread grps