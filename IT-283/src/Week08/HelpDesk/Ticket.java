package Week08.HelpDesk;

public abstract class Ticket implements Resolvable {

    //Encapsulation
    private String description;
    private boolean resolved;

    public Ticket (String description){
        setDescription(description);
        resolved = false;
    }


    //Getter
    public String getDescription() {
        return description;
    }

    //Setter
    public void setDescription(String description) {
        if (description == null || description.isBlank()){
            throw new IllegalArgumentException("Description cannot be empty");
        }
        this.description = description;
    }

    //Implement interface methods

    @Override
    public boolean resolve() {
        if (resolved){
            return false;
        }
        resolved = true;
        return true;
    }
    @Override
    public boolean isResolved(){
        return  resolved;
    }

    //Abstract method
    public abstract String getType();

    //Common method
    public String getDetails(){
        return getType() + " | " + description +
                " | " + (resolved ? "Resolved" : "Open");
    }

    @Override
    public String toString(){
        return getDetails();
    }
















}