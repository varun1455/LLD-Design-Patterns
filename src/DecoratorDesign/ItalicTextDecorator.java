package DecoratorDesign;

public class ItalicTextDecorator extends TextDecorator{
    ItalicTextDecorator(IText itext) {
        super(itext);
    }

    @Override
    public String getContent() {
        return "<i>" + itext.getContent() + "</i>";
    }
}
