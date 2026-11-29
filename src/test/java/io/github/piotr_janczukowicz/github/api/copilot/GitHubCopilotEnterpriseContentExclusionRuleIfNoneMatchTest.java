package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchTest {

    @Test
    void constructor_shouldRefuseNull_whenIfNoneMatchIsNull() {
        final GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchBuilder builder =
                GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchBuilder.builder(
                                CopilotCatalogFixtures.copilotEnterpriseContentExclusionRuleIfNoneMatch())
                        .ifNoneMatch(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ifNoneMatch");
    }

    @Test
    void constructor_shouldCopyIfNoneMatch_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatch value =
                GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchBuilder.builder(
                                CopilotCatalogFixtures.copilotEnterpriseContentExclusionRuleIfNoneMatch())
                        .ifNoneMatch(source)
                        .build();

        source.clear();

        assertThat(value.ifNoneMatch()).isEqualTo(List.of("item-0"));
    }
}
