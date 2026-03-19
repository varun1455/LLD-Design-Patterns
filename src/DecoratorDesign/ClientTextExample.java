package DecoratorDesign;

public class ClientTextExample {

    public static void main(String[] args) {
        PlainText p1 = new PlainText("Hello World");
        System.out.println(p1.getContent());

        BoldTextDecorator p2 = new BoldTextDecorator(p1);
        System.out.println(p2.getContent());

        ItalicTextDecorator p3 = new ItalicTextDecorator(p2);
        System.out.println(p3.getContent());

        ColorTextDecorator p4 = new ColorTextDecorator(p3, "red");
        System.out.println(p4.getContent());
    }

}
