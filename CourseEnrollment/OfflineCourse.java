package CourseEnrollment;

public class OfflineCourse extends Course implements OfflineCourseInterface{


    public OfflineCourse(int courseId,int fee,StudentInterface student){
        this.setCourseId(courseId);
        this.setFee(fee);
        this.setStudent(student);
    }
    public OfflineCourse(){

    }


}
