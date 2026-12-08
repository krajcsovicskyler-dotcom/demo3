public class Ski implements Equipment{
    private String SkiBrand;
    private String SkiModel;
    private int SkiSize;
    private String BindingBrand;
    private String BindingModel;
    private String BootBrand;
    private String BootModel;
    private int BootSize;

    public Ski(String SkiBrand, String SkiModel, int SkiSize, String BindingBrand, String BindingModel, String BootBrand, String BootModel, int BootSize) {
        this.SkiBrand = SkiBrand;
        this.SkiModel = SkiModel;
        this.SkiSize = SkiSize;
        this.BindingBrand = BindingBrand;
        this.BindingModel = BindingModel;
        this.BootBrand = BootBrand;
        this.BootModel = BootModel;
        this.BootSize = BootSize;
    }

    public String getSkiBrand() {
        return SkiBrand;
    }

    public void setSkiBrand(String skiBrand) {
        this.SkiBrand = skiBrand;
    }

    public String getSkiModel() {
        return SkiModel;
    }

    public void setSkiModel(String skiModel) {
        this.SkiModel = skiModel;
    }

    public int getSkiSize() {
        return SkiSize;
    }

    public void setSkiSize(int skiSize) {
        this.SkiSize = skiSize;
    }

    public String getBindingBrand() {
        return BindingBrand;
    }

    public void setBindingBrand(String bindingBrand) {
        this.BindingBrand = bindingBrand;
    }

    public String getBindingModel() {
        return BindingModel;
    }

    public void setBindingModel(String bindingModel) {
        this.BindingModel = bindingModel;
    }

    public String getBootBrand() {
        return BootBrand;
    }

    public void setBootBrand(String bootBrand) {
        this.BootBrand = bootBrand;
    }

    public String getBootModel() {
        return BootModel;
    }

    public void setBootModel(String bootModel) {
        this.BootModel = bootModel;
    }

    public int getBootSize() {
        return BootSize;
    }

    public void setBootSize(int bootSize) {
        this.BootSize = bootSize;
    }

    @Override
    public void displayEquipmentDetails() {
        System.out.println("Ski Brand: " + SkiBrand);
        System.out.println("Ski Model: " + SkiModel);
        System.out.println("Ski Size: " + SkiSize);
        System.out.println("Binding Brand: " + BindingBrand);
        System.out.println("Binding Model: " + BindingModel);
        System.out.println("Boot Brand: " + BootBrand);
        System.out.println("Boot Model: " + BootModel);
        System.out.println("Boot Size: " + BootSize);
    }
}