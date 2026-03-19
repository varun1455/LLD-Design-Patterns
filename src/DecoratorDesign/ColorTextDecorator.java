package DecoratorDesign;

public class ColorTextDecorator extends TextDecorator{

    private String color;
    ColorTextDecorator(IText itext, String color) {
        super(itext);
        this.color = color;

    }

    @Override
    public String getContent() {
        return "<span style='color:" + color + "'>" + itext.getContent() + "</span>";
    }
}
