package university;
import java.util.logging.Logger;

/**
 * This class represents a university education system.
 * 
 * It manages students and courses.
 *
 */
public class University {

// R1
	/**
	 * Constructor
	 * @param name name of the university
	 */
	private String name;
	private String RectorFirst;
	private String RectorLast;

	public University(String name){
		// Example of logging
		// logger.info("Creating extended university object");
		this.name = name;

	}
	
	/**
	 * Getter for the name of the university
	 * 
	 * @return name of university
	 */
	public String getName(){
		return name;
	}
	
	/**
	 * Defines the rector for the university
	 * 
	 * @param first first name of the rector
	 * @param last	last name of the rector
	 */
	public void setRector(String first, String last){
		RectorFirst = first;
		RectorLast = last;
	}
	
	/**
	 * Retrieves the rector of the university with the format "First Last"
	 * 
	 * @return name of the rector
	 */
	public String getRector(){
		return RectorFirst + " " + RectorLast;
	}
	
// R2
	/**
	 * Enrol a student in the university
	 * The university assigns ID numbers 
	 * progressively from number 10000.
	 * 
	 * @param first first name of the student
	 * @param last last name of the student
	 * 
	 * @return unique ID of the newly enrolled student
	 */
	private int IdStudent = 10000;
	private String first;
	private String last;
	private String[] students = new String[1000];
	public int enroll(String first, String last){
		this.first = first;
		this.last = last;
		int id = IdStudent++;
		students[id-10000] = id + " " + first + " " + last;

		logger.info("New student enrolled: " + id + " " + first + " " + last);

		return id;
	}
	
	/**
	 * Retrieves the information for a given student.
	 * The university assigns IDs progressively starting from 10000
	 * 
	 * @param id the ID of the student
	 * 
	 * @return information about the student
	 */
	public String student(int id){
		return students[id-10000];
	}
	
// R3
	/**
	 * Activates a new course with the given teacher
	 * Course codes are assigned progressively starting from 10.
	 * 
	 * @param title title of the course
	 * @param teacher name of the teacher
	 * 
	 * @return the unique code assigned to the course
	 */
	private int CourseCode = 10;
	private String title;
	private String teacher;
	private String[] courses = new String[50];
	public int activate(String title, String teacher){
		this.title = title;
		this.teacher = teacher;
		int code = CourseCode++;
		courses[code-10] = code + "," + title + "," + teacher;

		logger.info("New course activated: " + code + "," + title + "," + teacher);

		return code;
	}
	
	/**
	 * Retrieve the information for a given course.
	 * 
	 * The course information is formatted as a string containing 
	 * code, title, and teacher separated by commas, 
	 * e.g., {@code "10,Object Oriented Programming,James Gosling"}.
	 * 
	 * @param code unique code of the course
	 * 
	 * @return information about the course
	 */
	public String course(int code){
		return courses[code-10];
	}
	
// R4
	/**
	 * Register a student to attend a course
	 * @param studentID id of the student
	 * @param courseCode id of the course
	 */
	private boolean[][] attendance = new boolean[1000][50];
	public void register(int studentID, int courseCode){
		attendance[studentID-10000][courseCode-10] = true;
		logger.info("Student " + studentID + " signed up for course " + courseCode);
	}
	
	/**
	 * Retrieve a list of attendees.
	 * 
	 * The students appear one per row (rows end with {@code'\n'}) 
	 * and each row is formatted as described in method {@link #student}
	 * 
	 * @param courseCode unique id of the course
	 * @return list of attendees separated by "\n"
	 */
	public String listAttendees(int courseCode){
		String result = "";
		for (int i = 0; i < 1000; i++) {
			if (attendance[i][courseCode-10]) {
				result += student(i+10000) + '\n';
			}
		}
		return result;
	}

	/**
	 * Retrieves the study plan for a student.
	 * 
	 * The study plan is reported as a string having
	 * one course per line (i.e. separated by '\n').
	 * The courses are formatted as describe in method {@link #course}
	 * 
	 * @param studentID id of the student
	 * 
	 * @return the list of courses the student is registered for
	 */
	public String studyPlan(int studentID){
		String AttendedCourses = "";
		for (int i = 0; i < 50; i++){
			if (attendance[studentID-10000][i]){
				AttendedCourses += course(i+10) + '\n';
			}
		}
		return AttendedCourses;
	}

// R5
	/**
	 * records the grade (integer 0-30) for an exam can 
	 * 
	 * @param studentId the ID of the student
	 * @param courseID	course code 
	 * @param grade		grade ( 0-30)
	 */
	private int[][] GradesAttendance = new int[1000][50];
	{
		for (int i = 0; i < 1000; i++) {
        	for (int j = 0; j < 50; j++) {
            	GradesAttendance[i][j] = -1;
			}
        }
    }
	public void exam(int studentId, int courseID, int grade) {
		GradesAttendance[studentId-10000][courseID-10] = grade;

		logger.info("Student " + studentId + " took an exam in course " + courseID + " with grade " + grade);
	}

