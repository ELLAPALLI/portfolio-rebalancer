
package model;

public class Security {

    private String name;
    private double targetPercent;
    private double currentPercent;
    private double unitPrice;

    public Security(String name,
                    double targetPercent,
                    double currentPercent,
                    double unitPrice) {

        this.name = name;
        this.targetPercent = targetPercent;
        this.currentPercent = currentPercent;
        this.unitPrice = unitPrice;
    }

    public String getName() {
        return name;
    }

    public double getTargetPercent() {
        return targetPercent;
    }

    public double getCurrentPercent() {
        return currentPercent;
    }

    public double getUnitPrice() {
        return unitPrice;
    }
}
