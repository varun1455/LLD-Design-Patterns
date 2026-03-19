package DecoratorDesign;

public class PlainText implements IText{

    private String text;

    PlainText(String text){
        this.text = text;
    }
    @Override
    public String getContent() {
        return text;
    }
}
