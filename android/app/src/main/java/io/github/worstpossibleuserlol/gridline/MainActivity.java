package io.github.worstpossibleuserlol.gridline;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

public final class MainActivity extends Activity {
    private static final String GAME_URL = "https://librecorsa.org/play";
    private static final String SAVED_WEB_STATE = "gridline.web_state";

    private FrameLayout root;
    private WebView webView;
    private ProgressBar progress;
    private TextView errorView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        getWindow().setStatusBarColor(Color.rgb(8, 9, 13));
        getWindow().setNavigationBarColor(Color.rgb(8, 9, 13));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode =
                    WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
            getWindow().setAttributes(attributes);
        }

        buildViews();
        configureWebView();
        hideSystemUi();

        Bundle savedWebState = savedInstanceState == null
                ? null
                : savedInstanceState.getBundle(SAVED_WEB_STATE);
        if (savedWebState != null && webView.restoreState(savedWebState) != null) {
            // Restore the current page and navigation history after process recreation.
        } else {
            webView.loadUrl(GAME_URL);
        }
    }

    private void buildViews() {
        root = new FrameLayout(this);
        root.setBackgroundColor(Color.rgb(8, 9, 13));

        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(8, 9, 13));
        webView.setLayerType(View.LAYER_TYPE_HARDWARE, null);
        webView.setOverScrollMode(View.OVER_SCROLL_NEVER);
        root.addView(
                webView,
                new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.MATCH_PARENT
                )
        );

        progress = new ProgressBar(
                this,
                null,
                android.R.attr.progressBarStyleHorizontal
        );
        progress.setMax(100);
        progress.setProgressTintList(ColorStateList.valueOf(Color.WHITE));
        progress.setIndeterminate(false);
        FrameLayout.LayoutParams progressParams = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                dp(3),
                Gravity.TOP
        );
        root.addView(progress, progressParams);

        errorView = new TextView(this);
        errorView.setText(
                "could not load the simulator\n\ncheck your connection and tap to retry"
        );
        errorView.setTextColor(Color.WHITE);
        errorView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        errorView.setGravity(Gravity.CENTER);
        errorView.setPadding(dp(28), dp(24), dp(28), dp(24));
        errorView.setVisibility(View.GONE);
        errorView.setOnClickListener(v -> {
            errorView.setVisibility(View.GONE);
            progress.setVisibility(View.VISIBLE);
            webView.loadUrl(GAME_URL);
        });
        root.addView(
                errorView,
                new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.MATCH_PARENT
                )
        );

        setContentView(root);
    }

    private void configureWebView() {
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            settings.setSafeBrowsingEnabled(true);
        }

        CookieManager cookies = CookieManager.getInstance();
        cookies.setAcceptCookie(true);
        cookies.setAcceptThirdPartyCookies(webView, false);

        if (BuildConfig.DEBUG) {
            WebView.setWebContentsDebuggingEnabled(true);
        }

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(
                    WebView view,
                    WebResourceRequest request
            ) {
                Uri uri = request.getUrl();
                String scheme = uri.getScheme();

                if ("about".equalsIgnoreCase(scheme)) {
                    return false;
                }

                if (GameHostPolicy.isAllowedHost(uri.getHost())) {
                    if ("https".equalsIgnoreCase(scheme)) {
                        return false;
                    }
                    if ("http".equalsIgnoreCase(scheme)) {
                        view.loadUrl(uri.buildUpon().scheme("https").build().toString());
                    }
                    return true;
                }

                if (request.isForMainFrame()) {
                    openExternal(uri);
                    return true;
                }
                return false;
            }

            @Override
            public void onPageStarted(WebView view, String url, android.graphics.Bitmap favicon) {
                progress.setProgress(0);
                progress.setVisibility(View.VISIBLE);
                errorView.setVisibility(View.GONE);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                progress.setVisibility(View.GONE);
                errorView.setVisibility(View.GONE);
            }

            @Override
            public void onReceivedError(
                    WebView view,
                    WebResourceRequest request,
                    android.webkit.WebResourceError error
            ) {
                if (request.isForMainFrame()) {
                    showLoadError();
                }
            }

            @Override
            public void onReceivedHttpError(
                    WebView view,
                    WebResourceRequest request,
                    android.webkit.WebResourceResponse response
            ) {
                if (request.isForMainFrame() && response.getStatusCode() >= 400) {
                    showLoadError();
                }
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                progress.setProgress(newProgress);
                if (newProgress >= 100) {
                    progress.setVisibility(View.GONE);
                } else {
                    progress.setVisibility(View.VISIBLE);
                }
            }
        });
    }

    private void openExternal(Uri uri) {
        if (!"https".equalsIgnoreCase(uri.getScheme())
                && !"mailto".equalsIgnoreCase(uri.getScheme())) {
            Toast.makeText(this, "blocked an unsupported link", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, uri));
        } catch (ActivityNotFoundException ignored) {
            Toast.makeText(this, "no app can open this link", Toast.LENGTH_SHORT).show();
        }
    }

    private void showLoadError() {
        progress.setVisibility(View.GONE);
        errorView.setVisibility(View.VISIBLE);
    }

    private void hideSystemUi() {
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    /**
     * Small native quick menu for actions that should remain reachable even while the game is full-screen.
     * Game settings are written to the upstream browser storage schema, then the page reloads so the normal
     * upstream settings parser applies them. No parallel steering, rendering or physics implementation is added.
     */
    private void showAppMenu() {
        final String[] actions = {
                "resume game",
                "graphics profile",
                "first-person camera",
                "about",
                "exit"
        };
        new AlertDialog.Builder(this)
                .setTitle("Gridline Mobile")
                .setItems(actions, (dialog, which) -> {
                    switch (which) {
                        case 0:
                            dialog.dismiss();
                            break;
                        case 1:
                            showGraphicsDialog();
                            break;
                        case 2:
                            showCameraDialog();
                            break;
                        case 3:
                            showAboutDialog();
                            break;
                        case 4:
                            finish();
                            break;
                        default:
                            dialog.dismiss();
                    }
                })
                .show();
    }

    private void showGraphicsDialog() {
        final String[] profiles = {
                "high fidelity — fixed high preset",
                "balanced — medium with adaptive quality",
                "default mobile — medium with adaptive quality"
        };
        new AlertDialog.Builder(this)
                .setTitle("graphics profile")
                .setItems(profiles, (dialog, which) -> {
                    switch (which) {
                        case 0:
                            applyGameSettings(
                                    "{graphics:{quality:'high',autoQuality:false,renderScale:1,sharpen:true,maxVisibleCars:'auto'}}",
                                    "high fidelity selected"
                            );
                            break;
                        case 1:
                            applyGameSettings(
                                    "{graphics:{quality:'medium',autoQuality:true,sharpen:true,maxVisibleCars:'auto'}}",
                                    "balanced graphics selected"
                            );
                            break;
                        case 2:
                            applyGameSettings(
                                    "{quality:'medium',autoQuality:true,sharpen:true,maxVisibleCars:'auto'}",
                                    "default mobile graphics selected"
                            );
                            break;
                        default:
                            dialog.dismiss();
                    }
                })
                .setNegativeButton("cancel", null)
                .show();
    }

    private void showCameraDialog() {
        final String[] cameras = {
                "cockpit — driver's-eye view",
                "dash — over-wheel view",
                "chase — follow camera"
        };
        new AlertDialog.Builder(this)
                .setTitle("default driving camera")
                .setItems(cameras, (dialog, which) -> {
                    switch (which) {
                        case 0:
                            applyGameSettings("{camera:'cockpit'}", "cockpit camera selected");
                            break;
                        case 1:
                            applyGameSettings("{camera:'dash'}", "dash camera selected");
                            break;
                        case 2:
                            applyGameSettings("{camera:'chase'}", "chase camera selected");
                            break;
                        default:
                            dialog.dismiss();
                    }
                })
                .setNegativeButton("cancel", null)
                .show();
    }

    /**
     * Apply a small, fixed JavaScript object literal to the documented upstream settings object.
     * Only constants authored in this class are passed here; user text is never interpolated into JavaScript.
     */
    private void applyGameSettings(String patch, String successMessage) {
        if (webView == null || !isOnGameOrigin()) {
            Toast.makeText(this, "open the simulator before changing game settings", Toast.LENGTH_SHORT).show();
            return;
        }

        String script =
                "(function(){"
                        + "try{"
                        + "const key='bugesera.settings.v1';"
                        + "const raw=window.localStorage.getItem(key);"
                        + "let settings={};"
                        + "if(raw){settings=JSON.parse(raw);"
                        + "if(!settings||typeof settings!=='object'||Array.isArray(settings))return false;}"
                        + "const patch=" + patch + ";"
                        + "if(Object.prototype.hasOwnProperty.call(patch,'graphics')){"
                        + "settings.graphics=Object.assign({},settings.graphics||{},patch.graphics);"
                        + "}"
                        + "if(Object.prototype.hasOwnProperty.call(patch,'camera')){settings.camera=patch.camera;}"
                        + "window.localStorage.setItem(key,JSON.stringify(settings));"
                        + "window.localStorage.setItem('bugesera.auto_quality_on_v2','1');"
                        + "return true;"
                        + "}catch(error){return false;}"
                        + "})()";

        webView.evaluateJavascript(script, value -> {
            if ("true".equals(value)) {
                Toast.makeText(this, successMessage + " — reloading game", Toast.LENGTH_SHORT).show();
                webView.postDelayed(() -> {
                    if (webView != null) webView.reload();
                }, 250);
            } else {
                Toast.makeText(this, "could not save game settings", Toast.LENGTH_LONG).show();
            }
        });
    }

    private boolean isOnGameOrigin() {
        if (webView == null || webView.getUrl() == null) return false;
        Uri uri = Uri.parse(webView.getUrl());
        return "https".equalsIgnoreCase(uri.getScheme())
                && GameHostPolicy.isAllowedHost(uri.getHost());
    }

    private void showAboutDialog() {
        String copy = "unofficial online client. the simulator and its driving controls are served by the upstream website.\n\nPowered by LibreCorsa";
        SpannableString notice = new SpannableString(copy);
        String attribution = "Powered by LibreCorsa";
        int start = copy.indexOf(attribution);
        if (start >= 0) {
            notice.setSpan(
                    new URLSpan("https://librecorsa.org"),
                    start,
                    start + attribution.length(),
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            );
        }

        TextView message = new TextView(this);
        message.setText(notice);
        message.setTextColor(Color.WHITE);
        message.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        message.setMovementMethod(LinkMovementMethod.getInstance());
        message.setPadding(dp(24), dp(18), dp(24), dp(8));

        new AlertDialog.Builder(this)
                .setTitle("Gridline Mobile")
                .setView(message)
                .setNegativeButton("exit", (dialog, which) -> finish())
                .setPositiveButton("resume", (dialog, which) -> dialog.dismiss())
                .show();
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            showAppMenu();
        }
    }

    @Override
    protected void onPause() {
        if (webView != null) {
            // The upstream touch HUD listens for window blur and releases held pointer inputs.
            webView.evaluateJavascript(
                    "window.dispatchEvent(new Event('blur'));",
                    null
            );
            webView.onPause();
        }
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (webView != null) {
            webView.onResume();
        }
        hideSystemUi();
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            hideSystemUi();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        if (webView != null) {
            Bundle webState = new Bundle();
            webView.saveState(webState);
            outState.putBundle(SAVED_WEB_STATE, webState);
        }
        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.stopLoading();
            webView.setWebChromeClient(null);
            webView.setWebViewClient(new WebViewClient());
            root.removeView(webView);
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }
}
