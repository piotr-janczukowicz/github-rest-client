package io.github.piotr_janczukowicz.test;

import io.github.piotr_janczukowicz.github.json.GitHubJsonCodecs;
import io.github.piotr_janczukowicz.json.JsonCodec;
import io.github.piotr_janczukowicz.testsupport.mapping.AbstractMappingTest;

public abstract class BaseMappingTest extends AbstractMappingTest {

    @Override
    protected JsonCodec codec() {
        return GitHubJsonCodecs.defaults();
    }
}
