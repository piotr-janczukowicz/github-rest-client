package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleWorkflowsParametersTest {

    @Test
    void constructor_shouldRefuseNull_whenWorkflowsIsNull() {
        final GitHubRepositoryRuleWorkflowsParametersBuilder builder =
                GitHubRepositoryRuleWorkflowsParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleWorkflowsParameters())
                        .workflows(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workflows");
    }

    @Test
    void constructor_shouldCopyWorkflows_whenSourceChanges() {
        final List<GitHubRepositoryRuleParamsWorkflowFileReference> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.repositoryRuleParamsWorkflowFileReference()));
        final GitHubRepositoryRuleWorkflowsParameters value = GitHubRepositoryRuleWorkflowsParametersBuilder.builder(
                        CommonCatalogFixtures.repositoryRuleWorkflowsParameters())
                .workflows(source)
                .build();

        source.clear();

        assertThat(value.workflows())
                .isEqualTo(List.of(CommonCatalogFixtures.repositoryRuleParamsWorkflowFileReference()));
    }
}
