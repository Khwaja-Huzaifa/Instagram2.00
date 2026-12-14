import java.io.*;
import java.util.*;

public class userFilehandler {
    public void saveUser(user user)throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("users.txt", true));) {

            writer.write(user.getName() + "," + user.getUsername() + "," + user.getPassword());
            writer.newLine();
        }
    }
    public  ArrayList<user> loadusers()throws IOException{
        ArrayList<user> users = new ArrayList<>();
        File file = new File("users.txt");
        if (!file.exists()){
            return users;
        }
      try(  BufferedReader reader = new BufferedReader(new FileReader("Users.txt"))) {
          String line;
          while ((line=reader.readLine())!=null){
            String []data = line.split(",",-1);
            if (data.length==3){
                users.add(new user(data[0],data[1],data[2]));
            }
          }
      }
      return users;

    }
}

