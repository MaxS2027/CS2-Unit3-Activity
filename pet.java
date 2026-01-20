public classpet{
    private String name;
    private int age;
    private int weight;
    private String type;
    private boolean sterile; 

    public pet(){
        this.name = "John";
        this.age = 9;
        this.weight = 100;
        this.type = "lizard";
        this.sterile = true;
    }
    public pet2(){
        this.name = "Bert";
        this.age = 999;
        this.weight = 10000;
        this.type = "Turtle";
        this.sterile = false;
    }
    public pet(String n, int a, int w, String t, boolean s){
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
}
