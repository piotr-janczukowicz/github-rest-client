package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateRepoAutomationTagPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateRepoAutomationTagPayloadBuilder builder = GitHubCreateRepoAutomationTagPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.createRepoAutomationTagPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenIdempotencyKeyIsNull() {
        final GitHubCreateRepoAutomationTagPayloadBuilder builder = GitHubCreateRepoAutomationTagPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.createRepoAutomationTagPayload())
                .idempotencyKey(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("idempotencyKey");
    }

    @Test
    void constructor_shouldRefuse_whenIdempotencyKeyIsTooShort() {
        final GitHubCreateRepoAutomationTagPayloadBuilder builder = GitHubCreateRepoAutomationTagPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.createRepoAutomationTagPayload())
                .idempotencyKey("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenIdempotencyKeyHasTheMinimumLength() {
        final GitHubCreateRepoAutomationTagPayloadBuilder builder = GitHubCreateRepoAutomationTagPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.createRepoAutomationTagPayload())
                .idempotencyKey("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
