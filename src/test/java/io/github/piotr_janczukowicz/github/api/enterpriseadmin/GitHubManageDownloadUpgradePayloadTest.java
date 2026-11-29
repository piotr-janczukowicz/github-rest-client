package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubManageDownloadUpgradePayloadTest {

    @Test
    void constructor_shouldCopyUuids_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubManageDownloadUpgradePayload value = GitHubManageDownloadUpgradePayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload())
                .uuids(source)
                .build();

        source.clear();

        assertThat(value.uuids()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenMaxParallelIsBelowTheMinimum() {
        final GitHubManageDownloadUpgradePayloadBuilder builder = GitHubManageDownloadUpgradePayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload())
                .maxParallel(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxParallelIsTheMinimum() {
        final GitHubManageDownloadUpgradePayloadBuilder builder = GitHubManageDownloadUpgradePayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload())
                .maxParallel(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMaxAttemptsIsBelowTheMinimum() {
        final GitHubManageDownloadUpgradePayloadBuilder builder = GitHubManageDownloadUpgradePayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload())
                .maxAttempts(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxAttemptsIsTheMinimum() {
        final GitHubManageDownloadUpgradePayloadBuilder builder = GitHubManageDownloadUpgradePayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload())
                .maxAttempts(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMaxAttemptsIsAboveTheMaximum() {
        final GitHubManageDownloadUpgradePayloadBuilder builder = GitHubManageDownloadUpgradePayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload())
                .maxAttempts(6);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxAttemptsIsTheMaximum() {
        final GitHubManageDownloadUpgradePayloadBuilder builder = GitHubManageDownloadUpgradePayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload())
                .maxAttempts(5);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
