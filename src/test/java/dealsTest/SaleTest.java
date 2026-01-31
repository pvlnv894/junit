package dealsTest;

import deals.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class SaleTest {
    private Deal deal;

    @BeforeEach
    void setUp() {
        String name = "Компьютер";
        int price = 99_990;
        deal = new Sale(name,price);
    }

    @Test
    @DisplayName("Вывод об операции продажи")
    void givenDealName_whenGetComment_thenReturnComment() {
        String result = deal.getComment();

        assertThat(result).isEqualTo("Продажа Компьютер на 99990 руб.");
    }

    @Test
    @DisplayName("Изменение расходов")
    void givenDealPrice_whenGetCreditChange_thenReturnComment() {
        int result = deal.getCreditChange();

        assertThat(result).isEqualTo(0);
    }

    @Test
    @DisplayName("Изменение доходов")
    void givenDealPrice_whenGetDebitChange_thenReturnComment() {
        int result = deal.getDebitChange();

        assertThat(result).isEqualTo(99_990);
    }
}
