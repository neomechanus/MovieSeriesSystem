package Actor;

import EnumsPackage.Regions;
import Exceptions.myExceptions;

import java.time.LocalDate;

public class actor {


    private int id;
    private String firstName;
    private String lastName;
    private LocalDate birthday;
    private String gender;
    private Regions actorRegion;

    public actor(int id, String firstName,String lastName ,LocalDate birthday,String gender ,Regions actorRegion) throws myExceptions {

        /*
        if(id<0.5) throw new IllegalArgumentException();
        if(!emailValidation.isValid(email)){
            throw new myExceptions("Email is not Valid " + email);
        }
        if(email.matches(".*\\d.*")){
            throw new myExceptions("Email contains invalid characters");
        }
        */

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthday = birthday;
        this.gender = gender;
        this.actorRegion = actorRegion;

    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public Regions getActorRegion() {
        return actorRegion;
    }

    public void setActorRegion(Regions actorRegion) {
        this.actorRegion = actorRegion;
    }


    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}