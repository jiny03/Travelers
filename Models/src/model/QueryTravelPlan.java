package model;
import java.sql.*;

public class QueryTravelPlan {
    private static final String sqlUsername = "root";
    private static final String sqlPassword = "root";
    private static final String URL = String.format("jdbc:mysql://localhost:3306/csci201_final?user=%s&password=%s", sqlUsername, sqlPassword);
    Connection conn = null;
    PreparedStatement ps = null;

    public boolean createTravelPlan(int groupID, int ownerID, String planTitle, String planDescription) {
        synchronized(QueryTravelPlan.class) {
            try {
                conn = DriverManager.getConnection(URL);
                ps = conn.prepareStatement("INSERT INTO TravelPlan (groupID, ownerID, planTitle, planDescription, finalizedStatus) "
                        + "VALUES (?, ?, ?, ?, ?)");
                ps.setInt(1, groupID);
                ps.setInt(2, ownerID);
                ps.setString(3, planTitle);
                ps.setString(4, planDescription);
                ps.setBoolean(5, false);

                int affectedRows =  ps.executeUpdate();
                return affectedRows > 0;
            }
            catch (SQLException sqle) {
                System.out.println("Error in QueryTravelPlan.createTravelPlan() " + sqle.getMessage());
                return false;
            }
            finally {
                try {
                    if (ps != null) {
                        ps.close();
                    }
                    if (conn != null) {
                        conn.close();
                    }
                }
                catch (SQLException sqle) {
                    System.out.println("Error in QueryTravelPlan.createTravelPlan() finally block" + sqle.getMessage());
                }
            }
        }

    }

    public boolean deleteTravelPlan(int travelPlanId) {
        synchronized(QueryTravelPlan.class) {
            try {
                conn = DriverManager.getConnection(URL);
                ps = conn.prepareStatement("DELETE FROM TravelPlan WHERE travelPlanID = ?");
                ps.setInt(1, travelPlanId);

                int affectedRows = ps.executeUpdate();
                return affectedRows > 0;
            }
            catch (SQLException sqle) {
                System.out.println("Error in QueryTravelPlan.deleteTravelPlan() " + sqle.getMessage());
                return false;
            }
            finally {
                try {
                    if (ps != null) {
                        ps.close();
                    }
                    if (conn != null) {
                        conn.close();
                    }
                } catch (SQLException sqle) {
                    System.out.println("Error in QueryTravelPlan.deleteTravelPlan() finally block" + sqle.getMessage());
                }
            }
        }
    }

    public boolean updateTravelPlan(int travelPlanId, String planTitle, String planDescription, boolean finalizedStatus) {
        synchronized(QueryTravelPlan.class) {
            try {
                conn = DriverManager.getConnection(URL);
                ps = conn.prepareStatement("UPDATE TravelPlan SET planTitle = ?, planDescription = ?, finalizedStatus = ? WHERE travelPlanID = ?");
                ps.setString(1, planTitle);
                ps.setString(2, planDescription);
                ps.setBoolean(3, finalizedStatus);
                ps.setInt(4, travelPlanId);

                int affectedRows = ps.executeUpdate();
                return affectedRows > 0;
            }
            catch (SQLException sqle) {
                System.out.println("Error in QueryTravelPlan.updateTravelPlan() " + sqle.getMessage());
                return false;
            }
            finally {
                try {
                    if (ps != null) {
                        ps.close();
                    }
                    if (conn != null) {
                        conn.close();
                    }
                } catch (SQLException sqle) {
                    System.out.println("Error in QueryTravelPlan.updateTravelPlan() finally block" + sqle.getMessage());
                }
            }
        }
    }
}
