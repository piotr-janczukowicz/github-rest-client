package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddAssigneesAssigneeDetailsTest {

    @Test
    void constructor_shouldRefuseNull_whenLoginIsNull() {
        final GitHubAddAssigneesAssigneeDetailsBuilder builder = GitHubAddAssigneesAssigneeDetailsBuilder.builder(
                        IssuesCatalogFixtures.addAssigneesAssigneeDetails())
                .login(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("login");
    }
}
