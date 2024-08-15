package fr.lille.university.eservices.dal.projectmanagementhelper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;

import static org.assertj.core.api.Assertions.assertThat;

public class UniversalAnswerOnTaskLoadEstimationTest {

    @Test
    @DisplayName("Should estimate '42' as universal answer.")
    void testCase1() throws Exception {
        // Arrange
        TaskLoadEstimationEngine underTest = new UniversalTaskLoadEstimationEngine();

        // Act
        var estimatedLoad = underTest.estimate(Collections.emptyList());

        // Assert
        assertThat(estimatedLoad).isEqualTo(BigDecimal.valueOf(42));
    }
}
