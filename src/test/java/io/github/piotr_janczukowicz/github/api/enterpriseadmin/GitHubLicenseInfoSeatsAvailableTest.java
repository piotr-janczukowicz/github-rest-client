package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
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

    @Test
    void toString_shouldNameNoValue_whenGitHubLicenseInfoSeatsAvailableUnknownHoldsAMap() {
        final GitHubLicenseInfoSeatsAvailableUnknown unknown =
                new GitHubLicenseInfoSeatsAvailableUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubLicenseInfoSeatsAvailableUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubLicenseInfoSeatsAvailableUnknownHoldsAList() {
        final GitHubLicenseInfoSeatsAvailableUnknown unknown =
                new GitHubLicenseInfoSeatsAvailableUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubLicenseInfoSeatsAvailableUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubLicenseInfoSeatsAvailableUnknownHoldsAFlag() {
        final GitHubLicenseInfoSeatsAvailableUnknown unknown = new GitHubLicenseInfoSeatsAvailableUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubLicenseInfoSeatsAvailableUnknown[type=Boolean]");
    }
}
