package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateRepoActionsPolicyPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateRepoActionsPolicyPayloadBuilder builder = GitHubCreateRepoActionsPolicyPayloadBuilder.builder(
                        ActionsCatalogFixtures.createRepoActionsPolicyPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenEnforcementIsNull() {
        final GitHubCreateRepoActionsPolicyPayloadBuilder builder = GitHubCreateRepoActionsPolicyPayloadBuilder.builder(
                        ActionsCatalogFixtures.createRepoActionsPolicyPayload())
                .enforcement(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enforcement");
    }

    @Test
    void constructor_shouldCopyRules_whenSourceChanges() {
        final List<GitHubActionsRule> source =
                new ArrayList<>(List.of(ActionsCatalogFixtures.actionsRuleRestrictActionsActors()));
        final GitHubCreateRepoActionsPolicyPayload value = GitHubCreateRepoActionsPolicyPayloadBuilder.builder(
                        ActionsCatalogFixtures.createRepoActionsPolicyPayload())
                .rules(source)
                .build();

        source.clear();

        assertThat(value.rules()).isEqualTo(List.of(ActionsCatalogFixtures.actionsRuleRestrictActionsActors()));
    }
}
