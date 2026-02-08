import java.util.Scanner;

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
    public String buyPrompts(int numberOfPrompts){
        if (numberOfPrompts<0){
            return "Please enter a positive value OR Upgrade to ProPlan.";
        }
        else{
            remainingPrompts=remainingPrompts+numberOfPrompts;
            return "The prompts have been succesfully added. The remaining prompts now are: "+remainingPrompts;
        }
    }
    
    //method to enter propmpts
    public String enterPrompts(String promptText, int expectedOutputLength){
        if(remainingPrompts>0){
            remainingPrompts=remainingPrompts - 1;
            return "Prompt details" + "\n "+
                    "Prompt text: " + promptText + "\n" +
                    "Expected Tokens (Output Length): " + expectedOutputLength + "\n" +
                    "Reamining Prompts: " + remainingPrompts;
        }
        else{
            return "The monthly plan limit has been reached. Please purchase more prompts if you wish to continue or Upgrade to ProPlan.";
        }
            
    }
    

    //display with Overriding
    @Override
    public String display(){
         return super.display() + 
                 "Remaining monthly prompts: " + this.remainingPrompts + "\n";
    }
   
}