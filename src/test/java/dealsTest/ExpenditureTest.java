package dealsTest;

import deals.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class ExpenditureTest {
    private Deal deal;

    @BeforeEach
    void setUp() {
        String name = "Телефон";
        int price = 71_999;
        deal = new Expenditure(name,price);
    }

    @Test
    @DisplayName("Вывод об операции продажи")
    void givenDealName_whenGetComment_thenReturnComment() {
        String result = deal.getComment();

        assertThat(result).isEqualTo("Покупка Телефон на 71999 руб.");
    }

    @Test
    @DisplayName("Изменение расходов")
    void givenDealPrice_whenGetCreditChange_thenReturnComment() {
        int result = deal.getCreditChange();

        assertThat(result).isEqualTo(71_999);
    }

    @Test
    @DisplayName("Изменение доходов")
    void givenDealPrice_whenGetDebitChange_thenReturnComment() {
        int result = deal.getDebitChange();

        assertThat(result).isEqualTo(0);
    }
}
