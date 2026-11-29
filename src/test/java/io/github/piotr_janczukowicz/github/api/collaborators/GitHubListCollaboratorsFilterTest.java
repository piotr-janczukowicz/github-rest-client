package io.github.piotr_janczukowicz.github.api.collaborators;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListCollaboratorsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListCollaboratorsFilter filter = GitHubListCollaboratorsFilterBuilder.builder()
                .affiliation(GitHubCollaboratorAffiliation.OUTSIDE)
                .permission(GitHubCollaboratorPermission.PULL)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("affiliation", "outside"), Map.entry("permission", "pull"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListCollaboratorsFilter filter = GitHubListCollaboratorsFilterBuilder.builder()
                .affiliation(GitHubCollaboratorAffiliation.OUTSIDE)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("affiliation", "outside"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListCollaboratorsFilter filter = GitHubListCollaboratorsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
