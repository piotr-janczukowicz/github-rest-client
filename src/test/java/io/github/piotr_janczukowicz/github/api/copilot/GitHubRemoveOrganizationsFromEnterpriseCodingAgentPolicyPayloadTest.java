package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadTest {

    @Test
    void constructor_shouldCopyOrganizations_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayload value =
                GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadBuilder.builder(
                                CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCodingAgentPolicyPayload())
                        .organizations(source)
                        .build();

        source.clear();

        assertThat(value.organizations()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyCustomProperties_whenSourceChanges() {
        final List<GitHubCodingAgentCustomProperty> source =
                new ArrayList<>(List.of(CopilotCatalogFixtures.codingAgentCustomProperty()));
        final GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayload value =
                GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadBuilder.builder(
                                CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCodingAgentPolicyPayload())
                        .customProperties(source)
                        .build();

        source.clear();

        assertThat(value.customProperties()).isEqualTo(List.of(CopilotCatalogFixtures.codingAgentCustomProperty()));
    }
}
