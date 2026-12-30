import java.util.*;

public class hashing{
    public static void main (String[]args ){

        //country and population 

        HashMap<String,Integer> mapp=new HashMap<>();

        mapp.put("India",234);
        mapp.put("US",34);
        mapp.put("China",345);

        System.out.println(mapp);

        if(mapp.containsKey("pakistan")){
            System.out.println("Key is present ");
        }
        else{
            System.out.println("key is not present ");
        }

        System.out.println(mapp.get("China"));
        System.out.println(mapp.get("pakistan"));

        for(Map.Entry <String, Integer> e:mapp.entrySet()){

        System.out.println(e.getKey());
        System.out.println(e.getValue());

        for(Map.Entry<String,Integer>ee:mapp.entrySet(){
            

        }
        }
       
          

        }


    }
