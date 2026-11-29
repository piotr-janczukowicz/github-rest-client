package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchTest {

    @Test
    void constructor_shouldRefuseNull_whenIfAnyMatchIsNull() {
        final GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchBuilder builder =
                GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchBuilder.builder(
                                CopilotCatalogFixtures.copilotEnterpriseContentExclusionRuleIfAnyMatch())
                        .ifAnyMatch(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ifAnyMatch");
    }

    @Test
    void constructor_shouldCopyIfAnyMatch_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatch value =
                GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchBuilder.builder(
                                CopilotCatalogFixtures.copilotEnterpriseContentExclusionRuleIfAnyMatch())
                        .ifAnyMatch(source)
                        .build();

        source.clear();

        assertThat(value.ifAnyMatch()).isEqualTo(List.of("item-0"));
    }
}
