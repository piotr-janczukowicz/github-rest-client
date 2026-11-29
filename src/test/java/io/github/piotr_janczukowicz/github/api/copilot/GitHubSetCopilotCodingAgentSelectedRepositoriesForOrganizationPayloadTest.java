package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSelectedRepositoryIdsIsNull() {
        final GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadBuilder builder =
                GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadBuilder.builder(
                                CopilotCatalogFixtures
                                        .setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload())
                        .selectedRepositoryIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("selectedRepositoryIds");
    }

    @Test
    void constructor_shouldCopySelectedRepositoryIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayload value =
                GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadBuilder.builder(
                                CopilotCatalogFixtures
                                        .setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload())
                        .selectedRepositoryIds(source)
                        .build();

        source.clear();

        assertThat(value.selectedRepositoryIds()).isEqualTo(List.of(1L));
    }
}
