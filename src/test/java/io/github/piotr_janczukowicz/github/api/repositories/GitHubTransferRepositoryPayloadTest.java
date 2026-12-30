package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
    void constructor_shouldLeaveCustomPropertiesNull_whenCustomPropertiesIsNull() {
        final GitHubTransferRepositoryPayload value = GitHubTransferRepositoryPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.transferRepositoryPayload())
                .customProperties(null)
                .build();

        assertThat(value.customProperties()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenCustomPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubTransferRepositoryPayload value = GitHubTransferRepositoryPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.transferRepositoryPayload())
                .customProperties(values)
                .build();

        assertThat(value.customProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyCustomProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubTransferRepositoryPayload value = GitHubTransferRepositoryPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.transferRepositoryPayload())
                .customProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.customProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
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
