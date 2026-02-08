
/**
 * Write a description of class AIModel here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AIModel
{
    //attributes
    private String modelName;
    private double price;
    private int modelParameterCount;
    private String contextWindowSize;
    
    //constructor
    public AIModel(String modelName,double price, int modelParameterCount, String contextWindowSize)
    {
        this.modelName=modelName;
        this.price=price;
        this.modelParameterCount=modelParameterCount;
        this.contextWindowSize=contextWindowSize;
    }
    
    //modelName getter
    public String getModelName(){
        return this.modelName;
    }
    
    //price getter
    public double getPrice(){
        return this.price;
    }
    
    //modelParameterCount getter
    public int getModelParameterCount(){
        return this.modelParameterCount;
    }
    
    //contextWindowSize getter
    public String getContextWindowSize(){
        return this.contextWindowSize;
    }
    
    //display method
    public String display(){
          return "AI Model Details\n"
         + "Model Name: " + this.modelName + "\n"
         + "Price (per 1 Lakh tokens): " + this.price + "\n"
         + "Parameter Count (in billions): " + this.modelParameterCount + "\n"
         + "Context Window Size: " + this.contextWindowSize+"\n";
    }
}