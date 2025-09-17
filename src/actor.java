import Exceptions.myExceptions;

public class actor {


    private int id;
    private String FirstName;
    private String email;
    private Regions actorRegion;

    public actor(int id, String FirstName, String email, Regions actorRegion) throws myExceptions {

        if(id<0.5) throw new IllegalArgumentException();
        if(!emailValidation.isValid(email)){
            throw new myExceptions("Email is not Valid " + email);
        }
        if(email.matches(".*\\d.*")){
            throw new myExceptions("Email contains invalid characters");
        }

        this.email = email;
        this.id = id;
        this.FirstName = FirstName;
        this.actorRegion = actorRegion;
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return FirstName;
    }

    public Regions getActorRegion() {
        return actorRegion;
    }

    public void setActorRegion(Regions actorRegion) {
        this.actorRegion = actorRegion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}