package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteEvaluation;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteMetadataUnknown;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuitePullRequest;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteRequiredStatusChecks;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class GitHubRuleSuiteEvaluationMappingTest extends GitHubMappingTest {

    private static final String COMMON = "/io/github/piotr_janczukowicz/github/api/common/";

    @Test
    void decode_shouldPickThePullRequestBranch_whenTheRuleTypeIsPullRequest() {
        final GitHubRuleSuiteEvaluation decoded =
                decode(COMMON + "rule-suite-evaluation-as-pull-request.json", GitHubRuleSuiteEvaluation.class);

        assertThat(decoded.metadata()).isInstanceOf(GitHubRuleSuitePullRequest.class);
        assertThat(treeOf(decoded)).isEqualTo(tree(COMMON + "rule-suite-evaluation-as-pull-request.json"));
    }

    @Test
    void decode_shouldPickTheChecksBranch_whenTheRuleTypeIsRequiredStatusChecks() {
        final GitHubRuleSuiteEvaluation decoded = decode(
                COMMON + "rule-suite-evaluation-as-required-status-checks.json", GitHubRuleSuiteEvaluation.class);

        assertThat(decoded.metadata()).isInstanceOf(GitHubRuleSuiteRequiredStatusChecks.class);
        assertThat(treeOf(decoded)).isEqualTo(tree(COMMON + "rule-suite-evaluation-as-required-status-checks.json"));
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "rule-suite-evaluation-mapped-null.json, pull_request",
        "rule-suite-evaluation-mapped-absent.json, required_status_checks",
        "rule-suite-evaluation-unmapped-null.json, creation"
    })
    void decode_shouldReadNullMetadata_whenTheMetadataIsNullOrAbsent(final String fixture, final String ruleType) {
        final GitHubRuleSuiteEvaluation decoded = decode(fixture, GitHubRuleSuiteEvaluation.class);

        assertSoftly(softly -> {
            softly.assertThat(decoded.ruleType()).isEqualTo(ruleType);
            softly.assertThat(decoded.metadata()).isNull();
        });
    }

    @Test
    void decode_shouldReturnTheUnknownBranchThatEncodesBack_whenTheRuleTypeIsNotMappedAndTheMetadataIsAnObject() {
        final GitHubRuleSuiteEvaluation decoded =
                decode("rule-suite-evaluation-unmapped-object.json", GitHubRuleSuiteEvaluation.class);

        assertThat(decoded.metadata())
                .isInstanceOfSatisfying(
                        GitHubRuleSuiteMetadataUnknown.class,
                        unknown -> assertThat(unknown.properties()).isEqualTo(Map.of("detail", Map.of("size", 1))));
        assertThat(treeOf(decoded)).isEqualTo(tree("rule-suite-evaluation-unmapped-object.json"));
    }
}
