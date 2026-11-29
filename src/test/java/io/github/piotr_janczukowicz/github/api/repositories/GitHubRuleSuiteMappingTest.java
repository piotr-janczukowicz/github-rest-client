package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuite;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;

class GitHubRuleSuiteMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldLeaveTheDetailsNull_whenARuleEvaluationHasNullDetails() {
        final GitHubRuleSuite suite = decode("rule-suite-null-details.json", GitHubRuleSuite.class);

        assertThat(suite.ruleEvaluations())
                .singleElement()
                .satisfies(evaluation -> assertThat(evaluation.details()).isNull());
    }
}
