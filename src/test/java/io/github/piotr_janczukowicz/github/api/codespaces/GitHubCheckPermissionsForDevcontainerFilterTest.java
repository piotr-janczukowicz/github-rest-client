package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCheckPermissionsForDevcontainerFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenRefIsNull() {
        final GitHubCheckPermissionsForDevcontainerFilterBuilder builder =
                GitHubCheckPermissionsForDevcontainerFilterBuilder.builder(
                                GitHubCheckPermissionsForDevcontainerFilterBuilder.builder()
                                        .ref("master")
                                        .devcontainerPath(".devcontainer/example/devcontainer.json")
                                        .build())
                        .ref(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ref");
    }

    @Test
    void constructor_shouldRefuseBlank_whenRefIsBlank() {
        final GitHubCheckPermissionsForDevcontainerFilterBuilder builder =
                GitHubCheckPermissionsForDevcontainerFilterBuilder.builder(
                                GitHubCheckPermissionsForDevcontainerFilterBuilder.builder()
                                        .ref("master")
                                        .devcontainerPath(".devcontainer/example/devcontainer.json")
                                        .build())
                        .ref(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("ref");
    }

    @Test
    void constructor_shouldRefuseNull_whenDevcontainerPathIsNull() {
        final GitHubCheckPermissionsForDevcontainerFilterBuilder builder =
                GitHubCheckPermissionsForDevcontainerFilterBuilder.builder(
                                GitHubCheckPermissionsForDevcontainerFilterBuilder.builder()
                                        .ref("master")
                                        .devcontainerPath(".devcontainer/example/devcontainer.json")
                                        .build())
                        .devcontainerPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("devcontainerPath");
    }

    @Test
    void constructor_shouldRefuseBlank_whenDevcontainerPathIsBlank() {
        final GitHubCheckPermissionsForDevcontainerFilterBuilder builder =
                GitHubCheckPermissionsForDevcontainerFilterBuilder.builder(
                                GitHubCheckPermissionsForDevcontainerFilterBuilder.builder()
                                        .ref("master")
                                        .devcontainerPath(".devcontainer/example/devcontainer.json")
                                        .build())
                        .devcontainerPath(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("devcontainerPath");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubCheckPermissionsForDevcontainerFilter filter =
                GitHubCheckPermissionsForDevcontainerFilterBuilder.builder()
                        .ref("master")
                        .devcontainerPath(".devcontainer/example/devcontainer.json")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("ref", "master"),
                        Map.entry("devcontainer_path", ".devcontainer/example/devcontainer.json"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubCheckPermissionsForDevcontainerFilter filter =
                GitHubCheckPermissionsForDevcontainerFilter.of("master", ".devcontainer/example/devcontainer.json");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("ref", "master"),
                        Map.entry("devcontainer_path", ".devcontainer/example/devcontainer.json"));
    }
}
