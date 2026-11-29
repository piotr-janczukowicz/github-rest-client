package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetSelfHostedRunnersInGroupForOrgPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRunnersIsNull() {
        final GitHubSetSelfHostedRunnersInGroupForOrgPayloadBuilder builder =
                GitHubSetSelfHostedRunnersInGroupForOrgPayloadBuilder.builder(
                                ActionsCatalogFixtures.setSelfHostedRunnersInGroupForOrgPayload())
                        .runners(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runners");
    }

    @Test
    void constructor_shouldCopyRunners_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubSetSelfHostedRunnersInGroupForOrgPayload value =
                GitHubSetSelfHostedRunnersInGroupForOrgPayloadBuilder.builder(
                                ActionsCatalogFixtures.setSelfHostedRunnersInGroupForOrgPayload())
                        .runners(source)
                        .build();

        source.clear();

        assertThat(value.runners()).isEqualTo(List.of(1L));
    }
}
