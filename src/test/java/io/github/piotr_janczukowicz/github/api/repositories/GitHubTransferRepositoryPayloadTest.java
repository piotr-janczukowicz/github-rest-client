package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubTransferRepositoryPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNewOwnerIsNull() {
        final GitHubTransferRepositoryPayloadBuilder builder = GitHubTransferRepositoryPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.transferRepositoryPayload())
                .newOwner(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("newOwner");
    }

    @Test
    void constructor_shouldCopyTeamIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubTransferRepositoryPayload value = GitHubTransferRepositoryPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.transferRepositoryPayload())
                .teamIds(source)
                .build();

        source.clear();

        assertThat(value.teamIds()).isEqualTo(List.of(1L));
    }
}