	/**
	 * Computes the average grade for a student and formats it as a string
	 * using the following format 
	 * 
	 * {@code "Student STUDENT_ID : AVG_GRADE"}. 
	 * 
	 * If the student has no exam recorded the method
	 * returns {@code "Student STUDENT_ID hasn't taken any exams"}.
	 * 
	 * @param studentId the ID of the student
	 * @return the average grade formatted as a string.
	 */
	public String studentAvg(int studentId) {
		int SumGrades = 0;
		int ExamCount = 0;
		for (int i = 0; i < 50; i++){
			if (GradesAttendance[studentId-10000][i] != -1) {
				SumGrades += GradesAttendance[studentId-10000][i];
				ExamCount++;
			}
		}
		
		if (ExamCount >= 1){
			double avg = (double) SumGrades/ExamCount;
			return "Student " + studentId + " : " + String.format("%.1f", avg);
		}
		else {
			return "Student " + studentId + "hasn't taken any exams";
		}
	}
	
	/**
	 * Computes the average grades of all students that took the exam for a given course.
	 * 
	 * The format is the following: 
	 * {@code "The average for the course COURSE_TITLE is: COURSE_AVG"}.
	 * 
	 * If no student took the exam for that course it returns {@code "No student has taken the exam in COURSE_TITLE"}.
	 * 
	 * @param courseId	course code 
	 * @return the course average formatted as a string
	 */
	public String courseAvg(int courseId) {
		int SumStudentGrades = 0;
		int NumStudents = 0;
		for (int i = 0; i < 1000; i++) {
			if (GradesAttendance[i][courseId-10] != -1) {
				SumStudentGrades += GradesAttendance[i][courseId-10];
				NumStudents++;
			}
		}

		String title = courses[courseId - 10].split(",")[1];

		if (NumStudents >= 1) {
			double avg = (double) SumStudentGrades/NumStudents;
			return "The average for the course " + title + " is: " + String.format("%.1f", avg);
		}
		else {
			return  "No student has taken the exam in " + title;
		}
	}
	

// R6
	/**
	 * Retrieve information for the best students to award a prize.
	 * 
	 * The students' score is evaluated as the average grade of the exams they've taken. 
	 * To take into account the number of exams taken and not only the grades, 
	 * a special bonus is assigned on top of the average grade: 
	 * the number of taken exams divided by the number of courses the student is enrolled to, multiplied by 10.
	 * The bonus is added to the exam average to compute the student score.
	 * 
	 * The method returns a string with the information about the three students with the highest score. 
	 * The students appear one per row (rows are terminated by a new-line character {@code '\n'}) 
	 * and each one of them is formatted as: {@code "STUDENT_FIRSTNAME STUDENT_LASTNAME : SCORE"}.
	 * 
	 * @return info on the best three students.
	 */
	private double[] studentScores = new double[1000];

	public String topThreeStudents() {
		for (int i = 0; i < 1000; i++) {
			int enrolledCourses = 0;
			double sumGrades = 0;
			double takenExams = 0;
			for (int j = 0; j < 50; j++) {
				if (attendance[i][j]) {
					enrolledCourses++;
				}
				if (GradesAttendance[i][j] > 0) {
					sumGrades += GradesAttendance[i][j];
					takenExams++;
				}
				if (enrolledCourses > 0 && takenExams > 0) {
					double average = (double) sumGrades / takenExams;
					double bonus = 10.0 * takenExams / enrolledCourses;
					studentScores[i] = average + bonus;
				}
			}
		}

		double first = -1;
		double second = -1;
		double third = -1;
		int firstIndex = -1;
		int secondIndex = -1;
		int thirdIndex = -1;
		for (int i = 0; i < 1000; i++) {
			
			if (students[i] == null || studentScores[i] <= 0) {
				continue;
			}

			if (studentScores[i] > first) {
				third = second;
				thirdIndex = secondIndex;
		
				second = first;
				secondIndex = firstIndex;
		
				first = studentScores[i];
				firstIndex = i;
			}
			else if (studentScores[i] > second) {
				third = second;
				thirdIndex = secondIndex;
		
				second = studentScores[i];
				secondIndex = i;
			}
			else if (studentScores[i] > third) {
				third = studentScores[i];
				thirdIndex = i;
			}
		}

		String result = "";

		if (firstIndex != -1) {
    		result += students[firstIndex].substring(6) + " : " + String.format("%.1f", first) + "\n";
		}

		if (secondIndex != -1) {
    		result += students[secondIndex].substring(6) + " : " + String.format("%.1f", second) + "\n";
		}

		if (thirdIndex != -1) {
    		result += students[thirdIndex].substring(6) + " : " + String.format("%.1f", third) + "\n";
		}

		return result;

	}

// R7
    /**
     * This field points to the logger for the class that can be used
     * throughout the methods to log the activities.
     */
    public static final Logger logger = Logger.getLogger("University");

}
