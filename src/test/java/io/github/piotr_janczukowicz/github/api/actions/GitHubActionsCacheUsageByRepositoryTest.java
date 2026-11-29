package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubActionsCacheUsageByRepositoryTest {

    @Test
    void constructor_shouldRefuseNull_whenFullNameIsNull() {
        final GitHubActionsCacheUsageByRepositoryBuilder builder = GitHubActionsCacheUsageByRepositoryBuilder.builder(
                        ActionsCatalogFixtures.actionsCacheUsageByRepository())
                .fullName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullName");
    }
}
