
package runner;

import model.Security;
import service.PortfolioService;

import java.io.FileInputStream;
import java.util.Properties;

public class PortfolioRunner {

    public static void main(String[] args) throws Exception {

        Properties properties = new Properties();

        properties.load(new FileInputStream(
                "src/main/resources/testdata.properties"));

        double totalAsset =
                Double.parseDouble(
                        properties.getProperty("totalAsset"));

        Security[] securities = {

                new Security("IBM", 20, 10, 150),
                new Security("MSFT", 20, 20, 90),
                new Security("ORCL", 20, 30, 220),
                new Security("AAPL", 20, 20, 450),
                new Security("HD", 20, 20, 70)
        };

        for (Security security : securities) {

            double shares =
                    PortfolioService.calculateShares(
                            security,
                            totalAsset);

            System.out.println(
                    security.getName()
                            + " Shares = "
                            + shares);
        }
    }
}
