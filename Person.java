public abstract class Person implements Displayable {
    private String id;
    private String name;

    public Person(String id, String name){
        this.id = id;
        this.name = name;
    }

    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }

    public abstract String getRole();

    @Override 
    public void displayInfo(){
        System.out.println("ID: " + id + " Name: " + name);
    }
}
