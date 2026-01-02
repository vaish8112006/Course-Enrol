package CourseEnrollment;

public class OnlineCourse extends Course implements  OnlineCourseInterface{

    public OnlineCourse(int courseId,int fee,StudentInterface student){
        this.setCourseId(courseId);
        this.setFee(fee);
        this.setStudent(student);
    }
public  OnlineCourse(){

}

}
