package Actor;
import EnumsPackage.Regions;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;
import java.util.ArrayList;

public class LoadActor {


    public static void addActor(ArrayList<actor> actors, String actorCsvFile){

        int id =1;
        FileReader reader = null;
        actor aActor;

        try{
            reader = new FileReader(actorCsvFile);
            BufferedReader bfrReader = new BufferedReader(reader);
            String basicLine;
            while((basicLine = bfrReader.readLine()) != null){
                String[] actorInfo = basicLine.split(",");
                int actorId = id;
                String actorFirstName = actorInfo[0].trim();
                String actorLastName = actorInfo[1].trim();
                LocalDate actorBirthDate = LocalDate.parse(actorInfo[2].trim());
                String gender = actorInfo[3].trim();
                Regions actorRegion = Regions.valueOf(actorInfo[4].trim()); //solve the problem

                aActor = new actor(actorId,actorFirstName,actorLastName,actorBirthDate,gender,actorRegion);
                actors.add(aActor);
                id++;
            }

        }catch(Exception e){

        }


    }



}
