package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubTriggerVersionUpdatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPackageEcosystemIsNull() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .packageEcosystem(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("packageEcosystem");
    }

    @Test
    void constructor_shouldRefuse_whenPackageEcosystemIsTooShort() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .packageEcosystem("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPackageEcosystemHasTheMinimumLength() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .packageEcosystem("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPackageEcosystemIsTooLong() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .packageEcosystem("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPackageEcosystemHasTheMaximumLength() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .packageEcosystem("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenDirectoryIsNull() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .directory(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("directory");
    }

    @Test
    void constructor_shouldRefuse_whenDirectoryIsTooShort() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .directory("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDirectoryHasTheMinimumLength() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .directory("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDirectoryIsTooLong() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .directory("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDirectoryHasTheMaximumLength() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .directory("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTargetBranchIsTooShort() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .targetBranch("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTargetBranchHasTheMinimumLength() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .targetBranch("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTargetBranchIsTooLong() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .targetBranch("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTargetBranchHasTheMaximumLength() {
        final GitHubTriggerVersionUpdatePayloadBuilder builder = GitHubTriggerVersionUpdatePayloadBuilder.builder(
                        DependabotCatalogFixtures.triggerVersionUpdatePayload())
                .targetBranch("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
