package main;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;

public class LogOutHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String sessionId = null;
        String cookieHeader = exchange.getRequestHeaders().getFirst("Cookie");

        if (cookieHeader != null) {
            String[] cookies = cookieHeader.split(";");
            for (String cookie : cookies) {
                cookie = cookie.trim();
                if (cookie.startsWith("SESSIONID=")) {
                    sessionId = cookie.substring("SESSIONID=".length());
                    break;
                }
            }
        }

        SessionManager.removeSession(sessionId);
        exchange.getResponseHeaders().add("Set-Cookie", "SESSIONID=; Max-Age=0; Path=/; HttpOnly");
        exchange.getResponseHeaders().set("Location", "/login.html");
        exchange.sendResponseHeaders(302, -1);
    }
}
