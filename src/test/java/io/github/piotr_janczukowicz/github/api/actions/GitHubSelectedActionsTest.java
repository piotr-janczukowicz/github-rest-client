package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSelectedActionsTest {

    @Test
    void constructor_shouldCopyPatternsAllowed_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubSelectedActions value = GitHubSelectedActionsBuilder.builder(
                        ActionsCatalogFixtures.selectedActions())
                .patternsAllowed(source)
                .build();

        source.clear();

        assertThat(value.patternsAllowed()).isEqualTo(List.of("item-0"));
    }
}
