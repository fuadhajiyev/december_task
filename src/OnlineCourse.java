public class OnlineCourse extends Course{

    String platform;
    int duration; // zamani




    public OnlineCourse(String courseName, String instructor, int credits, String platform, int duration) {
        super(courseName, instructor, credits);
        this.platform = platform;
        this.duration = duration;
    }

    boolean isCertificateEligible(){
        return duration < 15;
    }



}
