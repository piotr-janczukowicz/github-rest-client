package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateArtifactDeploymentRecordPayloadTest {

    private static GitHubCreateArtifactDeploymentRecordPayloadBuilder valid() {
        return GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("digest", valid().digest(null)),
                Arguments.of("status", valid().status(null)),
                Arguments.of("logicalEnvironment", valid().logicalEnvironment(null)),
                Arguments.of("deploymentName", valid().deploymentName(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .name("x".repeat(257));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .name("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDigestIsTooShort() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .digest("sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDigestHasTheExactLength() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .digest("sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDigestIsTooLong() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .digest("sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaax");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenDigestDoesNotMatchThePattern() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .digest("x".repeat(71));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("digest");
    }

    @Test
    void constructor_shouldRefuse_whenVersionIsTooShort() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .version("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenVersionHasTheMinimumLength() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .version("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenVersionIsTooLong() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .version("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenVersionHasTheMaximumLength() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .version("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenLogicalEnvironmentIsTooShort() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .logicalEnvironment("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLogicalEnvironmentHasTheMinimumLength() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .logicalEnvironment("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenLogicalEnvironmentIsTooLong() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .logicalEnvironment("x".repeat(129));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLogicalEnvironmentHasTheMaximumLength() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .logicalEnvironment("x".repeat(128));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPhysicalEnvironmentIsTooLong() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .physicalEnvironment("x".repeat(129));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPhysicalEnvironmentHasTheMaximumLength() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .physicalEnvironment("x".repeat(128));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenClusterIsTooLong() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .cluster("x".repeat(129));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenClusterHasTheMaximumLength() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .cluster("x".repeat(128));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDeploymentNameIsTooLong() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .deploymentName("x".repeat(257));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDeploymentNameHasTheMaximumLength() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .deploymentName("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTagsHasTooManyEntries() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .tags(Map.ofEntries(
                                Map.entry("key-0", "value-0"),
                                Map.entry("key-1", "value-1"),
                                Map.entry("key-2", "value-2"),
                                Map.entry("key-3", "value-3"),
                                Map.entry("key-4", "value-4"),
                                Map.entry("key-5", "value-5")));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveTagsNull_whenTagsIsNull() {
        final GitHubCreateArtifactDeploymentRecordPayload value =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .tags(null)
                        .build();

        assertThat(value.tags()).isNull();
    }

    @Test
    void constructor_shouldCopyTags_whenSourceChanges() {
        final Map<String, String> source = new HashMap<>(Map.of("key", "item"));
        final GitHubCreateArtifactDeploymentRecordPayload value =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .tags(source)
                        .build();

        source.clear();

        assertThat(value.tags()).isEqualTo(Map.of("key", "item"));
    }

    @Test
    void constructor_shouldLeaveRuntimeRisksNull_whenRuntimeRisksIsNull() {
        final GitHubCreateArtifactDeploymentRecordPayload value =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .runtimeRisks(null)
                        .build();

        assertThat(value.runtimeRisks()).isNull();
    }

    @Test
    void constructor_shouldCopyRuntimeRisks_whenSourceChanges() {
        final List<GitHubArtifactRuntimeRisk> source =
                new ArrayList<>(List.of(GitHubArtifactRuntimeRisk.CRITICAL_RESOURCE));
        final GitHubCreateArtifactDeploymentRecordPayload value =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .runtimeRisks(source)
                        .build();

        source.clear();

        assertThat(value.runtimeRisks()).isEqualTo(List.of(GitHubArtifactRuntimeRisk.CRITICAL_RESOURCE));
    }

    @Test
    void constructor_shouldRefuse_whenGithubRepositoryIsTooShort() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .githubRepository("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenGithubRepositoryHasTheMinimumLength() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .githubRepository("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenGithubRepositoryIsTooLong() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .githubRepository("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenGithubRepositoryHasTheMaximumLength() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .githubRepository("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenGithubRepositoryDoesNotMatchThePattern() {
        final GitHubCreateArtifactDeploymentRecordPayloadBuilder builder =
                GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload())
                        .githubRepository("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("githubRepository");
    }
}
