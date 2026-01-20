import java.util.HashMap;
import java.util.Map;

public class DuplicateElement {
            public static void main(String[] args) {
                int [] arr={1,1,2,3,1,4,3,5};
                int n=arr.length;
                Map<Integer,Integer> map=new HashMap<>();
                for(int num : arr){
                    map.put(num, map.getOrDefault(num, 0) + 1);
                }
                for(Map.Entry<Integer,Integer>dup: map.entrySet()){
                    if (dup.getValue()>1){
                        System.out.println(dup.getKey());
                    }
                }
                System.out.println(map);
    }
}
//In map we can make the Keys to null and values also store in it and only one null key is store