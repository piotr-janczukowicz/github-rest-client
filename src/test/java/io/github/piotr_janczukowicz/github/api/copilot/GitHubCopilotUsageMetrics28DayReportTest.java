package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCopilotUsageMetrics28DayReportTest {

    private static GitHubCopilotUsageMetrics28DayReportBuilder valid() {
        return GitHubCopilotUsageMetrics28DayReportBuilder.builder(
                CopilotCatalogFixtures.copilotUsageMetrics28DayReport());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("downloadLinks", valid().downloadLinks(null)),
                Arguments.of("reportStartDay", valid().reportStartDay(null)),
                Arguments.of("reportEndDay", valid().reportEndDay(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCopilotUsageMetrics28DayReportBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
