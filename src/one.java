public class one extends AbstractElement{

    public one(String n) {
        super(n);
    }


    @Override
    public void accept(Visitor v) {
        v.visit1(this);
    }
}
