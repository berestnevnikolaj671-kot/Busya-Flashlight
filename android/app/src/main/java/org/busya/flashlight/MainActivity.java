package org.busya.flashlight;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.Icon;
import android.hardware.camera2.CameraManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/**
 * Native Android UI for Busya™ Flashlight.
 * Zero WebView overhead, instant Camera2 torch control, 31 languages,
 * Light/Dark theme, and one-tap home-screen widget pinning.
 */
public class MainActivity extends Activity {
    private static final String PREFS = "busya_flashlight";
    private static final String KEY_THEME_DARK = "theme_dark";
    private static final String KEY_LANG = "lang_code";
    private static final String GITHUB_URL = "https://github.com/berestnevnikolaj671-kot/Busya-Flashlight";

    private final Handler handler = new Handler(Looper.getMainLooper());
    private CameraManager cameraManager;
    private String torchCameraId;
    private boolean isDark = false;
    private boolean isTorchOn = false;
    private Translations.Lang currentLang = Translations.ALL[0];

    // UI references
    private LinearLayout rootLayout;
    private TextView langBtn;
    private FrameLayout themeBtn;
    private ImageView themeIcon;
    private ImageView flashlightIcon;
    private BeamView beamView;
    private LinearLayout powerBtn;
    private TextView powerText;
    private TextView addWidgetBtn;
    private TextView errorView;
    private View footerDivider;
    private TextView brandView;
    private TextView legalRu1;
    private TextView legalRu2;
    private TextView legalEn1;
    private TextView legalEn2;
    private TextView githubLink;

    private final CameraManager.TorchCallback torchCallback = new CameraManager.TorchCallback() {
        @Override
        public void onTorchModeChanged(String cameraId, boolean enabled) {
            if (torchCameraId == null || torchCameraId.equals(cameraId)) {
                isTorchOn = enabled;
                TorchController.saveState(MainActivity.this, enabled);
                FlashlightWidgetProvider.updateAll(MainActivity.this, enabled);
                applyUiState();
            }
        }
    };

    private int dp(float v) {
        return Math.round(TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, v, getResources().getDisplayMetrics()));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences sp = getSharedPreferences(PREFS, MODE_PRIVATE);
        isDark = sp.getBoolean(KEY_THEME_DARK, false);
        currentLang = Translations.byCode(sp.getString(KEY_LANG, "ru"));
        isTorchOn = TorchController.isOn(this);

        cameraManager = (CameraManager) getSystemService(Context.CAMERA_SERVICE);
        torchCameraId = TorchController.findTorchCameraId(this);

