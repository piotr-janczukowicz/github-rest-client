package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningDelegatedBypassOptionsTest {

    @Test
    void constructor_shouldCopyReviewers_whenSourceChanges() {
        final List<GitHubSecretScanningDelegatedBypassReviewer> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.secretScanningDelegatedBypassReviewer()));
        final GitHubSecretScanningDelegatedBypassOptions value =
                GitHubSecretScanningDelegatedBypassOptionsBuilder.builder(
                                CommonCatalogFixtures.secretScanningDelegatedBypassOptions())
                        .reviewers(source)
                        .build();

        source.clear();

        assertThat(value.reviewers()).isEqualTo(List.of(CommonCatalogFixtures.secretScanningDelegatedBypassReviewer()));
    }
}
