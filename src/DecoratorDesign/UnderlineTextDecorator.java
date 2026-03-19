package DecoratorDesign;

public class UnderlineTextDecorator extends TextDecorator{
    UnderlineTextDecorator(IText itext) {
        super(itext);
    }

    @Override
    public String getContent() {
        return "<u>" + itext.getContent() + "</u>";
    }
}
