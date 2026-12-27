/**
 * @author Pablo Herrera, Pedro Marroquin & Jose Auyon
 * @since 22/01/2022
 * @version 2.0
 * 
 * Part of the radio simulator.
 */
import java.math.BigDecimal;
import java.math.RoundingMode;

public class RadioObject implements Radio{

    RadioObject(){}
    private boolean RadioOn = false; //the radio starts off
    private boolean Frequency = true;//true for AM, false for FM
    private double AmStation = 530;
    private double FmStation = 87.9;
    private double CurrentStation;
    private double[] FavoriteStations = {530,530,530,530,530,530,87.9,87.9,87.9,87.9,87.9,87.9};

/**
 * Returns whether the radio is on
 */
    @Override
    public boolean isOn() {
        return RadioOn;
    }
/**
 * Turns the radio on or off
 */
    @Override
    public void turnOnOff() {
        if(RadioOn == false){
            RadioOn = true;
        }else{
            RadioOn = false;
        }
    }
/**
 * Moves to the next station on the current band
 */
    @Override
    public void nextStation(boolean frequency) {
        if(frequency == true){
            AmStation = AmStation+10;
            if(AmStation > 1610){
                AmStation = 530;
            }
        }else{
            double new_station = FmStation;
            new_station = new_station + 0.2;
            double Station = new BigDecimal(new_station).setScale(1,RoundingMode.HALF_EVEN).doubleValue();
            FmStation = Station;
            if(FmStation > 107.9){
                FmStation = 87.9;
            }
        }
    }
/**
 * Goes back to the previous station
 */
    @Override
    public void prevStation(boolean frequency) {
        if(frequency == true){
            AmStation = AmStation-10;
            if(AmStation < 530){
                AmStation = 1610;
            }
        }else{
            double new_station = FmStation;
            new_station = new_station - 0.2;
            double Station = new BigDecimal(new_station).setScale(1,RoundingMode.HALF_EVEN).doubleValue();
            FmStation = Station;
            if(FmStation < 87.9){
                FmStation = 107.9;
            }
        }
    }

/**
 * Returns the station for the current band (AM/FM)
 */
    @Override
    public double getStation() {
        if(Frequency == true){
            CurrentStation = AmStation;
        }else{
            CurrentStation = FmStation;
        }
        return CurrentStation;
    }
/**
 * Saves a station in a memory slot of the current band
 */
    @Override
    public void saveStation(int position, double station) {
        if(Frequency == true){
            switch(position){
                case 1:
                FavoriteStations[0] = station;
                break;
                case 2:
                FavoriteStations[1] = station;
                break;
                case 3:
                FavoriteStations[2] = station;
                break;
                case 4:
                FavoriteStations[3] = station;
                break;
                case 5:
                FavoriteStations[4] = station;
                break;
                case 6:
                FavoriteStations[5] = station;
                break;
            }//end of slots
        }//AM band
        else{
            switch(position){
                case 1:
                FavoriteStations[6] = station;
                break;
                case 2:
                FavoriteStations[7] = station;
                break;
                case 3:
                FavoriteStations[8] = station;
                break;
                case 4:
                FavoriteStations[9] = station;
                break;
                case 5:
                FavoriteStations[10] = station;
                break;
                case 6:
                FavoriteStations[11] = station;
                break;
            }
        }//FM band
    }
/**
 * Returns a favorite station saved before
 */
    @Override
    public double getSavedStation(int position) {
        if(Frequency == true){
            switch(position){
                case 1:
                AmStation = FavoriteStations[0];
                break;
                case 2:
                AmStation = FavoriteStations[1];
                break;
                case 3:
                AmStation = FavoriteStations[2];
                break;
                case 4:
                AmStation = FavoriteStations[3];
                break;
                case 5:
                AmStation = FavoriteStations[4];
                break;
                case 6:
                AmStation = FavoriteStations[5];
                break;
            }
            CurrentStation = AmStation;
        }//AM band
        if(Frequency == false){
            if(position==1){
                FmStation = FavoriteStations[6];
            }
            if(position==2){
                FmStation = FavoriteStations[7];
            }
            if(position==3){
                FmStation = FavoriteStations[8];
            }
            if(position==4){
                FmStation = FavoriteStations[9];
            }
            if(position==5){
                FmStation = FavoriteStations[10];
            }
            if(position==6){
                FmStation = FavoriteStations[11];
            }
            CurrentStation = FmStation;
        }//FM band
        return CurrentStation;
    }
/**
 * Returns the current band
 */
    @Override
    public boolean getFrequency() {
        return Frequency;
    }
/**
 * Switches between AM and FM
 */
    @Override
    public void switchAMFM() {
        if(Frequency == false){
            Frequency = true;
        }else{
            Frequency = false;
        }
        
    }

}