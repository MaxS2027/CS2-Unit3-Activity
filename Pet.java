public class Pet{
    private String name;
    private int age;
    private int weight;
    private String type;
    private boolean sterile; 

    public Pet(){
        this.name = "John";
        this.age = 9;
        this.weight = 100;
        this.type = "lizard";
        this.sterile = true;
    }
    public Pet(String n, int a, int w, String t, boolean s){
        this.name = n;
        this.age = a;
        this.weight = w;
        this.type = t;
        this.sterile = s;

    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public int getWeight(){
        return weight;
    }
    public String getType(){
        return type;
    }
    public boolean getSterile(){
        return sterile;
    }
    public String toString(){
        return "name:" + name + " Type : " + type + " Weight: " + weight + " Sterile: " + sterile;
    }
    public void setName(String newName){
        this.name = newName;
    }
    public void setType(String newType){
        this.type = newType;
    }
    public void setAge(int newAge){
        this.age = newAge;
    }
    public void setSterile(boolean newSterile){
        this.sterile = newSterile;
    }
}