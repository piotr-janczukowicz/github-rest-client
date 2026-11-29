package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEnterpriseActionsPolicyPayloadTest {

    @Test
    void constructor_shouldCopyRules_whenSourceChanges() {
        final List<GitHubActionsRule> source =
                new ArrayList<>(List.of(ActionsCatalogFixtures.actionsRuleRestrictActionsActors()));
        final GitHubUpdateEnterpriseActionsPolicyPayload value =
                GitHubUpdateEnterpriseActionsPolicyPayloadBuilder.builder(
                                ActionsCatalogFixtures.updateEnterpriseActionsPolicyPayload())
                        .rules(source)
                        .build();

        source.clear();

        assertThat(value.rules()).isEqualTo(List.of(ActionsCatalogFixtures.actionsRuleRestrictActionsActors()));
    }
}
