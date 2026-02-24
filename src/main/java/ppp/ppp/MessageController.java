package ppp.ppp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;

@RestController
public class MessageController {

    @Value("${app.message}")
    private String message;

    private final DataSource dataSource;

    public MessageController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // Endpoint para devolver el mensaje
    @GetMapping("/q")
    public String getMessage() {
        return message;
    }

    @GetMapping("/db-check")
    public String checkDatabase() {
        try (Connection conn = dataSource.getConnection()) {
            if (conn.isValid(2)) { // timeout 2 segundos
                return "Database connection OK!";
            } else {
                return "Database connection FAILED!";
            }
        } catch (Exception e) {
            return "Database connection FAILED! Error: " + e.getMessage();
        }
    }
}