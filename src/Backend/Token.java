package Backend;

public class Token {
    private int tokenId;
    private String status;
    private int counterNumber;

    public Token(int tokenId, String status, int counterNumber) {
        this.tokenId = tokenId;
        this.status = status;
        this.counterNumber = counterNumber;
    }

    public int getTokenId() {
        return tokenId;
    }
    public void setTokenId(int tokenId) {
        this.tokenId = tokenId;
    }
    public String getStatus() {
        return status;
    }

    public int getCounterNumber() {
        return counterNumber;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCounterNumber(int counterNumber) {
        this.counterNumber = counterNumber;
    }
}