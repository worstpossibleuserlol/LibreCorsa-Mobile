package io.github.worstpossibleuserlol.gridline;

/**
 * Builds safe, fixed scripts for the upstream game's documented local settings object.
 * The scripts merge selected fields so unrelated player data is preserved.
 */
final class GameSettingsScript {
    private GameSettingsScript() {
        // Utility class.
    }

    static String graphicsPreset(String preset) {
        final String patch;
        switch (preset) {
            case "high-fixed":
                patch = "{graphics:{quality:'high',autoQuality:false,renderScale:1,"
                        + "sharpen:true,maxVisibleCars:'auto'}}";
                break;
            case "high-adaptive":
                patch = "{graphics:{quality:'high',autoQuality:true,renderScale:1,"
                        + "sharpen:true,maxVisibleCars:'auto'}}";
                break;
            case "mobile-balanced":
                patch = "{graphics:{quality:'medium',autoQuality:true,renderScale:1,"
                        + "sharpen:true,maxVisibleCars:'auto'}}";
                break;
            default:
                throw new IllegalArgumentException("Unknown graphics preset");
        }
        return applyPatch(patch);
    }

    static String camera(String mode) {
        switch (mode) {
            case "cockpit":
            case "dash":
            case "chase":
                return applyPatch("{camera:'" + mode + "'}");
            default:
                throw new IllegalArgumentException("Unknown camera mode");
        }
    }

    private static String applyPatch(String patch) {
        return "(function(){"
                + "try{"
                + "const key='bugesera.settings.v1';"
                + "const raw=window.localStorage.getItem(key);"
                + "let settings={};"
                + "if(raw){settings=JSON.parse(raw);"
                + "if(!settings||typeof settings!=='object'||Array.isArray(settings))return false;}"
                + "const patch=" + patch + ";"
                + "if(Object.prototype.hasOwnProperty.call(patch,'graphics')){"
                + "settings.graphics=Object.assign({},settings.graphics||{},patch.graphics);"
                + "window.localStorage.setItem('bugesera.auto_quality_on_v2','1');"
                + "}"
                + "if(Object.prototype.hasOwnProperty.call(patch,'camera')){settings.camera=patch.camera;}"
                + "window.localStorage.setItem(key,JSON.stringify(settings));"
                + "return true;"
                + "}catch(error){return false;}"
                + "})()";
    }
}
