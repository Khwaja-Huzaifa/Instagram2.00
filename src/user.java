public class user {

    private String username;
    private String name;
    private String password;

    public user(String username, String name, String password)
    {
        this.username=username;
        this.name=name;
        this.password=password;

    }
    public String getUsername(){return username;}
    public String getName(){return name;}
    public String getPassword(){return password;}

    public void display(){
        System.out.println("Username: "+getUsername()+" \nName: "+getName());
    }

}
