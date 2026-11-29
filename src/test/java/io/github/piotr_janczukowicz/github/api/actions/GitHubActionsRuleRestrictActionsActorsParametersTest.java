package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubActionsRuleRestrictActionsActorsParametersTest {

    @Test
    void constructor_shouldRefuseNull_whenAllowedActorsIsNull() {
        final GitHubActionsRuleRestrictActionsActorsParametersBuilder builder =
                GitHubActionsRuleRestrictActionsActorsParametersBuilder.builder(
                                ActionsCatalogFixtures.actionsRuleRestrictActionsActorsParameters())
                        .allowedActors(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("allowedActors");
    }

    @Test
    void constructor_shouldCopyAllowedActors_whenSourceChanges() {
        final List<GitHubActionsRuleParamsActor> source =
                new ArrayList<>(List.of(ActionsCatalogFixtures.actionsRuleParamsActor()));
        final GitHubActionsRuleRestrictActionsActorsParameters value =
                GitHubActionsRuleRestrictActionsActorsParametersBuilder.builder(
                                ActionsCatalogFixtures.actionsRuleRestrictActionsActorsParameters())
                        .allowedActors(source)
                        .build();

        source.clear();

        assertThat(value.allowedActors()).isEqualTo(List.of(ActionsCatalogFixtures.actionsRuleParamsActor()));
    }
}
