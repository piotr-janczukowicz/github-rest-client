package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGrantCredentialAuthorizationsCredentialIdTest {

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubGrantCredentialAuthorizationsCredentialId value =
                GitHubGrantCredentialAuthorizationsCredentialId.of(2L);

        assertThat(value).isEqualTo(new GitHubGrantCredentialAuthorizationsCredentialId.IntegerValue(2L));
    }

    @Test
    void of_shouldGiveText() {
        final GitHubGrantCredentialAuthorizationsCredentialId value =
                GitHubGrantCredentialAuthorizationsCredentialId.of("text");

        assertThat(value).isEqualTo(new GitHubGrantCredentialAuthorizationsCredentialId.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubGrantCredentialAuthorizationsCredentialId.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
