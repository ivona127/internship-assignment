package main;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class Server {

        public void createServer(int port) throws IOException{
            HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
            server.createContext("/login", new LogInHandler());
            server.createContext("/registration", new RegistrationHandler());
            server.createContext("/registration-success", new HomeHandler());
            server.createContext("/registration-unsuccess", new HomeHandler());
            server.createContext("/home", new HomeHandler());
            server.createContext("/logout", new LogOutHandler());


            server.createContext("/update", new HomeHandler());

            server.setExecutor(null);
            server.start();
        }
}
