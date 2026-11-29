package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubRepositoryRuleParamsCodeScanningToolTest {

    private static GitHubRepositoryRuleParamsCodeScanningToolBuilder valid() {
        return GitHubRepositoryRuleParamsCodeScanningToolBuilder.builder(
                CommonCatalogFixtures.repositoryRuleParamsCodeScanningTool());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("alertsThreshold", valid().alertsThreshold(null)),
                Arguments.of("securityAlertsThreshold", valid().securityAlertsThreshold(null)),
                Arguments.of("tool", valid().tool(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubRepositoryRuleParamsCodeScanningToolBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
