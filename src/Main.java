import java.util.HashMap;
import java.util.Map;

public class Main {
    public static <T> Map<T, Integer>  countElements(T[] array) {
        Map<T, Integer> map = new HashMap<>();
        for (T element : array) {
            map.put(element, map.getOrDefault(element, 0) + 1);
        }
        return map;
    }

    public static void main(String[] args) {
        String[] literals = new String[] {"Java", "JavaScript", "Java", "HTML", "CSS", "Java", "C#"};
        Map<String, Integer> map = countElements(literals);
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}