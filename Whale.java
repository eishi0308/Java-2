/*
 * This is a class to hold the Whale infomation.

 @author Eishi Sano
 * @version ver1.0.0
 */

public class Whale
{
    private String species;
    private boolean destination;
    private boolean injured; 
    private boolean baby;
    private boolean Migaloo;
    private boolean calve;
    private boolean rare;

    /**
    * Default constructor, having no any parameter
    */
    public Whale()
    {
        String species = "unknown";
        boolean destination = true;
        boolean injured = true; 
        boolean baby = true;
        boolean migaloo = true;
        boolean calve = true;
        boolean rare = true;
    }

    /** Nondefalt constructor, initializing fileds
    *
    */
    public Whale(String species, boolean destination, boolean injured, boolean baby, boolean migaloo, boolean calve, boolean rare)
    {
        this.species = species;
        this.destination = destination;
        this.injured = injured; 
        this.baby = baby;
        this.migaloo = migaloo;
        this.calve = calve;
        this.rare = rare;
    }

    /** method that gets species
    * @return species
    */
    public String getSpecies()
    {
        return species;
    }

    /** method that gets destination
    * @return destination
    */
    public boolean getDestination()
    {
        return destination;
    }

    /** method that gets injured
    * @return injured
    */
    public boolean getInjured()
    {
        return injured;
    }

    /** method that gets baby
    * @return baby
    */
    public boolean getBaby()
    {
        return baby;
    }

    /** method that gets migaloo
    * @return migaloo
    */
    public boolean getMigaloo()
    {
        return migaloo;
    }

    /** method that gets calve
    * @return calve
    */
    public boolean getCalve()
    {
        return calve;
    }

    /** method that gets rare
    * @return rare
    */
    public boolean getRare()
    {
        return rare;
    }

    /** Mutator method to set name.
    * @param species as an boolean which is used to set species.
    */
    public void setSpecies(boolean species)
    {
        this.species = species;
    }

    /** Mutator method to set destination.
    * @param destination as an boolean which is used to set destination.
    */
    public void setDestination(boolean destination)
    {
        this.destination = destination;
    }

    /** Mutator method to set injured.
    * @param injured as an boolean which is used to set injured.
    */
    public void setInjured(boolean injured)
    {
        this.injured = injured;
    }

    /** Mutator method to set baby.
    * @param baby as an boolean which is used to set baby.
    */
    public void setBaby(boolean baby)
    {
        this.baby = baby;
    }

    /** Mutator method to set migaloo.
    * @param migaloo as an boolean which is used to set migaloo.
    */
    public void setMigaloo(boolean migaloo)
    {
        this.migaloo = migaloo;
    }

    /** Mutator method to set calve.
    * @param calve as an boolean which is used to set calve.
    */
    public void setCalve(boolean calve)
    {
        this.baby = baby;
    }

    /** Mutator method to set rare.
    * @param rare as an boolean which is used to set rare.
    */
    public void setRare(boolean rare)
    {
        this.rare = rare;
    }

    /** method to display species, destination, and whether it is baby, migaloo, calve, and rare or not.
    * 
    */
    public void display()
    {
        System.out.println("Species of Whale is: " + species);
        System.out.println("Destination: " + destination);
        System.out.println("Whale injured?: " + injured);
        System.out.println("is Baby?: " + baby);
        System.out.println("is Migaloo?: " + migaloo);
        System.out.println("has calve?: " + calve);
        System.out.println("is rare?: " + rare + "\n");
    }

}






