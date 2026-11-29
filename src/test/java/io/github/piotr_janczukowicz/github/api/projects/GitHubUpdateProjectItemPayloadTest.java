package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateProjectItemPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenFieldsIsNull() {
        final GitHubUpdateProjectItemPayloadBuilder builder = GitHubUpdateProjectItemPayloadBuilder.builder(
                        ProjectsCatalogFixtures.updateProjectItemPayload())
                .fields(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldCopyFields_whenSourceChanges() {
        final List<GitHubUpdateProjectItemFieldPayload> source =
                new ArrayList<>(List.of(ProjectsCatalogFixtures.updateProjectItemFieldPayload()));
        final GitHubUpdateProjectItemPayload value = GitHubUpdateProjectItemPayloadBuilder.builder(
                        ProjectsCatalogFixtures.updateProjectItemPayload())
                .fields(source)
                .build();

        source.clear();

        assertThat(value.fields()).isEqualTo(List.of(ProjectsCatalogFixtures.updateProjectItemFieldPayload()));
    }
}
