package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubRunnerApplicationTest {

    private static GitHubRunnerApplicationBuilder valid() {
        return GitHubRunnerApplicationBuilder.builder(ActionsCatalogFixtures.runnerApplication());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("os", valid().os(null)),
                Arguments.of("architecture", valid().architecture(null)),
                Arguments.of("downloadUrl", valid().downloadUrl(null)),
                Arguments.of("filename", valid().filename(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubRunnerApplicationBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenTempDownloadTokenIsACredential() {
        final GitHubRunnerApplication value = GitHubRunnerApplicationBuilder.builder(
                        ActionsCatalogFixtures.runnerApplication())
                .tempDownloadToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("tempDownloadToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.tempDownloadToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
