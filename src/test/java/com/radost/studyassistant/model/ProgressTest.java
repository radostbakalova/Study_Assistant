package com.radost.studyassistant.model;

import com.radost.studyassistant.model.entity.Material;
import com.radost.studyassistant.model.entity.Progress;
import com.radost.studyassistant.model.entity.Role;
import com.radost.studyassistant.model.entity.User;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProgressTest {

    @Test
    void testNewProgressHasNoScoresAndNoAttempts() {
        Material material = new Material(new User("boyan", "hash",
                "b@test.io", Role.USER), "Java", "text");

        Progress progress = new Progress(material);

        assertThat(progress.getMaterial()).isSameAs(material);
        assertThat(progress.getLastScore()).isNull();
        assertThat(progress.getBestScore()).isNull();
        assertThat(progress.getAttempts()).isZero();
    }

    @Test
    void testTheFirstResultBecomesBothTheLastAndTheBestScore() {
        Progress progress = new Progress();

        progress.recordResult(60);

        assertThat(progress.getLastScore()).isEqualTo(60);
        assertThat(progress.getBestScore()).isEqualTo(60);
        assertThat(progress.getAttempts()).isEqualTo(1);
    }

    @Test
    void testWorseResultKeepsTheBestScore() {
        Progress progress = new Progress();
        progress.recordResult(90);

        progress.recordResult(40);

        assertThat(progress.getLastScore()).isEqualTo(40);
        assertThat(progress.getBestScore()).isEqualTo(90);
        assertThat(progress.getAttempts()).isEqualTo(2);
    }

    @Test
    void testBetterResultReplacesTheBestScore() {
        Progress progress = new Progress();
        progress.recordResult(40);

        progress.recordResult(90);

        assertThat(progress.getBestScore()).isEqualTo(90);
    }
}
