package io.github.piotr_janczukowicz.github.api.codequality;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeQualityCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCodeQualityFindingIsCopied() {
        final GitHubCodeQualityFinding fixture = CodeQualityCatalogFixtures.codeQualityFinding();

        assertThat(GitHubCodeQualityFindingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeQualityFindingLocationIsCopied() {
        final GitHubCodeQualityFindingLocation fixture = CodeQualityCatalogFixtures.codeQualityFindingLocation();

        assertThat(GitHubCodeQualityFindingLocationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeQualityFindingMessageIsCopied() {
        final GitHubCodeQualityFindingMessage fixture = CodeQualityCatalogFixtures.codeQualityFindingMessage();

        assertThat(GitHubCodeQualityFindingMessageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeQualityFindingRuleIsCopied() {
        final GitHubCodeQualityFindingRule fixture = CodeQualityCatalogFixtures.codeQualityFindingRule();

        assertThat(GitHubCodeQualityFindingRuleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeQualitySetupIsCopied() {
        final GitHubCodeQualitySetup fixture = CodeQualityCatalogFixtures.codeQualitySetup();

        assertThat(GitHubCodeQualitySetupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeQualitySetupUpdateIsCopied() {
        final GitHubCodeQualitySetupUpdate fixture = CodeQualityCatalogFixtures.codeQualitySetupUpdate();

        assertThat(GitHubCodeQualitySetupUpdateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeQualitySetupUpdateResponseIsCopied() {
        final GitHubCodeQualitySetupUpdateResponse fixture =
                CodeQualityCatalogFixtures.codeQualitySetupUpdateResponse();

        assertThat(GitHubCodeQualitySetupUpdateResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListFindingsForRepoFilterIsCopied() {
        final GitHubListFindingsForRepoFilter fixture = CodeQualityCatalogFixtures.listFindingsForRepoFilter();

        assertThat(GitHubListFindingsForRepoFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
