package io.github.piotr_janczukowicz.github.api.codequality;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeQualityCatalogFixturesTest {

    @Test
    void codeQualityFinding_shouldEqualItsBuilderCopy() {
        final GitHubCodeQualityFinding fixture = CodeQualityCatalogFixtures.codeQualityFinding();

        assertThat(GitHubCodeQualityFindingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeQualityFindingLocation_shouldEqualItsBuilderCopy() {
        final GitHubCodeQualityFindingLocation fixture = CodeQualityCatalogFixtures.codeQualityFindingLocation();

        assertThat(GitHubCodeQualityFindingLocationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeQualityFindingMessage_shouldEqualItsBuilderCopy() {
        final GitHubCodeQualityFindingMessage fixture = CodeQualityCatalogFixtures.codeQualityFindingMessage();

        assertThat(GitHubCodeQualityFindingMessageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeQualityFindingRule_shouldEqualItsBuilderCopy() {
        final GitHubCodeQualityFindingRule fixture = CodeQualityCatalogFixtures.codeQualityFindingRule();

        assertThat(GitHubCodeQualityFindingRuleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeQualitySetup_shouldEqualItsBuilderCopy() {
        final GitHubCodeQualitySetup fixture = CodeQualityCatalogFixtures.codeQualitySetup();

        assertThat(GitHubCodeQualitySetupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeQualitySetupUpdate_shouldEqualItsBuilderCopy() {
        final GitHubCodeQualitySetupUpdate fixture = CodeQualityCatalogFixtures.codeQualitySetupUpdate();

        assertThat(GitHubCodeQualitySetupUpdateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeQualitySetupUpdateResponse_shouldEqualItsBuilderCopy() {
        final GitHubCodeQualitySetupUpdateResponse fixture =
                CodeQualityCatalogFixtures.codeQualitySetupUpdateResponse();

        assertThat(GitHubCodeQualitySetupUpdateResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listFindingsForRepoFilter_shouldEqualItsBuilderCopy() {
        final GitHubListFindingsForRepoFilter fixture = CodeQualityCatalogFixtures.listFindingsForRepoFilter();

        assertThat(GitHubListFindingsForRepoFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
