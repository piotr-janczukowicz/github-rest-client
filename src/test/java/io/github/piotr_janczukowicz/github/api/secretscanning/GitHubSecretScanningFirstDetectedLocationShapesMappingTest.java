package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.JsonDecodeException;
import io.github.piotr_janczukowicz.test.BaseMappingTest;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class GitHubSecretScanningFirstDetectedLocationShapesMappingTest extends BaseMappingTest {

    private static final GitHubSecretScanningLocationActionsLog ACTIONS_LOG =
            new GitHubSecretScanningLocationActionsLog(
                    ".github/workflows/build.yml", 1, 1, 1, 1, null, null, null, null);

    private static final GitHubSecretScanningLocationActionsLog ACTIONS_LOG_WITH_HTML_URL =
            new GitHubSecretScanningLocationActionsLog(
                    ".github/workflows/build.yml",
                    1,
                    1,
                    1,
                    1,
                    null,
                    null,
                    null,
                    "https://github.com/octocat/Hello-World/actions/runs/1");

    @Test
    void decode_shouldReturnActionsLog_whenTheObjectHasEveryActionsLogName() {
        final GitHubSecretScanningFirstDetectedLocation decoded = decode(
                "secret-scanning-location-actions-log-details.json", GitHubSecretScanningFirstDetectedLocation.class);

        assertThat(decoded).isEqualTo(ACTIONS_LOG);
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "secret-scanning-first-detected-location-actions-log-with-html-url.json",
                "secret-scanning-first-detected-location-html-url-then-actions-log.json"
            })
    void decode_shouldReturnActionsLogWithItsHtmlUrl_whenTheObjectHasEveryActionsLogNameAndHtmlUrl(
            final String fixture) {
        final GitHubSecretScanningFirstDetectedLocation decoded =
                decode(fixture, GitHubSecretScanningFirstDetectedLocation.class);

        assertThat(decoded).isEqualTo(ACTIONS_LOG_WITH_HTML_URL);
    }

    @Test
    void decode_shouldReturnTheBranchOfTheFirstKey_whenTheObjectHasTwoKeys() {
        final GitHubSecretScanningFirstDetectedLocation decoded = decode(
                "secret-scanning-first-detected-location-two-keys.json",
                GitHubSecretScanningFirstDetectedLocation.class);

        assertThat(decoded)
                .isEqualTo(new GitHubSecretScanningLocationIssueTitle(
                        "https://api.github.com/repos/octocat/Hello-World/issues/1", null));
    }

    @Test
    void decode_shouldReturnUnknown_whenShapeMatchesNoSubtype() {
        final GitHubSecretScanningFirstDetectedLocation decoded = decode(
                "secret-scanning-first-detected-location-unknown-shape.json",
                GitHubSecretScanningFirstDetectedLocation.class);

        assertThat(decoded)
                .isEqualTo(new GitHubSecretScanningFirstDetectedLocationUnknown(
                        Map.of("some_new_url", "https://example.test/x", "line", 3)));
    }

    @Test
    void decode_shouldReturnUnknown_whenOnlyHtmlUrlPresent() {
        final GitHubSecretScanningFirstDetectedLocation decoded = decode(
                "secret-scanning-first-detected-location-only-html-url.json",
                GitHubSecretScanningFirstDetectedLocation.class);

        assertThat(decoded)
                .isEqualTo(new GitHubSecretScanningFirstDetectedLocationUnknown(
                        Map.of("html_url", "https://github.com/octocat/Hello-World")));
    }

    @Test
    void decode_shouldReturnUnknown_whenActionsLogShapeIsIncomplete() {
        final GitHubSecretScanningFirstDetectedLocation decoded = decode(
                "secret-scanning-first-detected-location-incomplete-actions-log.json",
                GitHubSecretScanningFirstDetectedLocation.class);

        assertThat(decoded)
                .isEqualTo(
                        new GitHubSecretScanningFirstDetectedLocationUnknown(Map.of("path", "a.yml", "start_line", 1)));
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "secret-scanning-first-detected-location-incomplete-commit.json",
                "secret-scanning-first-detected-location-root-array.json"
            })
    void decode_shouldThrow_whenTheObjectFitsNoBranchItPicks(final String fixture) {
        final Throwable thrown = catchThrowable(() -> decode(fixture, GitHubSecretScanningFirstDetectedLocation.class));

        assertThat(thrown).isInstanceOf(JsonDecodeException.class);
    }
}
