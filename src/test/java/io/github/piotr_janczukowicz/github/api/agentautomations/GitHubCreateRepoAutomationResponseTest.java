package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateRepoAutomationResponseTest {

    private static GitHubCreateRepoAutomationResponseBuilder valid() {
        return GitHubCreateRepoAutomationResponseBuilder.builder(
                AgentAutomationsCatalogFixtures.createRepoAutomationResponse());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("id", valid().id(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("prompt", valid().prompt(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("createdBy", valid().createdBy(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateRepoAutomationResponseBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenTagIdsHasDuplicates() {
        final GitHubCreateRepoAutomationResponseBuilder builder = GitHubCreateRepoAutomationResponseBuilder.builder(
                        AgentAutomationsCatalogFixtures.createRepoAutomationResponse())
                .tagIds(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveTagIdsNull_whenTagIdsIsNull() {
        final GitHubCreateRepoAutomationResponse value = GitHubCreateRepoAutomationResponseBuilder.builder(
                        AgentAutomationsCatalogFixtures.createRepoAutomationResponse())
                .tagIds(null)
                .build();

        assertThat(value.tagIds()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenUnavailableTagIdsHasDuplicates() {
        final GitHubCreateRepoAutomationResponseBuilder builder = GitHubCreateRepoAutomationResponseBuilder.builder(
                        AgentAutomationsCatalogFixtures.createRepoAutomationResponse())
                .unavailableTagIds(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveUnavailableTagIdsNull_whenUnavailableTagIdsIsNull() {
        final GitHubCreateRepoAutomationResponse value = GitHubCreateRepoAutomationResponseBuilder.builder(
                        AgentAutomationsCatalogFixtures.createRepoAutomationResponse())
                .unavailableTagIds(null)
                .build();

        assertThat(value.unavailableTagIds()).isNull();
    }
}
