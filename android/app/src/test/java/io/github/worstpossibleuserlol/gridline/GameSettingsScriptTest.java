package io.github.worstpossibleuserlol.gridline;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

public final class GameSettingsScriptTest {
    @Test
    public void highFixedPresetSetsHighAndDisablesAutomaticStepDown() {
        String script = GameSettingsScript.graphicsPreset("high-fixed");
        assertTrue(script.contains("quality:'high'"));
        assertTrue(script.contains("autoQuality:false"));
        assertTrue(script.contains("settings.graphics=Object.assign({},settings.graphics||{},patch.graphics)"));
        assertTrue(script.contains("bugesera.settings.v1"));
    }

    @Test
    public void highAdaptivePresetKeepsHighAsTheCeiling() {
        String script = GameSettingsScript.graphicsPreset("high-adaptive");
        assertTrue(script.contains("quality:'high'"));
        assertTrue(script.contains("autoQuality:true"));
    }

    @Test
    public void mobileBalancedPresetUsesMediumWithAdaptiveQuality() {
        String script = GameSettingsScript.graphicsPreset("mobile-balanced");
        assertTrue(script.contains("quality:'medium'"));
        assertTrue(script.contains("autoQuality:true"));
        assertTrue(script.contains("renderScale:1"));
    }

    @Test
    public void cameraPresetChangesOnlyTheDefaultCameraField() {
        String script = GameSettingsScript.camera("cockpit");
        assertTrue(script.contains("camera:'cockpit'"));
        assertTrue(script.contains("settings.camera=patch.camera"));
        assertFalse(script.contains("settings.graphics="));
    }

    @Test
    public void unsupportedProfilesAndCamerasAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> GameSettingsScript.graphicsPreset("ultra"));
        assertThrows(IllegalArgumentException.class, () -> GameSettingsScript.camera("free"));
    }
}
