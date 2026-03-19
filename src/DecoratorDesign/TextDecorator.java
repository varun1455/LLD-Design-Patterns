package DecoratorDesign;

 abstract public class TextDecorator implements IText{

    protected IText itext;

    TextDecorator(IText itext){
        this.itext = itext;
    }

}
