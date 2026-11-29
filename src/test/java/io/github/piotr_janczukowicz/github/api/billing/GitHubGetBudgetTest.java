package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubGetBudgetTest {

    private static GitHubGetBudgetBuilder valid() {
        return GitHubGetBudgetBuilder.builder(BillingCatalogFixtures.getBudget());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("id", valid().id(null)),
                Arguments.of("budgetScope", valid().budgetScope(null)),
                Arguments.of("budgetEntityName", valid().budgetEntityName(null)),
                Arguments.of("budgetProductSku", valid().budgetProductSku(null)),
                Arguments.of("budgetType", valid().budgetType(null)),
                Arguments.of("budgetAlerting", valid().budgetAlerting(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubGetBudgetBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
