package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubConcurrencyGroupListEntryTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupNameIsNull() {
        final GitHubConcurrencyGroupListEntryBuilder builder = GitHubConcurrencyGroupListEntryBuilder.builder(
                        ActionsCatalogFixtures.concurrencyGroupListEntry())
                .groupName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupName");
    }

    @Test
    void constructor_shouldRefuseNull_whenGroupUrlIsNull() {
        final GitHubConcurrencyGroupListEntryBuilder builder = GitHubConcurrencyGroupListEntryBuilder.builder(
                        ActionsCatalogFixtures.concurrencyGroupListEntry())
                .groupUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupUrl");
    }
}
