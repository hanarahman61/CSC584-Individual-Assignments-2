package profile.bean;

/**
 *
 * @author hana
 */
import java.io.Serializable;

public class ProfileBean implements Serializable {

    private String studentID;
    private String name;
    private String programme;
    private String email;
    private String hobbies;
    private String introduction;

    //normal constructor
    public ProfileBean() {
        this.studentID = "";
        this.name = "";
        this.programme = "";
        this.email = "";
        this.hobbies = "";
        this.introduction = "";
    }

    //setter
    public void setStudentID(String studentID) { 
        this.studentID = studentID; 
    }
    public void setName(String name) { 
        this.name = name; 
    }
    public void setProgramme(String programme) {
        this.programme = programme;
    }
    public void setEmail(String email) { 
        this.email = email; 
    }
    public void setHobbies(String hobbies) { 
        this.hobbies = hobbies;
    }
    public void setIntroduction(String introduction) {
        this.introduction = introduction; 
    }
    
    //getter
    public String getStudentID() {
        return studentID; 
    }
    public String getName() {
        return name; 
    }
    public String getProgramme() {
        return programme; 
    }
    public String getEmail() {
        return email; 
    }
    public String getHobbies() {
        return hobbies;
    }
    public String getIntroduction() { 
        return introduction; 
    }

}
