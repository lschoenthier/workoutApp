import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class HashDemo {
    public static void main(String[] args) {
        var encoder = new BCryptPasswordEncoder();
        String rawPassword = "secret";
        String hash = encoder.encode(rawPassword);
        System.out.println(hash);
    }
}
