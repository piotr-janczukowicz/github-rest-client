package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodeScanningDefaultSetupUpdateTest {

    @Test
    void constructor_shouldCopyLanguages_whenSourceChanges() {
        final List<GitHubCodeScanningDefaultSetupUpdateLanguage> source =
                new ArrayList<>(List.of(GitHubCodeScanningDefaultSetupUpdateLanguage.ACTIONS));
        final GitHubCodeScanningDefaultSetupUpdate value = GitHubCodeScanningDefaultSetupUpdateBuilder.builder(
                        CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate())
                .languages(source)
                .build();

        source.clear();

        assertThat(value.languages()).isEqualTo(List.of(GitHubCodeScanningDefaultSetupUpdateLanguage.ACTIONS));
    }
}
