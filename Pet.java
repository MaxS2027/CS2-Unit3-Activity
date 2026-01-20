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
    public void setName(String newName){
        this.name = newName;
    }
}
