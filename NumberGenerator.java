/*
 * This is a class to hold the numbergenerator infomation.

 @author Eishi Sano
 * @version ver1.0.0
 */

public class NumberGenerator
{
     private int lowerBound;
     private int upperBound;
    
    /**
    * Default constructor, having no any parameter
    */ 
    public NumberGenerator()
    {
        lowerBound = 1;
        upperBound = 100;
    }

    /** Nondefalt constructor, initializing fileds
    *
    */
    public NumberGenerator(int lowerBound, int upperBound)
    {
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
    }

    // 
    // How to make new numbergeberator , use non-default constructor
    // datatype: NumberGenerator
    // datatype variableName = value
    // NubmberGeberator RNG = new NumberGenerator(50, 100)
       

     /** method that gets lower bound
    * @return lowerBound
    */
    public int getLowerBound()
    {
        return lowerBound;
    }

    /** method that get rondom number

    * @return getRandom
    */
    public int getRandomNumber()// make newrandomnumber by using L and H bound
    {
        int number = 0; //number means generatedRondomnumber
        number = (int)(Math.random() * (upperBound + 1 - lowerBound) + lowerBound);  //number means generatedRondomnumber
        return number; //number means generatedRondomnumber
    }

    // renturn type = int, function name = getRandomNumber, pass nothing
    // return variable = number, number = the previous line



    /** method that gets Upper bound
    * @return upperBound
    */
    public int getUpperBound()
    {
        return upperBound; // return upperBound from the field
    }

    /** Mutator method to set LowerBound.
    * @param lowerBound as an int which is used to set lowerBound.
    */
    public void setLowerBound(int lowerBound) // return nothing, use setLowerBound function, pass int lowerBound
    {
        this.lowerBound = lowerBound; // lowerBound = int lowerBound in the previous line   ,ex)setLowerBound(3), 
        //this.lowerBound = field, lowerBound = one we pass the function, use this. so java can tell the difference as both have same name
    }

    /** Mutator method to set UpperBound.
    * @param upperBound as an int which is used to set upperBound.
    */
    public void setUpperBound(int upperBound) 
    {
        this.upperBound = upperBound;
    }

}
