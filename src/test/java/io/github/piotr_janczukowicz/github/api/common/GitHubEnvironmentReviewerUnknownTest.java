package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnvironmentReviewerUnknownTest {

    @Test
    void toString_shouldNameTheKeysAndNoValue_whenTheBodyHoldsValues() {
        final GitHubEnvironmentReviewerUnknown unknown =
                new GitHubEnvironmentReviewerUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubEnvironmentReviewerUnknown[propertyKeys=[key]]");
    }

    @Test
    void properties_shouldBeTheBody_whenGiven() {
        final GitHubEnvironmentReviewerUnknown unknown =
                new GitHubEnvironmentReviewerUnknown(Map.of("unrecognized_field", "unrecognized"));

        assertThat(unknown.properties()).isEqualTo(Map.of("unrecognized_field", "unrecognized"));
    }

    @Test
    void constructor_shouldKeepTheBody_whenGiven() {
        final Map<String, Object> body = new HashMap<>();
        body.put("unrecognized_field", null);

        final GitHubEnvironmentReviewerUnknown unknown = new GitHubEnvironmentReviewerUnknown(body);

        assertThat(unknown.properties()).isSameAs(body);
    }

    @Test
    void constructor_shouldRefuseNull_whenPropertiesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnvironmentReviewerUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("properties");
    }
}
