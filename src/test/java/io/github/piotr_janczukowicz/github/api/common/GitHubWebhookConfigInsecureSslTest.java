package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookConfigInsecureSslTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookConfigInsecureSsl value = GitHubWebhookConfigInsecureSsl.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookConfigInsecureSsl.Text("text"));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitHubWebhookConfigInsecureSsl value = GitHubWebhookConfigInsecureSsl.of(new BigDecimal("1.5"));

        assertThat(value).isEqualTo(new GitHubWebhookConfigInsecureSsl.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void of_shouldGiveTheDecimalOfALong() {
        final GitHubWebhookConfigInsecureSsl value = GitHubWebhookConfigInsecureSsl.of(1L);

        assertThat(value).isEqualTo(GitHubWebhookConfigInsecureSsl.of(BigDecimal.ONE));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookConfigInsecureSsl.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookConfigInsecureSsl.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookConfigInsecureSslUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookConfigInsecureSslUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookConfigInsecureSslUnknownIsGivenOne() {
        final GitHubWebhookConfigInsecureSslUnknown value = new GitHubWebhookConfigInsecureSslUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }
}
