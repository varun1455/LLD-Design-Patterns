package DecoratorDesign;

public class BoldTextDecorator extends TextDecorator{
    BoldTextDecorator(IText itext) {
        super(itext);
    }

    @Override
    public String getContent() {
        return "<b>" + itext.getContent() + "</b>";
    }
}
