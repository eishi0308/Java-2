import java.util.ArrayList;
/*
 * This is a class to hold the WhaleWatching infomation.

 @author Eishi Sano
 * @version ver1.0.0
 */
public class WhaleWatching
{
    private ArrayList<Location> observationLocationList;
    private ArrayList<int[]> seasonObservationList;

    /**
    * Default constructor, having no any parameter
    */
    public WhaleWatching()
    {
        observationLocationList = new ArrayList<Location>();
        seasonObservationList = new ArrayList<int[]>();
    }

    /** Nondefalt constructor, initializing fileds
    *
    */
    public WhaleWatching(ArrayList<Location> observationLocationList)
    {
        this.observationLocationList = observationLocationList;
        seasonObservationList = new ArrayList<int[]>();
    }
    
    /** method that gets observationLocationList
    * @return observationLocationList
    */
     public  ArrayList<Location> getObservationLocationList()
    {
        return observationLocationList;
    }

    /** method that gets seasonObservationList
    * @return seasonObservationList
    */
     public  ArrayList<int[]> getSeasonObservationList()
    {
        return seasonObservationList;
    }

    /** Mutator method to set observationLocationList
    * @param observationLocationList as an ArrayList which is used to set observationLocationList.
    */
    public void setObservationLocationList(ArrayList<Location> observationLocationList)
    {
        this.observationLocationList = observationLocationList;
    }

    /** Mutator method to set seasonObservationList.
    * @param seasonObservationList as an ArrayList which is used to set seasonObservationList.
    */
    public void setSeasonObservationList(ArrayList<int[]> seasonObservationList)
    {
        this.seasonObservationList = seasonObservationList;
    }


    /** method that gets specificObservationLocation
    * @return observationLocationList.get(index)
    */
    public Location getSpecificObservationLocation(int index)
    {
        return observationLocationList.get(index); //observationLocationList: object + method
    }

    /** method that gets specificSeasonObservation
    * @return seasonObservationList.get(index)
    */
    public int[] getSpecificSeasonObservation(int index)
    {
        return seasonObservationList.get(index);
    }

    /** Mutator method to set specificObservationLocation.
    * @param index as an int which is used to set index.
    * @param observationLocation as a Location which is used to set observationLocation.
    */
    public void setSpecificObservationLocation(int index, Location observationLocation)
    {
        if(index >= 0 && index < observationLocationList.size())
        {
            observationLocationList.set(index, observationLocation);
        }

    }

    /** Mutator method to set specificSeasonObservation
    * @param index as an int which is used to set index.
    * @param seasonObservation as an int[] which is used to set seasonObservation.
    */
    public void setSpecificSeasonObservation(int index, int[] seasonObservation)
    {
        if(index >= 0 && index < seasonObservationList.size())
        {
            seasonObservationList.set(index, seasonObservation);
        }
    }

    public void simulateAllLocation()
    {
        for(Location location : observationLocationList)
        {
            location.simulateLocation();
        }
    }

    public void startProgram()
    {
        System.out.println("Welcome to the whale watching simulation");
        readFileDate();
        simulateAllLocation();
        displayTotalSpeices();
        updateSeasonObservation();
        writeFileDate();
    }

    public static void main(String[] args)
    {
        Location location1 = new Location("Eden");
        Location location2 = new Location("Jervis Bay");
        Location location3 = new Location("Byron Bay");
        Location location4 = new Location("Hervey");
        ArrayList<Location> locationList = new ArrayList<Location>();

        locationList.add(location1);
        locationList.add(location2);
        locationList.add(location3);
        locationList.add(location4);
        WhaleWatching whaleSimulation = new WhaleWatching(locationList);
        whaleSimulation.startProgram();
        
    }

    public void displayTotalSpeices()
    {
        int totalWhale = 0;
        int totalBaby = 0;
        int totalInjured = 0;
        int index = 0;
        for(int i = 0; i < 10; i+=2)
        {
            totalWhale = observationLocationList.get(0).getTotalWhale()[i];
            totalWhale += observationLocationList.get(1).getTotalWhale()[i];
            totalWhale += observationLocationList.get(2).getTotalWhale()[i];
            totalWhale += observationLocationList.get(3).getTotalWhale()[i];

            totalBaby = observationLocationList.get(0).getTotalWhale()[i + 1];
            totalBaby += observationLocationList.get(1).getTotalWhale()[i + 1];
            totalBaby += observationLocationList.get(2).getTotalWhale()[i + 1];
            totalBaby += observationLocationList.get(3).getTotalWhale()[i + 1];
            
            totalInjured = observationLocationList.get(0).getTotalWhale()[index];
            totalInjured += observationLocationList.get(1).getTotalWhale()[index];
            totalInjured += observationLocationList.get(2).getTotalWhale()[index];
            totalInjured += observationLocationList.get(3).getTotalWhale()[index];

            if (index == 0)
            {
                System.out.println("Total Humpbacks: " + totalWhale);
                System.out.println("Total Humpback baby's: " + totalBaby);
                System.out.println("Total Humpback injured: " + totalInjured);
            }
            else if (index == 1)
            {
                System.out.println("Total Minke: " + totalWhale);
                System.out.println("Total Minke baby's: " + totalBaby);
                System.out.println("Total Minke injured: " + totalInjured);
            }
            else if (index == 2)
            {
                System.out.println("Total Southern Right: " + totalWhale);
                System.out.println("Total Southern Right baby's: " + totalBaby);
                System.out.println("Total Southern Right injured: " + totalInjured);
            }
             else if (index == 3)
            {
                System.out.println("Total Blue: " + totalWhale);
                System.out.println("Total Blue baby's: " + totalBaby);
                System.out.println("Total Blue injured: " + totalInjured);
            }
            else if (index == 4)
            {
                System.out.println("Total Orca: " + totalWhale);
                System.out.println("Total Orca baby's: " + totalBaby);
                System.out.println("Total Orca injured: " + totalInjured);
            }
            index++;
        }
    }

    public void readFileDate()
    {
        File inFile = new File();
        ArrayList<String> data = inFile.readFile();
        ArrayList<String[]> splitData = new ArrayList<String[]>();
        for (String line : data)
        {
            splitData.add(line.split(","));
        }
        int[] tempData = new int[11];
        for (String[] line : splitData)
        {
            int i = 0;
            for (String numberData : line)
            {
                tempData[i] = Integer.parseInt(numberData);
                i++;
            }
            seasonObservationList.add(tempData);
        }
    }

    public void updateSeasonObservation()
    {
        for (int i = 0; i < seasonObservationList.size(); i++)
        {
            for (int j = 0; j < seasonObservationList.get(i).length; j++)
            {
                 seasonObservationList.get(i)[j] += observationLocationList.get(i).getTotalWhale()[j];
            }
        }
    }

    public void writeFileDate()
    {
        File outFile = new File();
        ArrayList<String> writeData = new ArrayList<String>();
        
        for (int[] numberData : seasonObservationList)
        {
            String tempData = "";

            tempData += numberData[0] + "," + numberData[1] + ",";
            tempData += numberData[2] + "," + numberData[3] + ",";    
            tempData += numberData[4] + "," + numberData[5] + ",";          
            tempData += numberData[6] + "," + numberData[7] + ",";           
            tempData += numberData[8] + "," + numberData[9] + ",";        
            tempData += numberData[10] + "\n";
            writeData.add(tempData);
        }
        outFile.writeFile(writeData);
    }
}





