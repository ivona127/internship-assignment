package main;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;

public class RegistrationHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {

        if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            InputStream in = exchange.getRequestBody();
            String data = new String(in.readAllBytes());

            Map<String, String> params = ParseFromData.parseFormData(data);
            String firstName = params.get("firstname");
            String lastName = params.get("lastname");
            String email = params.get("email");
            String password = params.get("password");
            password = Encryption.encryption(password);

            try(Connection connection = JDCB.getConnection()) {
                String checkSql = "SELECT COUNT(*) FROM user WHERE email = ?";
                PreparedStatement checkStmt = connection.prepareStatement(checkSql);
                checkStmt.setString(1, email);
                ResultSet rs = checkStmt.executeQuery();
                rs.next();
                if (rs.getInt(1) > 0) {
                    File file = new File("webapp/registration-unsuccess.html");
                    byte[] bytes = Files.readAllBytes(file.toPath());

                    exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
                    exchange.sendResponseHeaders(200, bytes.length);

                    OutputStream os = exchange.getResponseBody();
                    os.write(bytes);
                    os.close();
                }

                String sql = "INSERT into user(first_name, last_name, email, password, role) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement ps = connection.prepareStatement(sql);
                ps.setString(1, firstName);
                ps.setString(2, lastName);
                ps.setString(3, email);
                ps.setString(4, password);
                ps.setString(5, "user");
                ps.executeUpdate();

                File file = new File("webapp/registration-success.html");
                byte[] bytes = Files.readAllBytes(file.toPath());

                exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
                exchange.sendResponseHeaders(200, bytes.length);

                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            } catch (SQLException e) {
            }
        } else {
            File file = new File("webapp/registration.html");
            byte[] bytes = Files.readAllBytes(file.toPath());

            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, bytes.length);

            OutputStream os = exchange.getResponseBody();
            os.write(bytes);
            os.close();
        }
    }
}
