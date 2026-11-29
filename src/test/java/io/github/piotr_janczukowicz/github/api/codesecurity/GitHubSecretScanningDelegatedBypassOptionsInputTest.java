package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningDelegatedBypassOptionsInputTest {

    @Test
    void constructor_shouldCopyReviewers_whenSourceChanges() {
        final List<GitHubSecretScanningDelegatedBypassReviewerInput> source =
                new ArrayList<>(List.of(CodeSecurityCatalogFixtures.secretScanningDelegatedBypassReviewerInput()));
        final GitHubSecretScanningDelegatedBypassOptionsInput value =
                GitHubSecretScanningDelegatedBypassOptionsInputBuilder.builder(
                                CodeSecurityCatalogFixtures.secretScanningDelegatedBypassOptionsInput())
                        .reviewers(source)
                        .build();

        source.clear();

        assertThat(value.reviewers())
                .isEqualTo(List.of(CodeSecurityCatalogFixtures.secretScanningDelegatedBypassReviewerInput()));
    }
}
