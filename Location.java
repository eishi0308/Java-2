/*
 * This is a class to hold the Location infomation.

 @author Eishi Sano
 * @version ver1.0.0
 */

public class Location
{
    private String name;
    private CitizenScientist scientist;
    private int[] totalWhale;
    private int[] totalInjured;
    private int WWLD;

    /**
    * Default constructor, having no any parameter
    */
    public Location()
    {
        name = "unknown";
        scientist = new CitizenScientist();
        totalWhale = new int[11];
        totalInjured = new int[5];
        WWLD = 0;
    }

    /** Nondefalt constructor, initializing fileds
    *
    */
    public Location(String name)
    {
        this.name = name;
        scientist = new CitizenScientist();
        totalWhale = new int[11];
        totalInjured = new int[5];
        WWLD = 0;
    }

    private void countTotalSpecies()
    {
        for(Whale whale: scientist.getWhaleList())
        {
            if(whale.getSpecies() == "Humpback")
            {
                if(whale.getBaby())
                {
                    totalWhale[1] += 1;
                }
                else
                {
                    totalWhale[0] += 1;
                }
                if(whale.getInjured())
                {
                    totalInjured[0] += 1;
                }
                if(whale.getMigaloo())
                {
                    totalWhale[10] += 1;
                }
            }
            else if(whale.getSpecies() == "Minke")
            {
                if(whale.getBaby())
                {
                    totalWhale[3] += 1;
                }
                else
                {
                    totalWhale[2] += 1;
                }
                if(whale.getInjured())
                {
                    totalInjured[1] += 1;
                }
            }
            else if(whale.getSpecies() == "Southern Right")
            {
                if(whale.getBaby())
                {
                    totalWhale[5] += 1;
                }
                else
                {
                    totalWhale[4] += 1;
                }
                if(whale.getInjured())
                {
                    totalInjured[2] += 1;
                }
            }
            else if(whale.getSpecies() == "Blue")
            {
                if(whale.getBaby())
                {
                    totalWhale[7] += 1;
                }
                else
                {
                    totalWhale[6] += 1;
                }
                if(whale.getInjured())
                {
                    totalInjured[3] += 1;
                }
            }
            else if(whale.getSpecies() == "Orca")
            {
                if(whale.getBaby())
                {
                    totalWhale[9] += 1;
                }
                else
                {
                    totalWhale[8] += 1;
                }
                if(whale.getInjured())
                {
                    totalInjured[4] += 1;
                }
            }
        }
    }

    /** method that gets name
    * @return name
    */
    public String getName()
    {
        return name;
    }

    /** method that gets name
    * @return name
    */
    public CitizenScientist getScientist()
    {
        return scientist;
    }

    /** Mutator method to set name.
    * @param name as an String which is used to set name.
    */
    public void setName(String name)
    {
        this.name = name;
    }

    /** Mutator method to set scientist.
    * @param scientist as a CitizenScientist which is used to set scientist.
    */
    public void setScientist(CitizenScientist scientist)
    {
        this.scientist = scientist;
    }

    /** method that gets WWLD
    * @return WWLD
    */
    public int getWWLD()
    {
        return WWLD;
    }

    /** Mutator method to set WWLD
    * @param WWLD as an int which is used to set WWLD
    */
    public void setWWLD(int WWLD)
    {
        this.WWLD = WWLD;
    }

    /** method to display locaction name, scientist, and WWLD
    * 
    */
    public void display()
    {
        System.out.println("Location name is :" + name);
        scientist.display();
        System.out.println("WWLD = " + WWLD);
    }

    /** method to display the total number of whales sighted
    * 
    */
    public void displayTotalWhales()
    {
        System.out.println("Total number of whales sighted " + scientist.getWhaleList().size() + "\n");
    }

    /** method to display the total number of whales sighted
    * 
    */
    public void displayAdultWhaleInfo()
    {
        boolean migalooSeen = false;
        boolean migalooInjured = false;
        boolean migalooDirection = false;

        for(Whale whale : scientist.getWhaleList())
        {
            if(!whale.getBaby())
            {
                System.out.println("Species of whale: " + whale.getSpecies());
                if (whale.getDestination())
                {
                    System.out.println("Direction of travel: North"  );
                }
                else
                {
                    System.out.println("Direction of travel: South"  );
                }
                System.out.println("it has an accompanying calf: " + whale.getCalve());
                System.out.println("it is injured:" + whale.getInjured() + "\n");

                if(whale.getMigaloo())
                {
                    migalooSeen = true;
                    migalooDirection = whale.getDestination();
                    migalooInjured = whale.getInjured();
                }
            }
            if(migalooSeen) //// Coding qality?? shoud I change to String??
            {
                if(migalooDirection)
                {
                    System.out.println("Migaloo sighted travelling North");
                    System.out.println("Migaloo appeared injured: " + migalooInjured + "\n");
                }
                else
                {
                    System.out.println("Migaloo sighted travelling South");
                    System.out.println("Migaloo appeared injured: " + migalooInjured + "\n");
                }
            }
        }

    }

    /** method to calculate WWLD
    * 
    */
    public void calculateWWLD()
    {
        int tempWWLD = 0;

        for(Whale whale : scientist.getWhaleList())
        {
            if(!whale.getBaby())
            {
                tempWWLD += 1;
            }
            if(whale.getCalve())
            {
                tempWWLD += 2;
            }
            if(whale.getRare())
            {
                tempWWLD += 4;
            }
            if(whale.getMigaloo())
            {
                tempWWLD += 10;
            }
        }
        WWLD += tempWWLD;

    }

    public int[] getTotalWhale()
    {
        return totalWhale;
    }

    public int[] getTotalInjured()
    {
        return totalInjured;
    }

    /** method to simulate each location
    * 
    */
    public void simulateLocation()
    {
        NumberGenerator numberGenerator = new NumberGenerator(0,9);
        int numberAdult = numberGenerator.getRandomNumber(); // generate ramdom number

        for(int i = 0; i < numberAdult; i++)
        {
            scientist.reportWhale();
        }

        System.out.println("Location name is : " + name);
        displayTotalWhales(); //Specific actions at each location:1.1
        displayAdultWhaleInfo();  //1.2-3
        calculateWWLD();
        countTotalSpecies();

    }

}



   
