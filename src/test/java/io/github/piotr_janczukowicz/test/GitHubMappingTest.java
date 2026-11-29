package io.github.piotr_janczukowicz.test;

import io.github.piotr_janczukowicz.github.json.GitHubJsonCodecs;
import io.github.piotr_janczukowicz.json.JsonCodec;
import io.github.piotr_janczukowicz.testsupport.mapping.AbstractMappingTest;

/**
 * The base of the tests that show how a type is read from and written as JSON with the GitHub codec. A unit test never
 * calls a codec; a scenario that needs one extends this class and is a plain {@code @Test} that reads its JSON from a
 * file.
 */
public abstract class GitHubMappingTest extends AbstractMappingTest {

    @Override
    protected JsonCodec codec() {
        return GitHubJsonCodecs.defaults();
    }
}
