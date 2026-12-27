/**
 * @author Pablo Herrera & Jorge Andrino
 * @since 8/04/2022
 * @version 1
 *
 * Class object Patient, it has a name, symptom and priority
 */
public class Patient implements Comparable<Patient>{
    private String name;
    private String symptom;
    private String priority;

    Patient(String name, String symptom,String priority){
        this.name = name;
        this.symptom = symptom;
        this.priority = priority;
    }

    /**
     * changes names
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * gets the name
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * changes the symptom of the patient
     * @param symptom
     */
    public void setSymptom(String symptom) {
        this.symptom = symptom;
    }

    /**
     * gets the symptom
     * @return symptom
     */
    public String getSymptom() {
        return symptom;
    }

    /**
     * changes priority of patient
     * @param priority
     */
    public void setPriority(String priority) {
        this.priority = priority;
    }

    /**
     * gets the priority of the patient
     * @return priority
     */
    public String getPriority() {
        return priority;
    }

    /**
     * Compares the priority of this patient with another patient
     * @param o Patient
     * @return integer depending on the letters of priority and parameter Patient
     */
    public int compareTo(Patient o) {
        return priority.compareTo(o.getPriority());
    }

    /**
     *
     * @return attributes of the patient
     */
    public String toString(){
        return name+","+symptom+","+priority;
    }
}
