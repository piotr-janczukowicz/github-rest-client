package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateBudgetPayloadTest {

    private static GitHubCreateBudgetPayloadBuilder valid() {
        return GitHubCreateBudgetPayloadBuilder.builder(BillingCatalogFixtures.createBudgetPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("budgetAlerting", valid().budgetAlerting(null)),
                Arguments.of("budgetScope", valid().budgetScope(null)),
                Arguments.of("budgetType", valid().budgetType(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateBudgetPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenUserIsMissingAndBudgetScopeIsUser() {
        final GitHubCreateBudgetPayloadBuilder builder = GitHubCreateBudgetPayloadBuilder.builder(
                        BillingCatalogFixtures.createBudgetPayload())
                .budgetScope(GitHubCreateBudgetPayloadBudgetScope.USER)
                .user(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("user is required when budgetScope is user");
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "user is given and budget scope is user",
                        valid().budgetScope(GitHubCreateBudgetPayloadBudgetScope.USER)
                                .user("item")),
                Arguments.of(
                        "user is missing and budget scope is another value",
                        valid().budgetScope(GitHubCreateBudgetPayloadBudgetScope.ENTERPRISE)
                                .user(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreateBudgetPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
