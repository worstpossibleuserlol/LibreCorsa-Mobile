import assert from "node:assert/strict";
import { readFileSync } from "node:fs";
import { Script } from "node:vm";

const html = readFileSync(new URL("../app/src/main/assets/mobile-hub.html", import.meta.url), "utf8");
const scriptMatch = html.match(/<script>([\\s\\S]*?)<\\/script>/i);

assert.ok(scriptMatch, "mobile hub must contain its controller script");
assert.ok(html.includes('id="festival-theme"'), "mobile hub must expose the festival theme switch");
assert.ok(html.includes('id="high-fidelity"'), "mobile hub must retain the high-fidelity profile switch");
assert.ok(html.includes('data-start-drive href="/play"'), "mobile hub must retain a route into the simulator");
assert.ok(html.includes('href="/cars"') && html.includes('href="/circuits"'), "garage and circuit routes must remain available");
assert.ok(html.includes("bugesera.mobile.ui.theme"), "mobile hub must share the simulator's theme preference key");
assert.ok(html.includes("bugesera.settings.v1"), "mobile hub must keep the existing simulator settings key");

const inlineScript = scriptMatch[1];
new Script(inlineScript, { filename: "mobile-hub-inline.js" });
assert.ok(inlineScript.includes('themeButton.addEventListener("click"'), "theme switch must be interactive");
assert.ok(inlineScript.includes('window.localStorage.setItem(THEME_KEY,currentTheme)'), "theme choice must persist");

console.log("Mobile hub routes, settings controls, persistent theme switch and inline JavaScript syntax verified.");
