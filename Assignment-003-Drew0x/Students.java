
public class Students {
	// Attributes
    private String firstName;
    private String lastName;
    private char middleInitial;
    private int studentId;
    private int studentAge;
    private double finalGrade;
    private char letterGrade;
    

 // Constructors
    public Students() {
    	firstName = "";
    	lastName = "";
    	middleInitial = ' ';
    	studentId = 0;
    	studentAge = 0;
    	finalGrade = 0;
    	letterGrade = ' ';
    	
    }
    
    public Students(String first, String last, char initial, int id, int age, double grade, char letterGrade) {
    	firstName = first;
    	lastName = last;
    	middleInitial = initial;
    	studentId = id;
    	studentAge = age;
    	finalGrade = grade;
    	this.letterGrade = letterGrade;
    	
    }

    //accessor methods
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public char getMiddleInitial() {
        return middleInitial; //Need your implementation"
    }

    public int getStudentId() {
        return studentId; //Need your implementation"
    }

    public int getStudentAge() {
        return studentAge;//Need your implementation"
    }

    public double getFinalGrade() {
        return finalGrade;//Need your implementation"
    }

    public char getLetterGrade() {
        return letterGrade;//Need your implementation"
    }
    
    //mutator methods
    public void setFirstName(String first) {
    	firstName = first;
    }
    
    public void setLastName(String last) {
    	lastName = last;
    }
    
    public void setMiddleInitial(char midInit) {
    	middleInitial = midInit;
    }
    
    public void setStudentId(int id) {
    	studentId = id;
    }
    
    public void setStudentAge(int age) {
    	studentAge = age;
    }
    
    public void setFinalGrade(double grade) {
    	finalGrade = grade;
    }

    public void setLetterGrade(char letterGrade) {
    	this.letterGrade = letterGrade;
    }
    
    //set user's information from keyboard methods
    public void setKeyboardFirst(ReadUserInfo readInfo) {
    	firstName = readInfo.readFirstName();
    	
    }
    
    public void setKeyboardMiddleInitial(ReadUserInfo readInfo) {
    	middleInitial = readInfo.readMiddleInitial();
    	
    }
    
    public void setKeyboardLast(ReadUserInfo readInfo) {
    	lastName = readInfo.readLastName();
    	
    }
    
    public String toString() {
        return "Student [" + "First Name: " + firstName 
        		+ ", Last Name: " + lastName  
        		+ ", Middle Initial: " + middleInitial  
        		+ ", Student ID: " + studentId 
        		+ ", Age: " + studentAge 
        		+ ", Final Grade: " + finalGrade 
        		+ ", Letter Grade: " + letterGrade+"]";
    }
    
    /*
     * This method getArrayInfo() is for instructor use only. DO NOT make any modifications.
     */
    public String[] getArrayInfo() {
        String[] studentInfo = new String[7];
        studentInfo[0] = firstName;
        studentInfo[1] = lastName;
        studentInfo[2] = Character.toString(middleInitial);
        studentInfo[3] = Integer.toString(studentId);
        studentInfo[4] = Integer.toString(studentAge);
        studentInfo[5] = Double.toString(finalGrade);
        studentInfo[6] = Character.toString(letterGrade);
        
    	return studentInfo;
    }
    
}
