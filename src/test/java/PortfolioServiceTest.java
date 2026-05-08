
import model.Security;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import service.PortfolioService;

import static org.junit.jupiter.api.Assertions.*;

public class PortfolioServiceTest {

    double totalAsset = 100000;

    @Test
    @DisplayName("TC_001_Verify_IBM_Buy_Shares")
    public void testIBMShouldBuyShares() {

        System.out.println("========== START TEST CASE ==========");
        System.out.println("Executing TC_001_Verify_IBM_Buy_Shares");

        Security ibm =
                new Security("IBM", 20, 10, 150);

        double shares =
                PortfolioService.calculateShares(
                        ibm,
                        totalAsset);

        System.out.println("Expected Shares = 66.67");
        System.out.println("Actual Shares = " + shares);

        assertEquals(66.67,
                Math.round(shares * 100.0) / 100.0);

        System.out.println("TC_001_Verify_IBM_Buy_Shares PASSED");
        System.out.println("========== END TEST CASE ==========");
    }

    @Test
    @DisplayName("TC_002_Verify_MSFT_No_Action")
    public void testMSFTNoAction() {

        System.out.println("========== START TEST CASE ==========");
        System.out.println("Executing TC_002_Verify_MSFT_No_Action");

        Security msft =
                new Security("MSFT", 20, 20, 90);

        double shares =
                PortfolioService.calculateShares(
                        msft,
                        totalAsset);

        System.out.println("Expected Shares = 0");
        System.out.println("Actual Shares = " + shares);

        assertEquals(0,
                Math.round(shares * 100.0) / 100.0);

        System.out.println("TC_002_Verify_MSFT_No_Action PASSED");
        System.out.println("========== END TEST CASE ==========");
    }

    @Test
    @DisplayName("TC_003_Verify_ORCL_Sell_Shares")
    public void testORCLShouldSellShares() {

        System.out.println("========== START TEST CASE ==========");
        System.out.println("Executing TC_003_Verify_ORCL_Sell_Shares");

        Security orcl =
                new Security("ORCL", 20, 30, 220);

        double shares =
                PortfolioService.calculateShares(
                        orcl,
                        totalAsset);

        System.out.println("Expected Shares = -45.45");
        System.out.println("Actual Shares = " + shares);

        assertEquals(-45.45,
                Math.round(shares * 100.0) / 100.0);

        System.out.println("TC_003_Verify_ORCL_Sell_Shares PASSED");
        System.out.println("========== END TEST CASE ==========");
    }

    @Test
    @DisplayName("TC_004_Verify_AAPL_No_Action")
    public void testAAPLNoAction() {

        System.out.println("========== START TEST CASE ==========");
        System.out.println("Executing TC_004_Verify_AAPL_No_Action");

        Security aapl =
                new Security("AAPL", 20, 20, 450);

        double shares =
                PortfolioService.calculateShares(
                        aapl,
                        totalAsset);

        System.out.println("Expected Shares = 0");
        System.out.println("Actual Shares = " + shares);

        assertEquals(0,
                Math.round(shares * 100.0) / 100.0);

        System.out.println("TC_004_Verify_AAPL_No_Action PASSED");
        System.out.println("========== END TEST CASE ==========");
    }

    @Test
    @DisplayName("TC_005_Verify_HD_No_Action")
    public void testHDNoAction() {

        System.out.println("========== START TEST CASE ==========");
        System.out.println("Executing TC_005_Verify_HD_No_Action");

        Security hd =
                new Security("HD", 20, 20, 70);

        double shares =
                PortfolioService.calculateShares(
                        hd,
                        totalAsset);

        System.out.println("Expected Shares = 0");
        System.out.println("Actual Shares = " + shares);

        assertEquals(0,
                Math.round(shares * 100.0) / 100.0);

        System.out.println("TC_005_Verify_HD_No_Action PASSED");
        System.out.println("========== END TEST CASE ==========");
    }

    @Test
    @DisplayName("TC_006_Verify_Invalid_Unit_Price")
    public void testInvalidPrice() {

        System.out.println("========== START TEST CASE ==========");
        System.out.println("Executing TC_006_Verify_Invalid_Unit_Price");

        Security invalid =
                new Security("IBM", 20, 10, 0);

        Exception exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> PortfolioService.calculateShares(
                                invalid,
                                totalAsset));

        System.out.println("Expected Exception = Unit price must be greater than zero");
        System.out.println("Actual Exception = " + exception.getMessage());

        assertEquals(
                "Unit price must be greater than zero",
                exception.getMessage());

        System.out.println("TC_006_Verify_Invalid_Unit_Price PASSED");
        System.out.println("========== END TEST CASE ==========");
    }
}
