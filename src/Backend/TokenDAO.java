package Backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TokenDAO {

    public int insertToken(Token token) {
    	int id = 0;

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO tokens(status, counter_number) VALUES (?, ?)";

            PreparedStatement ps = con.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);

            ps.setString(1, token.getStatus());
            ps.setInt(2, token.getCounterNumber());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                id = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return id;
    }

    public void updateTokenStatus(int tokenId, String status,int counterNumber) {
    	try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE tokens SET status=?, counter_number=? WHERE token_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, status);
            ps.setInt(2, counterNumber);
            ps.setInt(3, tokenId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getAllTokens() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM tokens";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Token History ---");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("token_id") + " | " +
                        rs.getString("status") + " | Counter: " +
                        rs.getInt("counter_number"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}