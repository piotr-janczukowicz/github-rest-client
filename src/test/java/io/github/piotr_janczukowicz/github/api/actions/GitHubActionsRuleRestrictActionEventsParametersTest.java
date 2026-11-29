package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubActionsRuleRestrictActionEventsParametersTest {

    @Test
    void constructor_shouldRefuseNull_whenAllowedEventsIsNull() {
        final GitHubActionsRuleRestrictActionEventsParametersBuilder builder =
                GitHubActionsRuleRestrictActionEventsParametersBuilder.builder(
                                ActionsCatalogFixtures.actionsRuleRestrictActionEventsParameters())
                        .allowedEvents(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("allowedEvents");
    }

    @Test
    void constructor_shouldCopyAllowedEvents_whenSourceChanges() {
        final List<GitHubActionsRuleRestrictActionEventsAllowedEvent> source =
                new ArrayList<>(List.of(GitHubActionsRuleRestrictActionEventsAllowedEvent.BRANCH_PROTECTION_RULE));
        final GitHubActionsRuleRestrictActionEventsParameters value =
                GitHubActionsRuleRestrictActionEventsParametersBuilder.builder(
                                ActionsCatalogFixtures.actionsRuleRestrictActionEventsParameters())
                        .allowedEvents(source)
                        .build();

        source.clear();

        assertThat(value.allowedEvents())
                .isEqualTo(List.of(GitHubActionsRuleRestrictActionEventsAllowedEvent.BRANCH_PROTECTION_RULE));
    }
}
