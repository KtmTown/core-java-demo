package assignment;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args) {

        Map<String, String> countryCapitalMap = new HashMap<>();
        countryCapitalMap.put("Nepal","Kathmandu");
        countryCapitalMap.put("Japan","Tokyo");
        countryCapitalMap.put("India","New Delhi");

        Iterator itr = countryCapitalMap.entrySet().iterator();
        while(itr.hasNext()){
            Map.Entry entry = (Map.Entry)itr.next();
            System.out.println(entry.getKey()+" = "+entry.getValue());
            System.out.println("============================");
        }
    }


}
