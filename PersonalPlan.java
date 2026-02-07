
/**
 * Write a description of class PersonalPlan here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PersonalPlan extends AIModel
{
    private int remainingPrompts;
   
    //constructor
    public PersonalPlan(String modelName,double price, int modelParameterCount, String contextWindowSize,int remainingPrompts){
       super(modelName,price,modelParameterCount,contextWindowSize);
       this.remainingPrompts=remainingPrompts;
    }
    
    //method to buy prompts
    
    
    
   
}