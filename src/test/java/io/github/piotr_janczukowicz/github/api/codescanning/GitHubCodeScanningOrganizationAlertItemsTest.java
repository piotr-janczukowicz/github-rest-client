package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCodeScanningOrganizationAlertItemsTest {

    private static GitHubCodeScanningOrganizationAlertItemsBuilder valid() {
        return GitHubCodeScanningOrganizationAlertItemsBuilder.builder(
                CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("instancesUrl", valid().instancesUrl(null)),
                Arguments.of("rule", valid().rule(null)),
                Arguments.of("tool", valid().tool(null)),
                Arguments.of("mostRecentInstance", valid().mostRecentInstance(null)),
                Arguments.of("repository", valid().repository(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCodeScanningOrganizationAlertItemsBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenDismissedCommentIsTooLong() {
        final GitHubCodeScanningOrganizationAlertItemsBuilder builder =
                GitHubCodeScanningOrganizationAlertItemsBuilder.builder(
                                CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems())
                        .dismissedComment("x".repeat(281));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDismissedCommentHasTheMaximumLength() {
        final GitHubCodeScanningOrganizationAlertItemsBuilder builder =
                GitHubCodeScanningOrganizationAlertItemsBuilder.builder(
                                CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems())
                        .dismissedComment("x".repeat(280));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
