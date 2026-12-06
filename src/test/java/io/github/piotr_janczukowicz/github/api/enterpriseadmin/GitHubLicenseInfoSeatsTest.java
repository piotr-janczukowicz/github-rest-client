package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubLicenseInfoSeatsTest {

    @Test
    void of_shouldGiveText() {
        final GitHubLicenseInfoSeats value = GitHubLicenseInfoSeats.of("text");

        assertThat(value).isEqualTo(new GitHubLicenseInfoSeats.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubLicenseInfoSeats value = GitHubLicenseInfoSeats.of(2L);

        assertThat(value).isEqualTo(new GitHubLicenseInfoSeats.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubLicenseInfoSeats.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubLicenseInfoSeatsUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubLicenseInfoSeatsUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubLicenseInfoSeatsUnknownIsGivenOne() {
        final GitHubLicenseInfoSeatsUnknown value = new GitHubLicenseInfoSeatsUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubLicenseInfoSeatsUnknownHoldsAMap() {
        final GitHubLicenseInfoSeatsUnknown unknown = new GitHubLicenseInfoSeatsUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubLicenseInfoSeatsUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubLicenseInfoSeatsUnknownHoldsAList() {
        final GitHubLicenseInfoSeatsUnknown unknown = new GitHubLicenseInfoSeatsUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubLicenseInfoSeatsUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubLicenseInfoSeatsUnknownHoldsAFlag() {
        final GitHubLicenseInfoSeatsUnknown unknown = new GitHubLicenseInfoSeatsUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubLicenseInfoSeatsUnknown[type=Boolean]");
    }
}
