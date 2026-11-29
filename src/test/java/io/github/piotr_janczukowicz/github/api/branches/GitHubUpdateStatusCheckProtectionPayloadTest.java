package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateStatusCheckProtectionPayloadTest {

    @Test
    void constructor_shouldCopyContexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateStatusCheckProtectionPayload value = GitHubUpdateStatusCheckProtectionPayloadBuilder.builder(
                        BranchesCatalogFixtures.updateStatusCheckProtectionPayload())
                .contexts(source)
                .build();

        source.clear();

        assertThat(value.contexts()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyChecks_whenSourceChanges() {
        final List<GitHubUpdateBranchProtectionRequiredStatusCheck> source =
                new ArrayList<>(List.of(BranchesCatalogFixtures.updateBranchProtectionRequiredStatusCheck()));
        final GitHubUpdateStatusCheckProtectionPayload value = GitHubUpdateStatusCheckProtectionPayloadBuilder.builder(
                        BranchesCatalogFixtures.updateStatusCheckProtectionPayload())
                .checks(source)
                .build();

        source.clear();

        assertThat(value.checks())
                .isEqualTo(List.of(BranchesCatalogFixtures.updateBranchProtectionRequiredStatusCheck()));
    }
}
