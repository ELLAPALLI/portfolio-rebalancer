
package service;

import model.Security;

import java.util.logging.Logger;

public class PortfolioService {

    private static final Logger logger =
            Logger.getLogger(PortfolioService.class.getName());

    public static double calculateShares(Security security,
                                         double totalAsset) {

        logger.info("------------------------------------------------");
        logger.info("Calculating shares for: "
                + security.getName());

        if (security.getUnitPrice() <= 0) {

            logger.severe("Invalid Unit Price");

            throw new IllegalArgumentException(
                    "Unit price must be greater than zero");
        }

        double currentValue =
                (security.getCurrentPercent() / 100)
                        * totalAsset;

        logger.info("Current Value = " + currentValue);

        double targetValue =
                (security.getTargetPercent() / 100)
                        * totalAsset;

        logger.info("Target Value = " + targetValue);

        double difference =
                targetValue - currentValue;

        logger.info("Difference = " + difference);

        double shares =
                difference / security.getUnitPrice();

        logger.info("Calculated Shares = " + shares);
        logger.info("------------------------------------------------");

        return shares;
    }
}
