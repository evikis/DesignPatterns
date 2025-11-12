
public class BuilderPC {
    public static void main(String[] args) {
        System.out.println("~Сборка игровых ПК~");

        GamingPC budgetPc = new GamingPC
                .Builder("i5", "RTX4060")
                .ram(16)
                .build();

        GamingPC topPc = new GamingPC
                .Builder("i9", "RTX 5090")
                .ram(64)
                .ssd(2000)
                .liquidCooling(true)
                .rgbLighting(true)
                .build();
        System.out.println(budgetPc);
        System.out.println(topPc);
    }
}

class GamingPC{
    private final String cpu;
    private final String gpu;
    private final int ram;
    private final int ssd;
    private final boolean liquidCooling;
    private final boolean rgbLighting;

    private GamingPC(Builder builder) {
        this.cpu = builder.cpu;
        this.gpu = builder.gpu;
        this.ram = builder.ram;
        this.ssd = builder.ssd;
        this.liquidCooling = builder.liquidCooling;
        this.rgbLighting = builder.rgbLighting;
    }

    public static class Builder{
        private final String cpu;
        public final String gpu;
        public int ram = 16;
        public int ssd = 512;
        public boolean liquidCooling = false;
        public boolean rgbLighting = false;

        public Builder(String cpu, String gpu) {
            this.cpu = cpu;
            this.gpu = gpu;
        }

        public Builder ram(int ram){
            this.ram = ram;
            return this;
        }

        public Builder ssd(int ssd){
            this.ssd = ssd;
            return this;
        }

        public Builder liquidCooling(boolean liquidCooling){
            this.liquidCooling = liquidCooling;
            return this;
        }

        public Builder rgbLighting(boolean rgbLighting){
            this.rgbLighting = rgbLighting;
            return this;
        }

        public GamingPC build(){
            return new GamingPC(this);
        }
    }

    @Override
    public String toString() {
        return "GamingPC{" +
                "cpu='" + cpu + '\'' +
                ", gpu='" + gpu + '\'' +
                ", ram=" + ram +
                ", ssd=" + ssd +
                ", liquidCooling=" + liquidCooling +
                ", rgbLighting=" + rgbLighting +
                '}';
    }
}
