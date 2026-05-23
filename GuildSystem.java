import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GuildSystem {
    public static void main(String[] args) {
        
        // 1. Implementasi Set (Pencegah KTP Dobel)
        Set<String> registeredID = new HashSet<>();
        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // Sengaja dibuat dobel, Set akan mengabaikan ini

        // 2. Implementasi List (History Log)
        List<String> loginHistory = new ArrayList<>();
        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // 3. Implementasi Map (Database Cepat)
        Map<String, String> memberJob = new HashMap<>();
        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        // --- Output ---
        System.out.println("=== Sistem Pendaftaran Mages ===");
        
        // Output Set Size
        System.out.println("Jumlah ID terdaftar (Unique): " + registeredID.size()); // Bukti size 2
        
        // Output Looping List
        System.out.println("\n--- Login History ---");
        for (String log : loginHistory) {
            System.out.println(log);
        }

        // Output Map Get
        System.out.println("\n--- Pencarian Job ---");
        // Mengambil data Job dari ID "A02" secara langsung (O(1)) menggunakan method .get()
        String jobA02 = memberJob.get("A02"); 
        System.out.println("Job dari ID A02: " + jobA02);
    }
}
