[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/XtnYW8HN)
# Assignment-003
The objective of this assignment is to develop the Students class, which will model a student entity with various attributes, including first name, last name, middle initial, student ID, age, final grade, and letter grade. Through this exercise, you will gain practical experience in defining attributes, constructing classes, implementing accessor (getter) and mutator (setter) methods, managing user input via specialized methods, and utilizing classes and objects effectively.

**Requirements:**  
**1.  Analyzing Assignment**  
Before beginning the implementation of the Students class, please review the class structure of this class in the provided starter code.  
Next, read through the code in RunMe.java to understand its functionality.  
Subsequently, examine the source code in ReadUserInfo.java and aim to comprehend its purpose.

**2.  Attributes (Fields):**  
Implement the following private attributes for the Students class:  
> String firstName - The student's first name.  
> String lastName - The student's last name.  
> char middleInitial - The student's middle initial.  
> int studentId - The unique student ID number.  
> int studentAge - The student's age.  
> double finalGrade - The student's final numerical grade.  
> char letterGrade - The student's final letter grade.  

**3.	Constructors:**  
Implement two constructors:  
> A default constructor that initializes all attributes to default values ("", 0, or ' ' as applicable).  
> A parameterized constructor that allows you to initialize all attributes with specific values passed as arguments.  

**4.	Accessor (Getter) Methods:**  
Implement public methods to retrieve the values of all private attributes.  
> getFirstName()  
> getLastName()  
> getMiddleInitial()  
> getStudentId()  
> getStudentAge()  
> getFinalGrade()  
> getLetterGrade()  

**5.	Mutator (Setter) Methods:**  
Implement public methods to update the values of all private attributes.  
> setFirstName(String first)  
> setLastName(String last)  
> setMiddleInitial(char midInit)  
> setStudentId(int id)  
> setStudentAge(int age)  
> setFinalGrade(double grade)  
> setLetterGrade(char letterGrade)  

**6.	Set Information from Keyboard:**  
Implement three additional methods that use a ReadUserInfo object to set the student's firstName, middleInitial, and lastName using keyboard input:  

> setKeyboardFirst(ReadUserInfo readInfo) - Uses the string returned by the readFirstName() method from ReadUserInfo class to set the firstName.  
> setKeyboardMiddleInitial(ReadUserInfo readInfo) - Uses the character returned by readMiddleInitial() method from ReadUserInfo class to set the middleInitial.  
> setKeyboardLast(ReadUserInfo readInfo) - Uses the string returned by the readLastName()  method from ReadUserInfo class to set the lastName.  

**7.	Testing:**  
You may execute the RunMe.java class at any point during the implementation of this assignment to evaluate your progress.  

**Deliverables:**  
Please ensure that you push your work to submit it for this assignment.

**Additional Notes:**  
•	Follow standard Java naming conventions and maintain good coding practices such as commenting your code where appropriate.  
•	This assignment is focused on practicing encapsulation principles in object-oriented programming (OOP).  


