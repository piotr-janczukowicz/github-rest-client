package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectItemContentUnknownTest {

    @Test
    void toString_shouldNameTheKeysAndNoValue_whenTheBodyHoldsValues() {
        final GitHubProjectItemContentUnknown unknown =
                new GitHubProjectItemContentUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubProjectItemContentUnknown[propertyKeys=[key]]");
    }
}
