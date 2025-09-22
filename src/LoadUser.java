import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class LoadUser {

    public static void createUser(ArrayList<User> users, String userCsvFile) {

        FileReader reader = null;
        User aUser = null;

        try{
            reader = new FileReader(userCsvFile);
            BufferedReader bfrReader = new BufferedReader(reader);
            String line;
            int id = 1;
            while ((line = bfrReader.readLine()) != null) {
                String[] userInfo = line.split(",");
                String firstName = userInfo[0].trim();
                String lastName = userInfo[1].trim();
                String username = userInfo[2].trim();
                String email = userInfo[3].trim();
                aUser= new User(id,firstName, lastName, username, email);
                users.add(aUser);
                id = id+1;
            }



        }catch(Exception e){
            e.printStackTrace();
        }


    }




}
