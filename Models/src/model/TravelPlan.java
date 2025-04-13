package model;

import java.sql.Timestamp;

public class TravelPlan{
    private int travelPlanID;
    private int groupID;
    private int ownerID;
    private String planTitle;
    private String planDescription;
    private Timestamp dateCreated;
    private boolean finalizedStatus;

    public TravelPlan(int groupID, int ownerID, String planTitle, String planDescription) {
        this.groupID = groupID;
        this.ownerID = ownerID;
        this.planTitle = planTitle;
        this.planDescription = planDescription;
        this.finalizedStatus = false;
    }
    public int getTravelPlanID() {
        return travelPlanID;
    }

    public void setTravelPlanID(int travelPlanID) {
        this.travelPlanID = travelPlanID;
    }

    public int getGroupID() {
        return groupID;
    }

    public void setGroupID(int groupID) {
        this.groupID = groupID;
    }

    public int getOwnerID() {
        return ownerID;
    }

    public void setOwnerID(int ownerID) {
        this.ownerID = ownerID;
    }

    public String getPlanTitle() {
        return planTitle;
    }

    public void setPlanTitle(String planTitle) {
        this.planTitle = planTitle;
    }

    public String getPlanDescription() {
        return planDescription;
    }

    public void setPlanDescription(String planDescription) {
        this.planDescription = planDescription;
    }

    public Timestamp getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Timestamp dateCreated) {
        this.dateCreated = dateCreated;
    }

    public boolean isFinalizedStatus() {
        return finalizedStatus;
    }

    public void setFinalizedStatus(boolean finalizedStatus) {
        this.finalizedStatus = finalizedStatus;
    }
    @Override
    public String toString() {
        return "model.TravelPlan{" +
                "travelPlanID=" + travelPlanID +
                ", groupID=" + groupID +
                ", ownerID=" + ownerID +
                ", planTitle='" + planTitle + '\'' +
                ", planDescription='" + planDescription + '\'' +
                ", dateCreated=" + dateCreated +
                ", finalizedStatus=" + finalizedStatus +
                '}';
    }
}