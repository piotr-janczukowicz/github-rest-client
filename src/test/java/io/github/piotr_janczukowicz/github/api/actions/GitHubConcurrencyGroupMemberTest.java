package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubConcurrencyGroupMemberTest {

    @Test
    void constructor_shouldRefuseNull_whenRunNameIsNull() {
        final GitHubConcurrencyGroupMemberBuilder builder = GitHubConcurrencyGroupMemberBuilder.builder(
                        ActionsCatalogFixtures.concurrencyGroupMember())
                .runName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runName");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitHubConcurrencyGroupMemberBuilder builder = GitHubConcurrencyGroupMemberBuilder.builder(
                        ActionsCatalogFixtures.concurrencyGroupMember())
                .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }
}
