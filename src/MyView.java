import java.lang.classfile.Label;

public class MyView implements Observer {
    private Label label;
    private Model model;

    public MyView(Model m){
        model = m;
        model.addObserver(this);

    }

    public void update(int value){
        //label.setText(String.valueOf(value));
    }

}
