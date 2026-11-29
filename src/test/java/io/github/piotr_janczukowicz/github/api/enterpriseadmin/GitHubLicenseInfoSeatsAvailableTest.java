package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubLicenseInfoSeatsAvailableTest {

    @Test
    void of_shouldGiveText() {
        final GitHubLicenseInfoSeatsAvailable value = GitHubLicenseInfoSeatsAvailable.of("text");

        assertThat(value).isEqualTo(new GitHubLicenseInfoSeatsAvailable.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubLicenseInfoSeatsAvailable value = GitHubLicenseInfoSeatsAvailable.of(2L);

        assertThat(value).isEqualTo(new GitHubLicenseInfoSeatsAvailable.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubLicenseInfoSeatsAvailable.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubLicenseInfoSeatsAvailableUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubLicenseInfoSeatsAvailableUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubLicenseInfoSeatsAvailableUnknownIsGivenOne() {
        final GitHubLicenseInfoSeatsAvailableUnknown value = new GitHubLicenseInfoSeatsAvailableUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }
}
