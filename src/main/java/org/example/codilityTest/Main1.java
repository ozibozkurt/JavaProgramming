package org.example.codilityTest;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;

public class Main1 {
    public static void main(String[] args) {
        Map<String, UserStats> service1 = new HashMap<>();
        service1.put("123", new UserStats(10L));
        service1.put("456", new UserStats(5L));
        service1.put("abc", new UserStats(7L)); // Geçersiz key (String parse edilemez)

        Map<String, UserStats> service2 = new HashMap<>();
        service2.put("123", new UserStats(15L)); // aynı kullanıcı

        Map<String, UserStats>[] visits = new Map[]{ service1, service2 };

        FirstTask task = new FirstTask();
        Map<Long, Long> result = task.result(visits);

        System.out.println(result); // Çıktı: {123=25, 456=5}
    }
}
