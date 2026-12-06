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
class GitHubUploadSarifPayloadTest {

    private static GitHubUploadSarifPayloadBuilder valid() {
        return GitHubUploadSarifPayloadBuilder.builder(CodeScanningCatalogFixtures.uploadSarifPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("commitSha", valid().commitSha(null)),
                Arguments.of("ref", valid().ref(null)),
                Arguments.of("sarif", valid().sarif(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubUploadSarifPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenCommitShaIsTooShort() {
        final GitHubUploadSarifPayloadBuilder builder = GitHubUploadSarifPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.uploadSarifPayload())
                .commitSha("000000000000000000000000000000000000000");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCommitShaHasTheMinimumLength() {
        final GitHubUploadSarifPayloadBuilder builder = GitHubUploadSarifPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.uploadSarifPayload())
                .commitSha("0000000000000000000000000000000000000000");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenCommitShaIsTooLong() {
        final GitHubUploadSarifPayloadBuilder builder = GitHubUploadSarifPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.uploadSarifPayload())
                .commitSha("0000000000000000000000000000000000000000" + "x".repeat(25));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCommitShaDoesNotMatchThePattern() {
        final GitHubUploadSarifPayloadBuilder builder = GitHubUploadSarifPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.uploadSarifPayload())
                .commitSha("x".repeat(40));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("commitSha");
    }

    @Test
    void constructor_shouldRefuse_whenRefDoesNotMatchThePattern() {
        final GitHubUploadSarifPayloadBuilder builder = GitHubUploadSarifPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.uploadSarifPayload())
                .ref("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("ref");
    }
}
