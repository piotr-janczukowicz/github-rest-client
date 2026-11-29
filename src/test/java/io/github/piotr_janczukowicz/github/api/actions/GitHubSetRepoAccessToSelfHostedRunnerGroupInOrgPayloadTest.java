package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSelectedRepositoryIdsIsNull() {
        final GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadBuilder builder =
                GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadBuilder.builder(
                                ActionsCatalogFixtures.setRepoAccessToSelfHostedRunnerGroupInOrgPayload())
                        .selectedRepositoryIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("selectedRepositoryIds");
    }

    @Test
    void constructor_shouldCopySelectedRepositoryIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayload value =
                GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadBuilder.builder(
                                ActionsCatalogFixtures.setRepoAccessToSelfHostedRunnerGroupInOrgPayload())
                        .selectedRepositoryIds(source)
                        .build();

        source.clear();

        assertThat(value.selectedRepositoryIds()).isEqualTo(List.of(1L));
    }
}
