package main;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.nio.charset.StandardCharsets;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.sql.*;
import java.util.Map;

public class LogInHandler implements HttpHandler {

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            InputStream in = exchange.getRequestBody();
            String data = new String(in.readAllBytes());

            Map<String, String> params = ParseFromData.parseFormData(data);
            String email = params.get("email");
            String password = params.get("password");

            password = Encryption.encryption(password);
            boolean login = false;
            String firstName = "";
            String lastName = "";
            String sql = "SELECT first_name, last_name FROM user WHERE email = ? AND password = ?";

            try(Connection connection = JDCB.getConnection()){
               PreparedStatement ps = connection.prepareStatement(sql);
               ps.setString(1, email);
               ps.setString(2, password);
               ResultSet resultSet = ps.executeQuery();

                if(resultSet.next()){
                    login = true;
                    firstName = resultSet.getString("first_name");
                    lastName = resultSet.getString("last_name");
                }
            }catch (SQLException e) {
                e.printStackTrace();
                return;
            }

            if(login){
                String sessionId = SessionManager.createSession(email, firstName, lastName);
                exchange.getResponseHeaders().add("Set-Cookie", "SESSIONID=" + sessionId + "; HttpOnly; Path=/");
                exchange.getResponseHeaders().set("Location", "/home");
                exchange.sendResponseHeaders(302, -1); // redirect
            } else {
                String jsonResponse = "{\"success\":false,\"message\":\"Invalid email or password\"}";
                byte[] bytes = jsonResponse.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(400, bytes.length);

                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            }

        } else {
            File file = new File("webapp/login.html");
            byte[] bytes = Files.readAllBytes(file.toPath());

            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, bytes.length);

            OutputStream os = exchange.getResponseBody();
            os.write(bytes);
            os.close();
        }

    }
}
