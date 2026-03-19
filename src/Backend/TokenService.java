package Backend;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class TokenService {

    private Queue<Token> queue = new LinkedList<>();
    private int counter = 1;

    private TokenDAO dao = new TokenDAO();

    // Generate Token
    public void generateToken() {
    	Token token = new Token(0, "Waiting", 0);

        int id = dao.insertToken(token);

        token.setTokenId(id);

        queue.add(token);
        System.out.println("=================================");
        System.out.println("     TOKEN GENERATED SUCCESS");
        System.out.println("=================================");
        System.out.println("Token ID : " + id);
        System.out.println("Status   : Waiting");
        System.out.println("=================================");
    }

    // Call Next Token
    public void callNextToken() {
        if (queue.isEmpty()) {
            System.out.println("No tokens in queue");
            return;
        }

        Token token = queue.poll();

        token.setCounterNumber(counter);
        counter = (counter == 1) ? 2 : 1;
        dao.updateTokenStatus(token.getTokenId(), "Serving", token.getCounterNumber());

        System.out.println("\n=================================");
        System.out.println("       NOW SERVING TOKEN");
        System.out.println("=================================");
        System.out.println("Token ID : " + token.getTokenId());
        System.out.println("Counter  : " + token.getCounterNumber());
        System.out.println("Status   : Serving");
        System.out.println("=================================");
    }

    // Cancel Token (Iterator used)
    public void cancelToken(int tokenId) {
        Iterator<Token> it = queue.iterator();
        boolean found = false;

        while (it.hasNext()) {
            Token t = it.next();

            if (t.getTokenId() == tokenId) {
                it.remove();
                dao.updateTokenStatus(tokenId, "Cancelled", tokenId);
                System.out.println("Token Cancelled: " + tokenId);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Token not found");
        }
    }

    // Show Queue
    public void showQueue() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
 
        System.out.println("\n------ WAITING QUEUE ------");
        for (Token t : queue) {
            System.out.println("Token ID: " + t.getTokenId() + " | Status: " + t.getStatus());
        }
        System.out.println("---------------------------");
    }

    // Waiting Time
    public void estimateTimeForToken(int tokenId) {
    	if (queue.isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        int position = 1;
        boolean found = false;

        for (Token t : queue) {
            if (t.getTokenId() == tokenId) {
                int time = (position - 1) * 2;

                System.out.println("\n=================================");
                System.out.println("   	TOKEN WAITING DETAILS");
                System.out.println("=================================");
                System.out.println("Token ID : " + tokenId);
                System.out.println("Position : " + position);
                System.out.println("Estimated Time : " + time + " minutes");
                System.out.println("=================================");

                found = true;
                break;
            }
            position++;
        }

        if (!found) {
            System.out.println(" Token not found in queue");
        }
    }

    // View History
    public void getAllTokens() {
        dao.getAllTokens();
    }
}