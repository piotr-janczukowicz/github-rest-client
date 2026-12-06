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
class GitHubClusterDeploymentRecordItemTest {

    private static GitHubClusterDeploymentRecordItemBuilder valid() {
        return GitHubClusterDeploymentRecordItemBuilder.builder(
                OrganizationsCatalogFixtures.clusterDeploymentRecordItem());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("digest", valid().digest(null)),
                Arguments.of("deploymentName", valid().deploymentName(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubClusterDeploymentRecordItemBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .name("x".repeat(257));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .name("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDigestIsTooShort() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .digest("sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDigestHasTheExactLength() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .digest("sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDigestIsTooLong() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .digest("sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaax");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenDigestDoesNotMatchThePattern() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .digest("x".repeat(71));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("digest");
    }

    @Test
    void constructor_shouldRefuse_whenVersionIsTooLong() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .version("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenVersionHasTheMaximumLength() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .version("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDeploymentNameIsTooShort() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .deploymentName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDeploymentNameHasTheMinimumLength() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .deploymentName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDeploymentNameIsTooLong() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .deploymentName("x".repeat(257));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDeploymentNameHasTheMaximumLength() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .deploymentName("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenGithubRepositoryIsTooLong() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .githubRepository("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenGithubRepositoryHasTheMaximumLength() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .githubRepository("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenGithubRepositoryDoesNotMatchThePattern() {
        final GitHubClusterDeploymentRecordItemBuilder builder = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .githubRepository("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("githubRepository");
    }

    @Test
    void constructor_shouldCopyTags_whenSourceChanges() {
        final Map<String, String> source = new HashMap<>(Map.of("key", "item"));
        final GitHubClusterDeploymentRecordItem value = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .tags(source)
                .build();

        source.clear();

        assertThat(value.tags()).isEqualTo(Map.of("key", "item"));
    }

    @Test
    void constructor_shouldLeaveRuntimeRisksNull_whenRuntimeRisksIsNull() {
        final GitHubClusterDeploymentRecordItem value = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .runtimeRisks(null)
                .build();

        assertThat(value.runtimeRisks()).isNull();
    }

    @Test
    void constructor_shouldCopyRuntimeRisks_whenSourceChanges() {
        final List<GitHubArtifactRuntimeRisk> source =
                new ArrayList<>(List.of(GitHubArtifactRuntimeRisk.CRITICAL_RESOURCE));
        final GitHubClusterDeploymentRecordItem value = GitHubClusterDeploymentRecordItemBuilder.builder(
                        OrganizationsCatalogFixtures.clusterDeploymentRecordItem())
                .runtimeRisks(source)
                .build();

        source.clear();

        assertThat(value.runtimeRisks()).isEqualTo(List.of(GitHubArtifactRuntimeRisk.CRITICAL_RESOURCE));
    }
}
