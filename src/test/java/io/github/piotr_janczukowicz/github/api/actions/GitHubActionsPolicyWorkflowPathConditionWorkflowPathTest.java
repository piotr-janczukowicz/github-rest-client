package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubActionsPolicyWorkflowPathConditionWorkflowPathTest {

    @Test
    void constructor_shouldRefuseNull_whenIncludeIsNull() {
        final GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder builder =
                GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder.builder(
                                ActionsCatalogFixtures.actionsPolicyWorkflowPathConditionWorkflowPath())
                        .include(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("include");
    }

    @Test
    void constructor_shouldCopyInclude_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubActionsPolicyWorkflowPathConditionWorkflowPath value =
                GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder.builder(
                                ActionsCatalogFixtures.actionsPolicyWorkflowPathConditionWorkflowPath())
                        .include(source)
                        .build();

        source.clear();

        assertThat(value.include()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuseNull_whenExcludeIsNull() {
        final GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder builder =
                GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder.builder(
                                ActionsCatalogFixtures.actionsPolicyWorkflowPathConditionWorkflowPath())
                        .exclude(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("exclude");
    }

    @Test
    void constructor_shouldCopyExclude_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubActionsPolicyWorkflowPathConditionWorkflowPath value =
                GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder.builder(
                                ActionsCatalogFixtures.actionsPolicyWorkflowPathConditionWorkflowPath())
                        .exclude(source)
                        .build();

        source.clear();

        assertThat(value.exclude()).isEqualTo(List.of("item-0"));
    }
}
