public abstract class AbstractElement implements Element{
    private final String name;

    public AbstractElement(String n){
        name = n;
    }

    public String getName(){
        return name;
    }
}
