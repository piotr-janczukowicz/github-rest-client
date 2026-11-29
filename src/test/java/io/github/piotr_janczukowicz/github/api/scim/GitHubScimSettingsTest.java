package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.lang.reflect.Constructor;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubScimSettingsTest {

    @Test
    void headers_shouldRequestTheScimMediaType() {
        assertThat(GitHubScimSettings.HEADERS.get("Accept")).contains(GitHubScimSettings.MEDIA_TYPE);
    }

    @Test
    void constructor_shouldThrow_whenCalledByReflection() throws Exception {
        final Constructor<GitHubScimSettings> constructor = GitHubScimSettings.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        final Throwable thrown = catchThrowable(constructor::newInstance);

        assertThat(thrown).hasCauseInstanceOf(UnsupportedOperationException.class);
    }
}
