package main;

import java.util.HashMap;

public class SessionManager {
    public static HashMap<String, Session> sessions = new HashMap<>();

    public static String createSession(String email, String firstName, String lastName) {
        String sessionId = java.util.UUID.randomUUID().toString();
        sessions.put(sessionId, new Session(email, firstName, lastName));
        return sessionId;
    }

    public static Session getSession(String sessionId) {
        return sessions.get(sessionId);
    }

    public static void removeSession(String sessionId) {
        sessions.remove(sessionId);
    }

}
