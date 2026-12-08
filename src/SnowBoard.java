public class SnowBoard implements Equipment {
    private String SnowBoardBrand;
    private String SnowBoardModel;
    private int SnowBoardSize;
    private String BindingBrand;
    private String BindingModel;

    public SnowBoard(String SnowBoardBrand, String SnowBoardModel, int SnowBoardSize, String BindingBrand, String BindingModel) {
        this.SnowBoardBrand = SnowBoardBrand;
        this.SnowBoardModel = SnowBoardModel;
        this.SnowBoardSize = SnowBoardSize;
        this.BindingBrand = BindingBrand;
        this.BindingModel = BindingModel;
    }

    public String getSnowBoardBrand() {
        return SnowBoardBrand;
    }

    public void setSnowBoardBrand(String snowBoardBrand) {
        this.SnowBoardBrand = snowBoardBrand;
    }

    public String getSnowBoardModel() {
        return SnowBoardModel;
    }

    public void setSnowBoardModel(String snowBoardModel) {
        this.SnowBoardModel = snowBoardModel;
    }

    public int getSnowBoardSize() {
        return SnowBoardSize;
    }

    public void setSnowBoardSize(int snowBoardSize) {
        this.SnowBoardSize = snowBoardSize;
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

    @Override
    public void displayEquipmentDetails() {
        System.out.println("Snowboard Brand: " + SnowBoardBrand);
        System.out.println("Snowboard Model: " + SnowBoardModel);
        System.out.println("Snowboard Size: " + SnowBoardSize);
        System.out.println("Binding Brand: " + BindingBrand);
        System.out.println("Binding Model: " + BindingModel);
    }
}
