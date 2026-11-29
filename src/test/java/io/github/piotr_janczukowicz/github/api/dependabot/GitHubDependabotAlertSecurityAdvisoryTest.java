package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubDependabotAlertSecurityAdvisoryTest {

    private static GitHubDependabotAlertSecurityAdvisoryBuilder valid() {
        return GitHubDependabotAlertSecurityAdvisoryBuilder.builder(
                DependabotCatalogFixtures.dependabotAlertSecurityAdvisory());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("ghsaId", valid().ghsaId(null)),
                Arguments.of("summary", valid().summary(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("vulnerabilities", valid().vulnerabilities(null)),
                Arguments.of("severity", valid().severity(null)),
                Arguments.of("cwes", valid().cwes(null)),
                Arguments.of("identifiers", valid().identifiers(null)),
                Arguments.of("references", valid().references(null)),
                Arguments.of("publishedAt", valid().publishedAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubDependabotAlertSecurityAdvisoryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenSummaryIsTooLong() {
        final GitHubDependabotAlertSecurityAdvisoryBuilder builder =
                GitHubDependabotAlertSecurityAdvisoryBuilder.builder(
                                DependabotCatalogFixtures.dependabotAlertSecurityAdvisory())
                        .summary("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSummaryHasTheMaximumLength() {
        final GitHubDependabotAlertSecurityAdvisoryBuilder builder =
                GitHubDependabotAlertSecurityAdvisoryBuilder.builder(
                                DependabotCatalogFixtures.dependabotAlertSecurityAdvisory())
                        .summary("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
