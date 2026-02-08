
/**
 * Write a description of class ProPlan here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ProPlan extends AIModel
{
    private int availableTeamSlots;
   
    //constructor
    public ProPlan(String modelName,double price, int modelParameterCount, String contextWindowSize,int availableTeamSlots){
       super(modelName,price,modelParameterCount,contextWindowSize);
       this.availableTeamSlots=availableTeamSlots;
    }
    
    //method to add team member
    public String addTeamMember(String teamMemberName){
        if(availableTeamSlots>=1){
            availableTeamSlots=availableTeamSlots-1;
            return "Team member "+teamMemberName+ " has been successfully added to the team." + "\n" +
                   "Remaining slots: " + availableTeamSlots; 
        }
        else{
            return "No available team slots.";
        }
    }
    
    //method to remove team member
    public String removeTeamMember(String teamMemberName){
            availableTeamSlots=availableTeamSlots+1;
            return "Team member "+teamMemberName+ " has been successfully removed from the team." + "\n" +
                   "Remaining slots: " + availableTeamSlots; 
    }
    
    //display with Overriding
    @Override
    public String display(){
        return super.display() + 
            "Available Team Slots: " + availableTeamSlots + "\n";
    }
}