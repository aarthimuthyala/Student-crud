public class Student {
    private int sid;
    private String sname;
    private double marks;
    private String course;

    public Student() {
        super();
    }

    public Student(int sid, String sname, double marks, String course) {
        super();
        this.sid = sid;
        this.sname = sname;
        this.marks = marks;
        this.course = course;
    }

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((course == null) ? 0 : course.hashCode());
        result = prime * result + sid;
        result = prime * result + ((sname == null) ? 0 : sname.hashCode());
        long temp;
        temp = Double.doubleToLongBits(marks);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Student other = (Student) obj;
        if (course == null) {
            if (other.course != null)
                return false;
        } else if (!course.equals(other.course))
            return false;
        if (sid != other.sid)
            return false;
        if (sname == null) {
            if (other.sname != null)
                return false;
        } else if (!sname.equals(other.sname))
            return false;
        if (Double.doubleToLongBits(marks) != Double.doubleToLongBits(other.marks))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Student [sid=" + sid + ", sname=" + sname + ", marks=" + marks + ", course=" + course + "]";
    }
}