import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DecentralizedGamePrototypeIntegrator {
    private Map<String, GameNode> gameNodes;
    private Map<String, GameSession> gameSessions;

    public DecentralizedGamePrototypeIntegrator() {
        gameNodes = new HashMap<>();
        gameSessions = new HashMap<>();
    }

    // Node Management
    public void addGameNode(String nodeId, String nodeName) {
        gameNodes.put(nodeId, new GameNode(nodeId, nodeName));
    }

    public void removeGameNode(String nodeId) {
        gameNodes.remove(nodeId);
    }

    // Session Management
    public void createGameSession(String sessionId, String nodeName) {
        GameNode node = gameNodes.get(nodeName);
        if (node != null) {
            GameSession session = new GameSession(sessionId, node);
            gameSessions.put(sessionId, session);
        }
    }

    public void joinGameSession(String sessionId, String playerId) {
        GameSession session = gameSessions.get(sessionId);
        if (session != null) {
            session.addPlayer(playerId);
        }
    }

    public void leaveGameSession(String sessionId, String playerId) {
        GameSession session = gameSessions.get(sessionId);
        if (session != null) {
            session.removePlayer(playerId);
        }
    }

    // Game Logic
    public void updateGameSession(String sessionId, String playerId, String action) {
        GameSession session = gameSessions.get(sessionId);
        if (session != null) {
            session.updateGameLogic(playerId, action);
        }
    }

    // Utility
    public List<String> getGameNodes() {
        return new ArrayList<>(gameNodes.keySet());
    }

    public List<String> getGameSessions() {
        return new ArrayList<>(gameSessions.keySet());
    }

    // Inner Classes
    private class GameNode {
        private String nodeId;
        private String nodeName;

        public GameNode(String nodeId, String nodeName) {
            this.nodeId = nodeId;
            this.nodeName = nodeName;
        }
    }

    private class GameSession {
        private String sessionId;
        private GameNode node;
        private List<String> players;

        public GameSession(String sessionId, GameNode node) {
            this.sessionId = sessionId;
            this.node = node;
            players = new ArrayList<>();
        }

        public void addPlayer(String playerId) {
            players.add(playerId);
        }

        public void removePlayer(String playerId) {
            players.remove(playerId);
        }

        public void updateGameLogic(String playerId, String action) {
            // TO DO: implement game logic here
        }
    }
}