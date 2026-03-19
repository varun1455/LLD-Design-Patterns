public abstract class AbstractFactoryExample {
    public abstract Chair createChair();
    public abstract Sofa createSofa();
    public abstract Table createTable();
}

interface Chair{}
interface Sofa{}
interface Table{}

class VictorianChair implements Chair{}
class ModernChair implements Chair{ }
class ModernSofa implements Sofa{}
class VictorianSofa implements Sofa{}
class ModernTable implements Table{}
class VictorianTable implements Table{}

class victorianFurniture extends AbstractFactoryExample{

    @Override
    public Chair createChair() {
        return new VictorianChair();
    }

    @Override
    public Sofa createSofa() {
        return new VictorianSofa();
    }

    @Override
    public Table createTable() {
        return new VictorianTable();
    }
}
class ModernFurniture extends AbstractFactoryExample{
    @Override
    public Chair createChair() {
        return new ModernChair();
    }

    @Override
    public Sofa createSofa() {
        return new ModernSofa();
    }

    @Override
    public Table createTable() {
        return new ModernTable();
    }
}
