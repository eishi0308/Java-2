/*
 * This is a class to hold the CitizenScientist infomation.

 @author Eishi Sano
 * @version ver1.0.0
 */

import java.util.ArrayList;

public class CitizenScientist
{
    private String name;
    private ArrayList<Whale> whaleList;

    /**
    * Default constructor, having no any parameter
    */
    public CitizenScientist()
    {
        name = "unknown";
        whaleList = new ArrayList<Whale>();
    }

    /** Nondefalt constructor, initializing fileds
    *
    */
    public CitizenScientist(String name, ArrayList<Whale> whaleList)
    {
        this.name = name;
        this.whaleList = whaleList;
    }

    /** method that gets name
    * @return name
    */
    public String getName()
    {
        return name;
    }

    /** method that gets whaleList
    * @return whaleList
    */
    public ArrayList<Whale> getWhaleList()
    {
        return whaleList;
    }

    /** Mutator method to set name.
    * @param name as an String which is used to set name.
    */
    public void setName(String name)
    {
        this.name = name;
    }

    /** Mutator method to set whaleList.
    * @param whaleList as an ArrayList which is used to set whaleList.
    */
    public void setWhaleList(ArrayList<Whale> whaleList)
    {
        this.whaleList = whaleList;
    }

    public void display()  
    {
        System.out.println("Scientist's name is " + name);

        for(Whale whale: whaleList)
        {
            whale.display();
        }

        // for(int i = 0; i < whaleList.size(); i++)
        // {
        //     Whale whale = whaleList.get(i);
        //     whale.display();
        // }

    }

    /** method to report whale species.
    * @param tempSpecies
    */
    public String reportSpecies()
    {
        String tempSpecies = "";

        //in between follow 3. to detetermine the species;
        NumberGenerator numberGenerator = new NumberGenerator(1,100);
        int randomNumber = numberGenerator.getRandomNumber();
        
        if(randomNumber >= 1 && randomNumber <= 50)
        {
            tempSpecies = "Humpback";
        }

        else if(randomNumber >= 51 && randomNumber <= 75)
        {
            tempSpecies = "Minke";
        }

        else if(randomNumber >= 76 && randomNumber <= 95)
        {
            tempSpecies = "Southern Right";
        }

        else if(randomNumber >= 96 && randomNumber <= 98)
        {
            tempSpecies = "Blue";
        }

        else if(randomNumber >= 99 && randomNumber <= 100)
        {
            tempSpecies = "Orca";
        }

        return tempSpecies;
    }

    /** method to report destination.
    * @param tempDestination
    */
    public boolean reportDestination()
    {
        boolean tempDestination = true;

        //in between follow 3. to detetermine the species;
        NumberGenerator numberGenerator = new NumberGenerator(0,1);
        int randomNumber = numberGenerator.getRandomNumber();

        if(randomNumber == 0)
        {
            tempDestination = true;
        }
        else if(randomNumber == 1)
        {
            tempDestination = false;
        }

        return tempDestination;
    }

    /** method to report whether it is injured or not.
    * @param tempInjured
    */
    public boolean reportInjured()
    {
        boolean tempInjured = true;

        //in between follow 3. to detetermine the species;
        NumberGenerator numberGenerator = new NumberGenerator(1,10);
        int randomNumber = numberGenerator.getRandomNumber();

        if(randomNumber == 1)
        {
           tempInjured  = true;
        }
        else
        {
            tempInjured = false;
        }
        
        return tempInjured;
    }

    /** method to report whether it is Migaloo or not.
    * @param tempMigaloo
    */
    public boolean reportMigaloo(String species)
    {
        boolean tempMigaloo = false;

        if(species.equals("Humpback"))
        {
            //in between follow 3. to detetermine the species;
            NumberGenerator numberGenerator = new NumberGenerator(1, 100);
            int randomNumber = numberGenerator.getRandomNumber();

            if(randomNumber == 1)
            {
                tempMigaloo = true;
            }
            else
            {
                tempMigaloo = false;
            }
        }

        return tempMigaloo;
    }

    /** method to report whether it is Migaloo or not.
    * @param tempMigaloo
    */
    public boolean reportCalve(boolean destination)
    {
        boolean tempCalve = false;
    
        if(!destination)
        {
            //in between follow 3. to detetermine the species;
            NumberGenerator numberGenerator = new NumberGenerator(0,1);
            int randomNumber = numberGenerator.getRandomNumber();

            if(randomNumber == 0)
            {
                tempCalve = true;
            }
            else if(randomNumber == 1)
            {
                tempCalve = false;
            }
        }
        
        return tempCalve;
    }

    /** method to report whether it is rare or not.
    * @param tempRare
    */
    public boolean reportRare(String species)
    {
        boolean tempRare = true;

        if(species.equals("Blue") || species.equals("Orca") )
        {
           tempRare = true;
        }
        else
        {
            tempRare = false;
        }
        
        return tempRare;
    }

    /** method to report all whale information.
    * 
    */
    public void reportWhale()
    {
        String species = reportSpecies();
        boolean destination = reportDestination();
        boolean injured = reportInjured();
        boolean baby = false;
        boolean Migaloo = reportMigaloo(species);
        boolean calve = reportCalve(destination); //yes
        boolean rare = reportRare(species);

        Whale whale = new Whale(species, destination, injured, baby, Migaloo, calve, rare); //non-defalut whale
        
        //add whale to the whaleList
        whaleList.add(whale); 

        //if calve is true, make new baby whale and add to list
        if (calve)
        {
            boolean babyInjured = reportInjured();
            Whale babyWhale = new Whale(species, destination, babyInjured, true, false, false, rare);
            whaleList.add(babyWhale); 
        }

    }

    /** method that gets specificWhale
    * @return whaleList.get(index)
    */
    public Whale getSpecificWhale(int index)
    {
        return whaleList.get(index); 
    }

    /** Mutator method to set specificwhale.
    * @param index as an int which is used to set index.
    * @param whale as an Whale which is used to set whale.
    */
    public void setSpecificWhale(int index, Whale whale )
    {
        whaleList.set(index, whale);
    }

// for loop
// for(int = 0; liset.size();i++)
// print(list.get(i))

}

    
