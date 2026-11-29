package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateProjectViewPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateProjectViewPayloadBuilder builder = GitHubCreateProjectViewPayloadBuilder.builder(
                        ProjectsCatalogFixtures.createProjectViewPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenLayoutIsNull() {
        final GitHubCreateProjectViewPayloadBuilder builder = GitHubCreateProjectViewPayloadBuilder.builder(
                        ProjectsCatalogFixtures.createProjectViewPayload())
                .layout(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("layout");
    }

    @Test
    void constructor_shouldCopyVisibleFields_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubCreateProjectViewPayload value = GitHubCreateProjectViewPayloadBuilder.builder(
                        ProjectsCatalogFixtures.createProjectViewPayload())
                .visibleFields(source)
                .build();

        source.clear();

        assertThat(value.visibleFields()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopySortBy_whenSourceChanges() {
        final List<GitHubProjectViewSort> source = new ArrayList<>(List.of(ProjectsCatalogFixtures.projectViewSort()));
        final GitHubCreateProjectViewPayload value = GitHubCreateProjectViewPayloadBuilder.builder(
                        ProjectsCatalogFixtures.createProjectViewPayload())
                .sortBy(source)
                .build();

        source.clear();

        assertThat(value.sortBy()).isEqualTo(List.of(ProjectsCatalogFixtures.projectViewSort()));
    }

    @Test
    void constructor_shouldRefuse_whenGroupByHasTooManyItems() {
        final GitHubCreateProjectViewPayloadBuilder builder = GitHubCreateProjectViewPayloadBuilder.builder(
                        ProjectsCatalogFixtures.createProjectViewPayload())
                .groupBy(List.of(1L, 2L));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveGroupByNull_whenGroupByIsNull() {
        final GitHubCreateProjectViewPayload value = GitHubCreateProjectViewPayloadBuilder.builder(
                        ProjectsCatalogFixtures.createProjectViewPayload())
                .groupBy(null)
                .build();

        assertThat(value.groupBy()).isNull();
    }

    @Test
    void constructor_shouldCopyGroupBy_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubCreateProjectViewPayload value = GitHubCreateProjectViewPayloadBuilder.builder(
                        ProjectsCatalogFixtures.createProjectViewPayload())
                .groupBy(source)
                .build();

        source.clear();

        assertThat(value.groupBy()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldRefuse_whenVerticalGroupByHasTooManyItems() {
        final GitHubCreateProjectViewPayloadBuilder builder = GitHubCreateProjectViewPayloadBuilder.builder(
                        ProjectsCatalogFixtures.createProjectViewPayload())
                .verticalGroupBy(List.of(1L, 2L));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveVerticalGroupByNull_whenVerticalGroupByIsNull() {
        final GitHubCreateProjectViewPayload value = GitHubCreateProjectViewPayloadBuilder.builder(
                        ProjectsCatalogFixtures.createProjectViewPayload())
                .verticalGroupBy(null)
                .build();

        assertThat(value.verticalGroupBy()).isNull();
    }

    @Test
    void constructor_shouldCopyVerticalGroupBy_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubCreateProjectViewPayload value = GitHubCreateProjectViewPayloadBuilder.builder(
                        ProjectsCatalogFixtures.createProjectViewPayload())
                .verticalGroupBy(source)
                .build();

        source.clear();

        assertThat(value.verticalGroupBy()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldRefuse_whenVisibleFieldsIsGivenAndLayoutIsRoadmap() {
        final GitHubCreateProjectViewPayloadBuilder builder = GitHubCreateProjectViewPayloadBuilder.builder(
                        ProjectsCatalogFixtures.createProjectViewPayload())
                .layout(GitHubProjectViewLayout.ROADMAP)
                .visibleFields(List.of(1L));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("visibleFields is not allowed when layout is roadmap");
    }

    private static GitHubCreateProjectViewPayloadBuilder valid() {
        return GitHubCreateProjectViewPayloadBuilder.builder(ProjectsCatalogFixtures.createProjectViewPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "visible fields is null and layout is roadmap",
                        valid().layout(GitHubProjectViewLayout.ROADMAP).visibleFields(null)),
                Arguments.of(
                        "visible fields is given and layout is another value",
                        valid().layout(GitHubProjectViewLayout.TABLE).visibleFields(List.of(1L))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreateProjectViewPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
