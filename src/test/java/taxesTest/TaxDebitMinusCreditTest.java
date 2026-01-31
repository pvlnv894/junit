package taxesTest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import taxes.TaxDebitMinusCredit;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class TaxDebitMinusCreditTest {
    private TaxDebitMinusCredit taxDebitMinusCredit;

    @BeforeEach
    void setUp () {
        taxDebitMinusCredit = new TaxDebitMinusCredit();
    }

    @ParameterizedTest(name = "Доход: {0}; Расход: {1}; Налог: {2}")
    @CsvSource({
            "1000, 0, 150",
            "0, 18700, 0",
            "19800, 6700, 1965",
            "0, 0, 0",
    })
    @DisplayName("Рассчет по УСН Доходы - Расходы")
    void calcTaxFor_VariousDebitCredit_ReturnCorrectTax(int debit, int credit, int tax) {
        int result = taxDebitMinusCredit.calcTaxFor(debit, credit);

        assertThat(result).isEqualTo(tax);
    }
}
