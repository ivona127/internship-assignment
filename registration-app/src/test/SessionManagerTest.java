package test;

import main.Session;
import main.SessionManager;
import org.junit.Test;
import static org.junit.Assert.*;


public class SessionManagerTest {

    @Test
    public void testCreateAndGetSession() {
        String sessionId = SessionManager.createSession("ivan@gmail.com", "Ivan", "Petrov");
        assertNotNull(sessionId);

        Session session = SessionManager.getSession(sessionId);
        assertNotNull(session);
        assertEquals("Ivan", session.getFirstName());
        assertEquals("Petrov", session.getLastName());
        assertEquals("ivan@gmail.com", session.getEmail());
    }

    @Test
    public void testRemoveSession() {
        String sessionId = SessionManager.createSession("pesho@gmail.com", "Pesho", "Peshev");
        assertNotNull(SessionManager.getSession(sessionId));

        SessionManager.removeSession(sessionId);
        assertNull(SessionManager.getSession(sessionId));
    }
}
