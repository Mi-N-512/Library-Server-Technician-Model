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
//q.2.1
public class Technician {
    private String techID;
     private String name;
      private int experience;
       private String roleSpeciality;
//q 2.2
    public Technician(String inTID, String inN, int inE, String inR) {
        this.techID = inTID;
        this.name = inN;
        this.experience = inE;
        this.roleSpeciality = inR;
    }
//q 2.3
    public String getTechID() {
        return techID;
    }

    public String getName() {
        return name;
    }

    public int getExperience() {
        return experience;
    }

    public String getRoleSpeciality() {
        return roleSpeciality;
    }

    //q 2.4
    @Override
    public String toString() {
        return "Technician{" + "techID=" + techID + ", name=" + name + ", Years " + experience + ", roleSpeciality=" + roleSpeciality + '}';
    }

   
       
       
}
