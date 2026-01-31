package taxesTest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import taxes.TaxDebit;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class TaxDebitTest {
    private TaxDebit taxDebit;

    @BeforeEach
    void setUp() {
        taxDebit = new TaxDebit();
    }

    @ParameterizedTest(name = "Доход: {0}; Расход: {1}; Налог: {2}")
    @CsvSource({
            "1000, 0, 60",
            "0, 20000, 0",
            "18628, 20000, 1117",
            "0, 0, 0"
    })
    @DisplayName("Рассчет по УСН Доходы")
    void calcTaxFor_VariousDebitCredit_ReturnCorrectTax(int debit, int credit, int tax) {
        int result = taxDebit.calcTaxFor(debit, credit);

        assertThat(result).isEqualTo(tax);
    }
}
