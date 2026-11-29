package io.github.piotr_janczukowicz.github.api.codequality;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCodeQualitySetupUpdateMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutRunnerLabel_whenItIsNull() {
        final GitHubCodeQualitySetupUpdate value = GitHubCodeQualitySetupUpdateBuilder.builder(
                        CodeQualityCatalogFixtures.codeQualitySetupUpdate())
                .runnerLabel(null)
                .build();
        final JsonNode expected = tree("code-quality-setup-update-runner-label-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenRunnerLabelIsAbsent() {
        final GitHubCodeQualitySetupUpdate decoded =
                decode("code-quality-setup-update-runner-label-absent.json", GitHubCodeQualitySetupUpdate.class);

        assertThat(decoded.runnerLabel()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenRunnerLabelIsOfNull() {
        final GitHubCodeQualitySetupUpdate value = GitHubCodeQualitySetupUpdateBuilder.builder(
                        CodeQualityCatalogFixtures.codeQualitySetupUpdate())
                .runnerLabel(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("code-quality-setup-update-runner-label-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenRunnerLabelIsJsonNull() {
        final GitHubCodeQualitySetupUpdate decoded =
                decode("code-quality-setup-update-runner-label-null.json", GitHubCodeQualitySetupUpdate.class);

        assertThat(decoded.runnerLabel()).isEqualTo(OptionalNull.ofNull());
    }
}
