package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrgVariablePayloadTest {

    @Test
    void constructor_shouldCopySelectedRepositoryIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubUpdateOrgVariablePayload value = GitHubUpdateOrgVariablePayloadBuilder.builder(
                        ActionsCatalogFixtures.updateOrgVariablePayload())
                .selectedRepositoryIds(source)
                .build();

        source.clear();

        assertThat(value.selectedRepositoryIds()).isEqualTo(List.of(1L));
    }
}
