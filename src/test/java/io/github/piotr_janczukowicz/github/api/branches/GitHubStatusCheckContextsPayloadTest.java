package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubStatusCheckContextsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenContextsIsNull() {
        final GitHubStatusCheckContextsPayloadBuilder builder = GitHubStatusCheckContextsPayloadBuilder.builder(
                        BranchesCatalogFixtures.statusCheckContextsPayload())
                .contexts(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("contexts");
    }

    @Test
    void constructor_shouldCopyContexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubStatusCheckContextsPayload value = GitHubStatusCheckContextsPayloadBuilder.builder(
                        BranchesCatalogFixtures.statusCheckContextsPayload())
                .contexts(source)
                .build();

        source.clear();

        assertThat(value.contexts()).isEqualTo(List.of("item-0"));
    }
}
