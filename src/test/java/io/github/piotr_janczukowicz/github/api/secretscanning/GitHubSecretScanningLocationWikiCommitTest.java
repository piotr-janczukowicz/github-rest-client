package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubSecretScanningLocationWikiCommitTest {

    private static GitHubSecretScanningLocationWikiCommitBuilder valid() {
        return GitHubSecretScanningLocationWikiCommitBuilder.builder(
                SecretScanningCatalogFixtures.secretScanningLocationWikiCommit());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("path", valid().path(null)),
                Arguments.of("blobSha", valid().blobSha(null)),
                Arguments.of("pageUrl", valid().pageUrl(null)),
                Arguments.of("commitSha", valid().commitSha(null)),
                Arguments.of("commitUrl", valid().commitUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubSecretScanningLocationWikiCommitBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
