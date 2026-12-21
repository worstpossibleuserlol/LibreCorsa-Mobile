import assert from "node:assert/strict";
import { readFileSync } from "node:fs";
import { Script } from "node:vm";

const html = readFileSync(new URL("../app/src/main/assets/mobile-hub.html", import.meta.url), "utf8");
const scriptStart = html.indexOf("<script>");
const scriptEnd = html.indexOf("</script>", scriptStart + 8);

assert.ok(scriptStart >= 0 && scriptEnd > scriptStart, "mobile hub must contain its controller script");
assert.ok(html.includes('id="festival-theme"'), "mobile hub must expose the festival theme switch");
assert.ok(html.includes('id="high-fidelity"'), "mobile hub must retain the high-fidelity profile switch");
assert.ok(html.includes('id="mobile-controls"'), "mobile hub must expose cockpit and mobile control settings");
assert.ok(html.includes('data-start-drive href="/play"'), "mobile hub must retain a route into the simulator");
assert.ok(html.includes('href="/cars"') && html.includes('href="/circuits"'), "garage and circuit routes must remain available");
assert.ok(html.includes("bugesera.mobile.ui.theme"), "mobile hub must share the simulator's theme preference key");
assert.ok(html.includes("bugesera.settings.v1"), "mobile hub must keep the existing simulator settings key");

const inlineScript = html.slice(scriptStart + 8, scriptEnd);
new Script(inlineScript, { filename: "mobile-hub-inline.js" });
assert.ok(inlineScript.includes('themeButton.addEventListener("click"'), "theme switch must be interactive");
assert.ok(inlineScript.includes("window.localStorage.setItem(THEME_KEY,currentTheme)"), "theme choice must persist");

const handlers = new Map();
const attributes = new Map();
function control(id, href = "") {
  return {
    disabled: false,
    textContent: "",
    classList: { add(value) { attributes.set(id + ":class:" + value, true); } },
    addEventListener(type, fn) { handlers.set(id + ":" + type, fn); },
    setAttribute(name, value) { attributes.set(id + ":" + name, String(value)); },
    getAttribute(name) { return name === "href" ? href : null; },
  };
}
const elements = {
  "notice": control("notice"),
  "high-fidelity": control("high-fidelity"),
  "mobile-controls": control("mobile-controls"),
  "festival-theme": control("festival-theme"),
};
const driveLink = control("drive-link", "/play");
const store = new Map([
  ["bugesera.settings.v1", JSON.stringify({ profile: { name: "Driver One" }, touch: { size: 0.9, mode: "auto", layout: "sliders" } })],
  ["bugesera.mobile.ui.theme", "classic"],
]);
let openedUrl = null;
const windowMock = {
  localStorage: {
    getItem(key) { return store.has(key) ? store.get(key) : null; },
    setItem(key, value) { store.set(key, String(value)); },
  },
  location: { assign(url) { openedUrl = url; } },
};
const documentMock = {
  body: { dataset: {} },
  getElementById(id) { return elements[id] ?? null; },
  querySelectorAll(selector) { return selector === "[data-start-drive]" ? [driveLink] : []; },
};

new Script(inlineScript, { filename: "mobile-hub-inline.js" }).runInNewContext({
  document: documentMock,
  window: windowMock,
});

assert.equal(documentMock.body.dataset.uiTheme, "classic", "saved classic theme is restored");
handlers.get("festival-theme:click")();
assert.equal(store.get("bugesera.mobile.ui.theme"), "festival", "festival theme change persists");

handlers.get("mobile-controls:click")();
let settings = JSON.parse(store.get("bugesera.settings.v1"));
assert.equal(settings.camera, "cockpit", "mobile profile selects the real first-person camera");
assert.equal(settings.touch.mode, "on", "mobile profile enables the real touch HUD");
assert.equal(settings.touch.layout, "buttons", "mobile profile selects digital gamepad-style touch controls");
assert.equal(settings.touch.size, 0.9, "mobile profile preserves existing touch customisation");
assert.equal(settings.autoGearbox, true, "mobile profile enables automatic gearbox");
assert.equal(settings.gamepadAssist, true, "mobile profile enables gamepad assistance");
assert.equal(settings.profile.name, "Driver One", "mobile profile preserves unrelated player settings");
assert.equal(attributes.get("mobile-controls:aria-pressed"), "true", "mobile controls button reports its applied state");

handlers.get("high-fidelity:click")();
settings = JSON.parse(store.get("bugesera.settings.v1"));
assert.equal(settings.graphics.quality, "high", "high-fidelity profile raises graphics quality");
assert.equal(settings.graphics.renderScale, 1.1, "high-fidelity profile selects the 110 percent render scale");
assert.equal(settings.realism, "full", "high-fidelity profile enables full simulation realism");
assert.equal(settings.touch.layout, "buttons", "graphics profile keeps the mobile controller layout");

handlers.get("drive-link:click")({ preventDefault() {} });
assert.equal(openedUrl, "/play", "Drive now applies the profile before opening the simulator");

console.log("Mobile hub routes, persistent theme, first-person camera, digital touch controls, settings preservation and launch order verified.");
