public class User {
    protected String id;
    protected String name;
    protected String email;

    public User(String id,String name,String email){
        this.id = id;
        this.name = name;
        this.email = email;
    }
    public String getName(){ return name; }
    public String getId(){ return id; }
}
