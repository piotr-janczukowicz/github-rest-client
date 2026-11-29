package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeleteActionsCacheByKeyFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitHubDeleteActionsCacheByKeyFilterBuilder builder = GitHubDeleteActionsCacheByKeyFilterBuilder.builder(
                        GitHubDeleteActionsCacheByKeyFilterBuilder.builder()
                                .key("key")
                                .ref("ref")
                                .build())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuseBlank_whenKeyIsBlank() {
        final GitHubDeleteActionsCacheByKeyFilterBuilder builder = GitHubDeleteActionsCacheByKeyFilterBuilder.builder(
                        GitHubDeleteActionsCacheByKeyFilterBuilder.builder()
                                .key("key")
                                .ref("ref")
                                .build())
                .key(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("key");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubDeleteActionsCacheByKeyFilter filter = GitHubDeleteActionsCacheByKeyFilterBuilder.builder()
                .key("key")
                .ref("ref")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("key", "key"), Map.entry("ref", "ref"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubDeleteActionsCacheByKeyFilter filter = GitHubDeleteActionsCacheByKeyFilter.of("key");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("key", "key"));
    }
}
