package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownTest {

    private static GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder valid() {
        return GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder.builder(
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("state", valid().state(null)),
                Arguments.of("kind", valid().kind(null)),
                Arguments.of("type", valid().type(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
