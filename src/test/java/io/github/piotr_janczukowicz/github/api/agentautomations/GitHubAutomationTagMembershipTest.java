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
class GitHubAutomationTagMembershipTest {

    private static GitHubAutomationTagMembershipBuilder valid() {
        return GitHubAutomationTagMembershipBuilder.builder(AgentAutomationsCatalogFixtures.automationTagMembership());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("automationId", valid().automationId(null)),
                Arguments.of("tagIds", valid().tagIds(null)),
                Arguments.of("unavailableTagIds", valid().unavailableTagIds(null)),
                Arguments.of("version", valid().version(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubAutomationTagMembershipBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenTagIdsHasDuplicates() {
        final GitHubAutomationTagMembershipBuilder builder = GitHubAutomationTagMembershipBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationTagMembership())
                .tagIds(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenUnavailableTagIdsHasDuplicates() {
        final GitHubAutomationTagMembershipBuilder builder = GitHubAutomationTagMembershipBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationTagMembership())
                .unavailableTagIds(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }
}
