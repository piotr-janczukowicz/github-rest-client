package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateArtifactStorageRecordPayloadTest {

    private static GitHubCreateArtifactStorageRecordPayloadBuilder valid() {
        return GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("digest", valid().digest(null)),
                Arguments.of("registryUrl", valid().registryUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateArtifactStorageRecordPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .name("x".repeat(257));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .name("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDigestIsTooShort() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .digest("sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDigestHasTheExactLength() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .digest("sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDigestIsTooLong() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .digest("sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaax");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenDigestDoesNotMatchThePattern() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .digest("x".repeat(71));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("digest");
    }

    @Test
    void constructor_shouldRefuse_whenVersionIsTooShort() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .version("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenVersionHasTheMinimumLength() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .version("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenVersionIsTooLong() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .version("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenVersionHasTheMaximumLength() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .version("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenArtifactUrlIsTooLong() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .artifactUrl("https://" + "x".repeat(145));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenArtifactUrlHasTheMaximumLength() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .artifactUrl("https://" + "x".repeat(144));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenArtifactUrlDoesNotMatchThePattern() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .artifactUrl("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("artifactUrl");
    }

    @Test
    void constructor_shouldRefuse_whenPathIsTooLong() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .path("x".repeat(513));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPathHasTheMaximumLength() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .path("x".repeat(512));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRegistryUrlIsTooShort() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .registryUrl("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenRegistryUrlIsTooLong() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .registryUrl("https://" + "x".repeat(249));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRegistryUrlHasTheMaximumLength() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .registryUrl("https://" + "x".repeat(248));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRegistryUrlDoesNotMatchThePattern() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .registryUrl("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("registryUrl");
    }

    @Test
    void constructor_shouldRefuse_whenRepositoryIsTooLong() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .repository("x".repeat(129));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRepositoryHasTheMaximumLength() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .repository("x".repeat(128));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenGithubRepositoryIsTooShort() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .githubRepository("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenGithubRepositoryHasTheMinimumLength() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .githubRepository("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenGithubRepositoryIsTooLong() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .githubRepository("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenGithubRepositoryHasTheMaximumLength() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .githubRepository("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenGithubRepositoryDoesNotMatchThePattern() {
        final GitHubCreateArtifactStorageRecordPayloadBuilder builder =
                GitHubCreateArtifactStorageRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload())
                        .githubRepository("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("githubRepository");
    }
}
