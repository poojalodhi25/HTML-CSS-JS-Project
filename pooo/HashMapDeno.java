import java.util.*;
public class HashMapDeno {
    public static void main(String []args){
        HashMap<String,Integer> map= new HashMap<>();
        //insertion
        map.put("pooja",102);
        map.put("Indonesia",105);
        map.put("japan",108);
        map.put("india",109);
        System.out.println(map);
        map.put("india", 107);
        System.out.println(map);
        //search
        if(map.containsKey("chaina")){
            System.out.println("paresent the value");


        }
        else{
            System.out.println("dosn't presentc");
        }
        System.out.println(map.get("chaina"));
        System.out.println(map.get("french"));
        for(Map.Entry<String , Integer> e: map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());
            Set<String> key= map.keySet();
            for (String keys : key) {
                System.out.println(key+" "+map.get(key));
                
            }
            map.remove("chaina");
            System.out.println(map);
        }
    }
    
}
