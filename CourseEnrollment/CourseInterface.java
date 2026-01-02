package CourseEnrollment;

public interface CourseInterface {
    public int getCourseId();
    public void setCourseId(int courseId);
    public int getFee();
    public void setFee(int fee);
    public StudentInterface getStudent();
    public void setStudent(StudentInterface student);
    public void enroll();
}
