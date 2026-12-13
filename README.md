# Programming-Assignment-1
## Panodbhorn Kongsanguansuk
## 690755904
## "I wrote this code myself and did not use generative AI to produce any part of it."

How to compile
--------------
Put P1.java, Student.java and the CSV file in the same folder, then run:

    javac *.java

How to run
----------
    java P1 -n studentlist_953102_701000point.csv    (sort by student ID, smallest to largest)
    java P1 -f studentlist_953102_701000point.csv    (sort by first name, A to Z)
    java P1 -l studentlist_953102_701000point.csv    (sort by last name, A to Z)

If the option is missing or wrong, the program prints:

    Usage: java P1 <-n|-f|-l> <csv file>

Output
