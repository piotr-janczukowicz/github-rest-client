package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueMilestoneReferenceTest {

    @Test
    void of_shouldGiveText() {
        final GitHubIssueMilestoneReference value = GitHubIssueMilestoneReference.of("text");

        assertThat(value).isEqualTo(new GitHubIssueMilestoneReference.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubIssueMilestoneReference value = GitHubIssueMilestoneReference.of(2L);

        assertThat(value).isEqualTo(new GitHubIssueMilestoneReference.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssueMilestoneReference.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
