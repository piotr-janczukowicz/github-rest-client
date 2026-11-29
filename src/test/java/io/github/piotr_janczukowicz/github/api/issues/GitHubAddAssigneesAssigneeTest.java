package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddAssigneesAssigneeTest {

    @Test
    void of_shouldGiveText() {
        final GitHubAddAssigneesAssignee value = GitHubAddAssigneesAssignee.of("text");

        assertThat(value).isEqualTo(new GitHubAddAssigneesAssignee.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubAddAssigneesAssignee.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