        buildUi();
        applyTheme();
        applyLanguage();
        applyUiState();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (cameraManager != null) {
            try {
                cameraManager.registerTorchCallback(torchCallback, handler);
            } catch (Exception ignored) {
            }
        }
        isTorchOn = TorchController.isOn(this);
        applyUiState();
    }

    @Override
    protected void onPause() {
        if (cameraManager != null) {
            try {
                cameraManager.unregisterTorchCallback(torchCallback);
            } catch (Exception ignored) {
            }
        }
        super.onPause();
    }

    private void buildUi() {
        rootLayout = new LinearLayout(this);
        rootLayout.setOrientation(LinearLayout.VERTICAL);

        // --- Header ---
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(dp(20), dp(20), dp(20), dp(12));

        langBtn = new TextView(this);
        langBtn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        langBtn.setTypeface(Typeface.DEFAULT_BOLD);
        langBtn.setPadding(dp(14), dp(9), dp(14), dp(9));
        langBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showLanguagePicker();
            }
        });
        header.addView(langBtn);

        View spacer = new View(this);
        header.addView(spacer, new LinearLayout.LayoutParams(0, 1, 1f));

        themeBtn = new FrameLayout(this);
        themeIcon = new ImageView(this);
        FrameLayout.LayoutParams iconLp = new FrameLayout.LayoutParams(dp(22), dp(22), Gravity.CENTER);
        themeBtn.addView(themeIcon, iconLp);
        themeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isDark = !isDark;
                getSharedPreferences(PREFS, MODE_PRIVATE).edit().putBoolean(KEY_THEME_DARK, isDark).apply();
                applyTheme();
                applyUiState();
            }
        });
        header.addView(themeBtn, new LinearLayout.LayoutParams(dp(44), dp(44)));

        rootLayout.addView(header, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        // --- Center Main Area ---
        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setGravity(Gravity.CENTER);
        main.setPadding(dp(20), dp(12), dp(20), dp(12));

        FrameLayout visual = new FrameLayout(this);
        beamView = new BeamView(this);
        FrameLayout.LayoutParams beamLp = new FrameLayout.LayoutParams(dp(180), dp(180), Gravity.CENTER_HORIZONTAL | Gravity.TOP);
        beamLp.topMargin = dp(122);
        visual.addView(beamView, beamLp);

        flashlightIcon = new ImageView(this);
        flashlightIcon.setImageResource(R.drawable.ic_flashlight);
        flashlightIcon.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams flLp = new FrameLayout.LayoutParams(dp(80), dp(140), Gravity.CENTER_HORIZONTAL | Gravity.TOP);
        visual.addView(flashlightIcon, flLp);

        LinearLayout.LayoutParams visLp = new LinearLayout.LayoutParams(dp(200), dp(290));
        visLp.bottomMargin = dp(32);
        main.addView(visual, visLp);

        // Power Button
        powerBtn = new LinearLayout(this);
        powerBtn.setOrientation(LinearLayout.HORIZONTAL);
        powerBtn.setGravity(Gravity.CENTER);
        powerBtn.setPadding(dp(20), dp(20), dp(20), dp(20));

        ImageView pIcon = new ImageView(this);
        pIcon.setImageResource(R.drawable.ic_power);
        LinearLayout.LayoutParams piLp = new LinearLayout.LayoutParams(dp(26), dp(26));
        piLp.setMarginEnd(dp(12));
        powerBtn.addView(pIcon, piLp);

        powerText = new TextView(this);
        powerText.setTextColor(Color.WHITE);
        powerText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
        powerText.setTypeface(Typeface.DEFAULT_BOLD);
        powerText.setLetterSpacing(0.05f);
        powerBtn.addView(powerText);

        powerBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleTorch();
            }
        });
        LinearLayout.LayoutParams btnLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        btnLp.setMarginStart(dp(20));
        btnLp.setMarginEnd(dp(20));
        main.addView(powerBtn, btnLp);

        // Compact "Add Widget" pill button
        addWidgetBtn = new TextView(this);
        addWidgetBtn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        addWidgetBtn.setTypeface(Typeface.DEFAULT_BOLD);
        addWidgetBtn.setGravity(Gravity.CENTER);
        addWidgetBtn.setPadding(dp(18), dp(10), dp(18), dp(10));
        addWidgetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                requestPinWidget();
            }
        });
        LinearLayout.LayoutParams awLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        awLp.topMargin = dp(18);
        main.addView(addWidgetBtn, awLp);

        // Error message
        errorView = new TextView(this);
        errorView.setTextColor(Color.parseColor("#FF3B30"));
        errorView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        errorView.setTypeface(Typeface.DEFAULT_BOLD);
        errorView.setGravity(Gravity.CENTER);
        errorView.setAlpha(0f);
        LinearLayout.LayoutParams errLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        errLp.topMargin = dp(12);
        main.addView(errorView, errLp);

        rootLayout.addView(main, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        // --- Footer ---
        footerDivider = new View(this);
        rootLayout.addView(footerDivider, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(1)));

        LinearLayout footer = new LinearLayout(this);
        footer.setOrientation(LinearLayout.VERTICAL);
        footer.setGravity(Gravity.CENTER_HORIZONTAL);
        footer.setPadding(dp(20), dp(22), dp(20), dp(24));

        brandView = new TextView(this);
        brandView.setText("By BusyaTM - protect your privacy");
        brandView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        brandView.setTypeface(Typeface.DEFAULT_BOLD);
        brandView.setGravity(Gravity.CENTER);
        footer.addView(brandView);

        legalRu1 = makeLegalText("Данное приложение подчиняется законам Российской Федерации.", dp(8));
        legalRu2 = makeLegalText("Все упомянутые сторонние товарные знаки принадлежат их законным владельцам.", dp(2));
        legalEn1 = makeLegalText("This application is subject to the laws of the Russian Federation.", dp(8));
        legalEn2 = makeLegalText("All mentioned third-party trademarks belong to their rightful owners.", dp(2));
        footer.addView(legalRu1);
        footer.addView(legalRu2);
        footer.addView(legalEn1);
        footer.addView(legalEn2);

        githubLink = new TextView(this);
        githubLink.setText("GitHub Repository: Busya-Flashlight");
        githubLink.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        githubLink.setTypeface(Typeface.DEFAULT_BOLD);
        githubLink.setGravity(Gravity.CENTER);
        githubLink.setPadding(dp(8), dp(12), dp(8), dp(4));
        githubLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(GITHUB_URL)));
                } catch (Exception ignored) {
                }
            }
        });
        footer.addView(githubLink);

        rootLayout.addView(footer, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        setContentView(rootLayout);
    }

    private TextView makeLegalText(String text, int topMarginPx) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        tv.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = topMarginPx;
        tv.setLayoutParams(lp);
        return tv;
    }

    private void showLanguagePicker() {
        new AlertDialog.Builder(this)
                .setItems(Translations.labels(), new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        currentLang = Translations.ALL[which];
                        getSharedPreferences(PREFS, MODE_PRIVATE).edit()
                                .putString(KEY_LANG, currentLang.code)
                                .apply();
                        applyLanguage();
                        applyUiState();
                    }
                })
                .show();
    }

    private void toggleTorch() {
        boolean next = !isTorchOn;
        boolean ok = TorchController.setTorch(this, next);
        if (ok) {
            isTorchOn = next;
            applyUiState();
        } else {
            isTorchOn = false;
            applyUiState();
            errorView.setText(currentLang.err);
            errorView.setAlpha(1f);
            handler.removeCallbacks(hideErrorRunnable);
            handler.postDelayed(hideErrorRunnable, 3000);
        }
    }

    private final Runnable hideErrorRunnable = new Runnable() {
        @Override
        public void run() {
            errorView.animate().alpha(0f).setDuration(300).start();
        }
    };

    private void requestPinWidget() {
        boolean requested = false;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            try {
                AppWidgetManager mgr = getSystemService(AppWidgetManager.class);
                if (mgr != null && mgr.isRequestPinAppWidgetSupported()) {
                    ComponentName provider = new ComponentName(this, FlashlightWidgetProvider.class);
                    Bundle extras = new Bundle();
                    extras.putParcelable(
                            AppWidgetManager.EXTRA_APPWIDGET_PREVIEW,
                            FlashlightWidgetProvider.buildViews(this, isTorchOn)
                    );
                    Intent cbIntent = new Intent(this, FlashlightWidgetProvider.class);
                    cbIntent.setAction(FlashlightWidgetProvider.ACTION_WIDGET_PINNED);
                    PendingIntent successPi = PendingIntent.getBroadcast(
                            this,
                            201,
                            cbIntent,
                            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
                    );
                    requested = mgr.requestPinAppWidget(provider, extras, successPi);
                }
            } catch (Exception ignored) {
                requested = false;
            }
        }

        if (requested) {
            Toast.makeText(
                    this,
                    "Если окно не появилось — удерживайте рабочий стол → Виджеты → Busya™ Flashlight",
                    Toast.LENGTH_LONG
            ).show();
            return;
        }

        // Fallback: offer pinned instant-toggle shortcut or app settings
        new AlertDialog.Builder(this)
                .setTitle(currentLang.addWidget)
                .setMessage(
                        "Лаунчер не дал закрепить виджет автоматически.\n\n"
                                + "Вы можете:\n"
                                + "1) Добавить ярлык переключения в 1 касание\n"
                                + "2) Или добавить виджет вручную: удерживайте пустое место на рабочем столе → Виджеты → Busya™ Flashlight"
                )
                .setPositiveButton("Ярлык", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        pinToggleShortcut();
                    }
                })
                .setNeutralButton("Настройки", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        try {
                            Intent i = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                            i.setData(Uri.parse("package:" + getPackageName()));
                            startActivity(i);
                        } catch (Exception ignored) {
                        }
                    }
                })
                .setNegativeButton("OK", null)
                .show();
    }

    private void pinToggleShortcut() {
        Intent toggleIntent = new Intent(this, TorchToggleActivity.class);
        toggleIntent.setAction("org.busya.flashlight.ACTION_SHORTCUT_TOGGLE");
        toggleIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            try {
                ShortcutManager sm = getSystemService(ShortcutManager.class);
                if (sm != null && sm.isRequestPinShortcutSupported()) {
                    ShortcutInfo info = new ShortcutInfo.Builder(this, "busya_torch_toggle")
                            .setShortLabel("Фонарик")
                            .setLongLabel("Busya™ Flashlight")
                            .setIcon(Icon.createWithResource(this, R.mipmap.ic_launcher))
                            .setIntent(toggleIntent)
                            .build();
                    boolean ok = sm.requestPinShortcut(info, null);
                    Toast.makeText(
                            this,
                            ok ? "Ярлык запрошен!" : "Разрешите создание ярлыков в настройках приложения",
                            Toast.LENGTH_LONG
                    ).show();
                    return;
                }
            } catch (Exception ignored) {
            }
        }
        Toast.makeText(this, "Добавьте виджет вручную с рабочего стола", Toast.LENGTH_LONG).show();
    }

    private void applyTheme() {
        int bg = isDark ? Color.parseColor("#000000") : Color.parseColor("#F0F2F5");
        int text = isDark ? Color.parseColor("#FFFFFF") : Color.parseColor("#1A1A1A");
        int card = isDark ? Color.parseColor("#1C1C1E") : Color.parseColor("#FFFFFF");
        int border = isDark ? Color.parseColor("#38383A") : Color.parseColor("#E5E5EA");
        int accent = isDark ? Color.parseColor("#0A84FF") : Color.parseColor("#007AFF");
        int muted = isDark ? Color.parseColor("#636366") : Color.parseColor("#8E8E93");

        rootLayout.setBackgroundColor(bg);
        footerDivider.setBackgroundColor(border);
        brandView.setTextColor(text);
        legalRu1.setTextColor(muted);
        legalRu2.setTextColor(muted);
        legalEn1.setTextColor(muted);
        legalEn2.setTextColor(muted);
        githubLink.setTextColor(accent);

        GradientDrawable langBg = new GradientDrawable();
        langBg.setColor(card);
        langBg.setCornerRadius(dp(12));
        langBg.setStroke(dp(1), border);
        langBtn.setBackground(langBg);
        langBtn.setTextColor(text);

        GradientDrawable awBg = new GradientDrawable();
        awBg.setColor(card);
        awBg.setCornerRadius(dp(16));
        awBg.setStroke(dp(1), border);
        addWidgetBtn.setBackground(awBg);
        addWidgetBtn.setTextColor(accent);

        GradientDrawable themeBg = new GradientDrawable();
        themeBg.setShape(GradientDrawable.OVAL);
        themeBg.setColor(card);
        themeBg.setStroke(dp(1), border);
        themeBtn.setBackground(themeBg);
        themeIcon.setImageResource(isDark ? R.drawable.ic_sun : R.drawable.ic_moon);

        applySystemBars(bg, !isDark);
    }

    private void applyLanguage() {
        langBtn.setText(currentLang.label);
        addWidgetBtn.setText("+ " + currentLang.addWidget);
        rootLayout.setLayoutDirection(currentLang.rtl ? View.LAYOUT_DIRECTION_RTL : View.LAYOUT_DIRECTION_LTR);
    }

    private void applyUiState() {
        int btnColor = isTorchOn
                ? Color.parseColor(isDark ? "#30D158" : "#34C759")
                : Color.parseColor(isDark ? "#FF453A" : "#FF3B30");
        GradientDrawable btnBg = new GradientDrawable();
        btnBg.setColor(btnColor);
        btnBg.setCornerRadius(dp(24));
        powerBtn.setBackground(btnBg);
        powerBtn.setElevation(dp(8));

        powerText.setText(isTorchOn ? currentLang.off : currentLang.on);

        int iconTint = isTorchOn
                ? Color.parseColor("#FFD60A")
                : Color.parseColor(isDark ? "#636366" : "#8E8E93");
        flashlightIcon.setColorFilter(iconTint);
        beamView.setBeamState(isTorchOn, isDark);
    }

    private void applySystemBars(int color, boolean lightIcons) {
        Window w = getWindow();
        if (w == null) return;
        w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        w.setStatusBarColor(color);
        w.setNavigationBarColor(color);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            WindowInsetsController ctrl = w.getInsetsController();
            if (ctrl != null) {
                int mask = WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                        | WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
                ctrl.setSystemBarsAppearance(lightIcons ? mask : 0, mask);
            }
        } else {
            int flags = w.getDecorView().getSystemUiVisibility();
            if (lightIcons) {
                flags |= View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    flags |= View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
                }
            } else {
                flags &= ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    flags &= ~View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
                }
            }
            w.getDecorView().setSystemUiVisibility(flags);
        }
    }
}
