import java.util.*;  
import java.util.stream.Collectors;  

public class Divivsibleby5 {
    public static void main(String[] args) {
        
        List<Integer> numbers = Arrays.asList(1, 4, 5, 20, 30, 6);

        List<Integer> divisibleBy5 = numbers.stream()
                                            .filter(n -> n % 5 == 0)
                                            .collect(Collectors.toList());

        System.out.println("Numbers which are divisible by 5 are: " + divisibleBy5);

        
        divisibleBy5.forEach(System.out::println);
    }
}
