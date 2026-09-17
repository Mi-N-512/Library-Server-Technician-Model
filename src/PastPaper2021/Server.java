/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PastPaper2021;

/**
 *
 * @author Contributor
 */
public class Server {
    private String serverID;
     private String location;
      private String role;
       private String fault;
        private Technician assignedTech;
        
        public final static String ROLE_TYPE = "Email";
        public final static String ROLE_FILE = "File";
        public final static String ROLE_PRINT = "Print";
        public final static String ROLE_CUSTOM = "Custom";

    public Server(String inSID, String inLo, String inRo, String inFa) {
        this.serverID = inSID;
        this.location = inLo;
        this.role = inRo;
        this.fault = inFa;
        switch (role) {
            case ROLE_TYPE:
                role = ROLE_TYPE;
                break;
                case ROLE_FILE:
                role = ROLE_FILE;
                break;
                case ROLE_PRINT:
                role = ROLE_PRINT;
                break;case ROLE_CUSTOM:
                role = ROLE_CUSTOM;
                break;
            default:
              role = ROLE_CUSTOM;
        }
    }

    public String getServerID() {
        return serverID;
    }

    public String getLocation() {
        return location;
    }

    public String getRole() {
        return role;
    }

    public String getFault() {
        return fault;
    }

    public Technician getAssignedTech() {
        return assignedTech;
    }

    public void setAssignedTech(Technician assignedTech) {
        this.assignedTech = assignedTech;
    }

    @Override
    public String toString() {
        return "Server :" + "serverID  \n" + serverID + "(role: role) \n fault @ location=" + location + ", role=" + role + ", fault=" + fault + ", to : assigned " + assignedTech + '}';
    }
        
    
}
