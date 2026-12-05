import org.springframework.web.bind.annotation.*;

@RestController
public class VulnerableController {

    // 1: SQL Injection



    @GetMapping("/user")
    public String getUser(@RequestParam String id) {
        String sql = "SELECT * FROM users WHERE id = " + id;
        return sql;
    }



    //  2: hardcoded secret
    private static final String API_KEY = "sk-1234567890abcdef";

    //  3: lack of authorization
    @DeleteMapping("/admin/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        // Brak @PreAuthorize!
    }
}
