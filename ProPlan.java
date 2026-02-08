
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
}