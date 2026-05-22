public class printVistor implements Visitor{
    @Override
    public void visit1(one pOne) {
        System.out.println(pOne.getName());
    }
}
