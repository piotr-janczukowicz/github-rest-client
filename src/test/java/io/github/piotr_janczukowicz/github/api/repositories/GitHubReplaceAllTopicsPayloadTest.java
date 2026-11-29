package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReplaceAllTopicsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNamesIsNull() {
        final GitHubReplaceAllTopicsPayloadBuilder builder = GitHubReplaceAllTopicsPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.replaceAllTopicsPayload())
                .names(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("names");
    }

    @Test
    void constructor_shouldCopyNames_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubReplaceAllTopicsPayload value = GitHubReplaceAllTopicsPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.replaceAllTopicsPayload())
                .names(source)
                .build();

        source.clear();

        assertThat(value.names()).isEqualTo(List.of("item-0"));
    }
}
