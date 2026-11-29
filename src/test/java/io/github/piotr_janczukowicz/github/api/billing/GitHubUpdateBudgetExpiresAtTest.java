package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateBudgetExpiresAtTest {

    @Test
    void of_shouldGiveDateValue() {
        final GitHubUpdateBudgetExpiresAt value = GitHubUpdateBudgetExpiresAt.of(LocalDate.parse("2026-01-01"));

        assertThat(value).isEqualTo(new GitHubUpdateBudgetExpiresAt.DateValue(LocalDate.parse("2026-01-01")));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubUpdateBudgetExpiresAt value =
                GitHubUpdateBudgetExpiresAt.of(GitHubUpdateBudgetExpiresAtIntegerValue.ZERO);

        assertThat(value)
                .isEqualTo(new GitHubUpdateBudgetExpiresAt.IntegerValue(GitHubUpdateBudgetExpiresAtIntegerValue.ZERO));
    }

    @Test
    void constructor_shouldRefuseNull_whenDateValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubUpdateBudgetExpiresAt.DateValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenIntegerValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubUpdateBudgetExpiresAt.IntegerValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
