package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateIssueFieldPayloadTest {

    @Test
    void constructor_shouldCopyOptions_whenSourceChanges() {
        final List<GitHubUpdateIssueFieldOption> source =
                new ArrayList<>(List.of(OrganizationsCatalogFixtures.updateIssueFieldOption()));
        final GitHubUpdateIssueFieldPayload value = GitHubUpdateIssueFieldPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateIssueFieldPayload())
                .options(source)
                .build();

        source.clear();

        assertThat(value.options()).isEqualTo(List.of(OrganizationsCatalogFixtures.updateIssueFieldOption()));
    }
}
