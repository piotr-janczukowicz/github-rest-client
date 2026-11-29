package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGlobalAdvisoryCreditTest {

    @Test
    void constructor_shouldRefuseNull_whenUserIsNull() {
        final GitHubGlobalAdvisoryCreditBuilder builder = GitHubGlobalAdvisoryCreditBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.globalAdvisoryCredit())
                .user(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("user");
    }

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubGlobalAdvisoryCreditBuilder builder = GitHubGlobalAdvisoryCreditBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.globalAdvisoryCredit())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }
}
