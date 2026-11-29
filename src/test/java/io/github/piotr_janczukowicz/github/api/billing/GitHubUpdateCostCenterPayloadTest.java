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
class GitHubUpdateCostCenterPayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubUpdateCostCenterPayloadBuilder builder = GitHubUpdateCostCenterPayloadBuilder.builder(
                        BillingCatalogFixtures.updateCostCenterPayload())
                .name(null)
                .aiCreditPoolEnabled(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of name or aiCreditPoolEnabled is required");
    }

    private static GitHubUpdateCostCenterPayloadBuilder valid() {
        return GitHubUpdateCostCenterPayloadBuilder.builder(BillingCatalogFixtures.updateCostCenterPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of("only name is given", valid().name("item").aiCreditPoolEnabled(null)),
                Arguments.of(
                        "only ai credit pool enabled is given",
                        valid().name(null).aiCreditPoolEnabled(true)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubUpdateCostCenterPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
