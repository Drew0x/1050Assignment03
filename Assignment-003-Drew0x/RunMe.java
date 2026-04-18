
public class RunMe {

	public static void main(String[] args) {
		int score = 0; // Initialize score

        // Test the default constructor
        try {
        	System.out.println("TEST: default constructor:");
        	Students aStudent = new Students();
        	String[] studentInfo = aStudent.getArrayInfo();
        	
        	if (studentInfo[0].equals("") && studentInfo[1].equals("") && studentInfo[2].charAt(0) == ' ' 
        			&& Integer.parseInt(studentInfo[3]) == 0 && Integer.parseInt(studentInfo[4]) == 0 
        			&& Double.parseDouble(studentInfo[5]) == 0 && studentInfo[6].charAt(0) == ' ')
            {
        		System.out.println("Default constructor successfully initialized attributes to default values, earning 15 points");
            	score += 5; 
            } 
            else {
                System.out.println("ERROR in default constructor initialization.");
            }
        	System.out.println("The total score you have earned: " + score);	
        
        } 
        catch (Exception e) {
            System.out.println("Exception during default constructor test: " + e.getMessage());
        }
        
        // Test the parameterized constructor
        try {
        	System.out.println("\nTEST: parameterized constructor:");
        	Students aStudent = new Students("Jane", "Smith", 'B', 67890, 22, 95.0, 'A');
        	String[] studentInfo = aStudent.getArrayInfo();
        	
        	if (studentInfo[0].equals("Jane") && studentInfo[1].equals("Smith") && studentInfo[2].charAt(0) == 'B' 
        			&& Integer.parseInt(studentInfo[3]) == 67890 && Integer.parseInt(studentInfo[4]) == 22 
        			&& Double.parseDouble(studentInfo[5]) == 95.0 && studentInfo[6].charAt(0) == 'A')
            {
        		System.out.println("Parameterized constructor successfully initialized attributes, earning 15 points");
            	score += 10; 
            } 
            else {
                System.out.println("ERROR in parameterized constructor initialization.");
            }
        	System.out.println("The total score you have earned: " + score);	
        
        } 
        catch (Exception e) {
            System.out.println("Exception during parameterized constructor test: " + e.getMessage());
        }

        
        
        // Test accessor methods
        try {
        	System.out.println("\nTEST: accessor methods");
        	Students aStudent = new Students("Taylor", "Swift", 'J', 67890, 35, 95.0, 'A');
            
            System.out.println("\nTesting getFirstName()");
            if (aStudent.getFirstName().equals("Taylor")) {
            	System.out.println("getFirstName() successfully retrives firstName, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: getFirstName() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	

            System.out.println("\nTesting getLastName()");
            if (aStudent.getLastName().equals("Swift")) {
            	System.out.println("getLastName() successfully retrives lastName, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: getLastName() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	

            System.out.println("\nTesting getMiddleInitial()");
            if (aStudent.getMiddleInitial() == 'J') {
            	System.out.println("getMiddleInitial() successfully retrives middleInitial, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: getMiddleInitial() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	

            System.out.println("\nTesting getStudentId()");
            if (aStudent.getStudentId() == 67890) {
            	
            	System.out.println("getStudentId() successfully retrives studentId, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: getStudentId() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	

            System.out.println("\nTesting getStudentAge()");
            if (aStudent.getStudentAge() == 35) {
            	System.out.println("getStudentAge() successfully retrives studentAge, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: getStudentAge() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	

            System.out.println("\nTesting getFinalGrade()");
            if (aStudent.getFinalGrade() == 95.0) {
            	System.out.println("getFinalGrade() successfully retrives finalGrade, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: getFinalGrade() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	

            System.out.println("\nTesting getLetterGrade()");
            if (aStudent.getLetterGrade() == 'A') {
            	System.out.println("getLetterGrade() successfully retrives letterGrade, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: getLetterGrade() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	
            
        } catch (Exception e) {
            System.out.println("Exception during accessor tests: " + e.getMessage());
        }
        
        
     // Test mutator methods
        try {
        	System.out.println("\nTEST: mutator methods");
        	Students aStudent = new Students("Jane", "Smith", 'B', 99999, 22, 85.0, 'B');
            
            System.out.println("\nTesting setFirstName()");
            aStudent.setFirstName("Taylor");
            if (aStudent.getFirstName().equals("Taylor")) {
            	System.out.println("setFirstName() successfully updates firstName, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: setFirstName() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	

            System.out.println("\nTesting setLastName()");
            aStudent.setLastName("Swift");
            if (aStudent.getLastName().equals("Swift")) {
            	System.out.println("setLastName() successfully updates lastName, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: setLastName() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	

            System.out.println("\nTesting setMiddleInitial()");
            aStudent.setMiddleInitial('J');
            if (aStudent.getMiddleInitial() == 'J') {
            	
            	System.out.println("setMiddleInitial() successfully updates middleInitial, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: setMiddleInitial() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	

            System.out.println("\nTesting setStudentId()");
            aStudent.setStudentId(67890);
            if (aStudent.getStudentId() == 67890) {
            	System.out.println("setStudentId() successfully updates lstudentId, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: setStudentId() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	

            System.out.println("\nTesting setStudentAge()");
            aStudent.setStudentAge(35);
            if (aStudent.getStudentAge() == 35) {
            	System.out.println("setStudentAge() successfully update studentAge, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: setStudentAge() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	

            System.out.println("\nTesting setFinalGrade()");
            aStudent.setFinalGrade(95);
            if (aStudent.getFinalGrade() == 95.0) {
            	System.out.println("setFinalGrade() successfully updates finalGrade, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: setFinalGrade() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	

            System.out.println("\nTesting getLetterGrade()");
            aStudent.setLetterGrade('A');
            if (aStudent.getLetterGrade() == 'A') {
            	System.out.println("setLetterGrade() successfully updates letterGrade, earning 5 points");
            	score += 5;
            }
            else {
            	System.out.println("ERROR: setLetterGrade() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	
            
        } catch (Exception e) {
            System.out.println("Exception during accessor tests: " + e.getMessage());
        }
        
        try {
        	System.out.println("\nTEST: set user's information from keyboard methods");
        	Students aStudent = new Students();
        	ReadUserInfo readInfo = new ReadUserInfo();
        	
        	System.out.println("\nTesting setKeyboardFirst()");
        	aStudent.setKeyboardFirst(readInfo);
        	if (aStudent.getFirstName().equals(readInfo.getFirst())) {
        		System.out.println("setKeyboardFirst() successfully set firstName, earning 5 points");
            	score += 5;
        	}
        	else {
            	System.out.println("ERROR: setKeyboardFirst() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);
            
            System.out.println("\nTesting setKeyboardLast()");
            aStudent.setKeyboardLast(readInfo);
        	if (aStudent.getLastName().equals(readInfo.getLast())) {
        		System.out.println("setKeyboardLast() successfully set lastName, earning 5 points");
            	score += 5;
        	}
        	else {
            	System.out.println("ERROR: setKeyboardLast() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	
            
            System.out.println("\nTesting setKeyboardMiddleInitial()");
            aStudent.setKeyboardMiddleInitial(readInfo);
        	if (aStudent.getMiddleInitial()== readInfo.getMiddleInit()) {
        		System.out.println("setKeyboardMiddleInitial() successfully set middleInitial, earning 5 points");
            	score += 5;
        	}
        	else {
            	System.out.println("ERROR: setKeyboardMiddleInitial() is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	
        	
        }catch (Exception e){
        	System.out.println("Exception during set user's information from keyboard methods: " + e.getMessage());
        }

        
        // Print the final score
        System.out.println("\nFinal Score: " + score + " out of " + 100); // Total possible points
    }
}
