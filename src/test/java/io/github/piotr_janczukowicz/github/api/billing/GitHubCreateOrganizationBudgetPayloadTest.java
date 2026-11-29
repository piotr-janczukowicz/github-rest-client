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
class GitHubCreateOrganizationBudgetPayloadTest {

    @Test
    void constructor_shouldRefuse_whenUserIsMissingAndBudgetScopeIsUser() {
        final GitHubCreateOrganizationBudgetPayloadBuilder builder =
                GitHubCreateOrganizationBudgetPayloadBuilder.builder(
                                BillingCatalogFixtures.createOrganizationBudgetPayload())
                        .budgetScope(GitHubCreateOrganizationBudgetBudgetScope.USER)
                        .user(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("user is required when budgetScope is user");
    }

    private static GitHubCreateOrganizationBudgetPayloadBuilder valid() {
        return GitHubCreateOrganizationBudgetPayloadBuilder.builder(
                BillingCatalogFixtures.createOrganizationBudgetPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "user is given and budget scope is user",
                        valid().budgetScope(GitHubCreateOrganizationBudgetBudgetScope.USER)
                                .user("item")),
                Arguments.of(
                        "user is missing and budget scope is another value",
                        valid().budgetScope(GitHubCreateOrganizationBudgetBudgetScope.ORGANIZATION)
                                .user(null)),
                Arguments.of(
                        "user is missing and budget scope is null",
                        valid().budgetScope(null).user(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreateOrganizationBudgetPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
