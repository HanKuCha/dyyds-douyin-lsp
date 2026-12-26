package com.ss.android.ugc.awemes;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import org.simpleframework.xml.strategy.Name;
import yyds.ᛱᛴᲀᲁ;
import yyds.ᛱᛴᲇᛴ;
import yyds.ᛱᛵᲁᲇ;
import yyds.ᛱᛶᛵᛷ;
import yyds.ᛱᲇᲇᲈ;
import yyds.ᛱᲈᛶ;
import yyds.ᛲᛱᲀᛲ;
import yyds.ᛲᛳᛳᛵ;
import yyds.ᛲᛴᲈᛱ;
import yyds.ᛲᛵᛲᲀ;
import yyds.ᛲᛷᛷᲈ;
import yyds.ᛲᛸᛸᛲ;
import yyds.ᛲᲀᛴᛷ;
import yyds.ᛲᲀᲇᛴ;
import yyds.ᛲᲈᛴᛵ;
import yyds.ᛳᛲᲀᲁ;
import yyds.ᛳᛵᲁᲈ;
import yyds.ᛳᛷᛸ;
import yyds.ᛳᲈᛶᲀ;
import yyds.ᛴᛲᛱ;
import yyds.ᛴᛳᛲᛶ;
import yyds.ᛴᲀᲈᲀ;
import yyds.ᛴᲇᛴᛶ;
import yyds.ᛵᛴᛲᛷ;
import yyds.ᛵᛷᛶ;
import yyds.ᛵᲇᛴᲇ;
import yyds.ᛵᲈᲀᛷ;
import yyds.ᛶᛱᛳᛴ;
import yyds.ᛶᛳᛲᲇ;
import yyds.ᛶᛵᲀᛱ;
import yyds.ᛶᛷᛶᛵ;
import yyds.ᛶᛸᲁᲈ;
import yyds.ᛶᲀᛸᛱ;
import yyds.ᛶᲁᛵᛷ;
import yyds.ᛶᲇᛸᛵ;
import yyds.ᛷᛶᲈᛳ;
import yyds.ᛷᛷᛶᛶ;
import yyds.ᛷᛸᛶᛴ;
import yyds.ᛷᛸᛷᲀ;
import yyds.ᛷᲀᛲᛶ;
import yyds.ᛷᲀᛶᲇ;
import yyds.ᛸᛲᲁᲀ;
import yyds.ᛸᛴᛴᲈ;
import yyds.ᛸᛴᲀᲈ;
import yyds.ᛸᛵᛱᛱ;
import yyds.ᛸᛵᛵᛷ;
import yyds.ᛸᲁᛴᛵ;
import yyds.ᛸᲈ;
import yyds.ᛸᲈᛲᲀ;
import yyds.ᲀᛱᛶ;
import yyds.ᲀᛱᲀ;
import yyds.ᲀᛵᛴᛶ;
import yyds.ᲀᲇᲈᲇ;
import yyds.ᲀᲈᛸᛳ;
import yyds.ᲁᛱᛴᛵ;
import yyds.ᲁᛱᛶᛷ;
import yyds.ᲁᛱᛸᛱ;
import yyds.ᲁᛱᲀᲈ;
import yyds.ᲁᛴᛸᛱ;
import yyds.ᲁᛵᛶᛵ;
import yyds.ᲁᛶᛳᲈ;
import yyds.ᲁᛷᛲᛴ;
import yyds.ᲁᲀᛱᲀ;
import yyds.ᲇᛳᲁᛶ;
import yyds.ᲇᛴᛸᲇ;
import yyds.ᲇᛶᛲ;
import yyds.ᲇᛶᛳᲀ;
import yyds.ᲇᛶᲀᛵ;
import yyds.ᲇᛸᛴᲇ;
import yyds.ᲇᲀᛷᛶ;
import yyds.ᲈᛱᛶᛱ;
import yyds.ᲈᛴᛱᛵ;
import yyds.ᲈᛷᛱᛷ;
import yyds.ᲈᲀᛳᛷ;
import yyds.ᲈᲈᲁᲀ;
import yyds.ᲈᲈᲇᛲ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class MainActivity extends Activity implements ᛵᲈᲀᛷ {
    public static final List ᛴᛸᲁᛷ = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(new ᛷᲀᛶᲇ(-15818898, "emerald", -2856184, "翡翠绿", "清新自然 · 默认之选"), new ᛷᲀᛶᲇ(-13664019, "ocean", -878262, "深海蓝", "沉稳深邃 · 治愈系"), new ᛷᲀᛶᲇ(-7643914, "violet", -757066, "魅影紫", "神秘优雅 · 浪漫调"), new ᛷᲀᛶᲇ(-119723, "flame", -38091, "炽焰红", "热情张扬 · 抖音红"), new ᛷᲀᛶᲇ(-3562969, "gold", -10790042, "曜金黑", "低调奢华 · 质感派"));
    public ᛶᛵᲀᛱ ᛱᛸᛷᛸ;
    public ᲇᛶᲀᛵ ᛲᛴᲁᛷ;
    public View ᛲᲀᛳᛶ;
    public TextView ᛳᲈᲁᛲ;
    public ᲇᛶᛳᲀ ᛵᛱᛲᛴ;
    public TextView ᛵᛷᛶ;
    public volatile int ᛵᛸᛵᛴ;
    public FrameLayout ᛵᲇᛴᲇ;
    public Switch ᛶᛱᛳᛸ;
    public ᛳᛲᲀᲁ ᛶᛲᲁᲀ;
    public volatile boolean ᛶᛵ;
    public Thread ᛶᲈᛸ;
    public boolean ᛷᲀᛴᛱ;
    public ᛶᛱᛳᛴ ᛷᲈᛸᲀ;
    public ᛶᲇᛸᛵ ᛸᛳᛱᛷ;
    public TextView ᛸᛳᛶᲁ;
    public LinearLayout ᛸᛴᲈᛳ;
    public ᛶᛱᛳᛴ ᲀᛵᛵᲁ;
    public int ᲀᲈᛳᲁ;
    public boolean ᲁᛱᲀᲈ;
    public ᛱᛴᲇᛴ ᲁᛱᲇᛳ;
    public LinearLayout ᲁᛵᲀᛵ;
    public ᲈᛷᛱᛷ ᲁᲈᛳᛸ;
    public LinearLayout ᲁᲈᲁᛶ;
    public Set ᲇᛵᲀᛷ;
    public boolean ᲇᲀᛴᛸ;
    public TextView ᲇᲈᛱᛵ;
    public TextView ᲇᲈᛷᲈ;
    public ᲀᲈᛸᛳ ᲈᛴᛱᲇ;
    public View ᲈᛶᛱᛳ;
    public final AtomicLong ᛴᛱᛲᛵ = new AtomicLong(0);
    public final ExecutorService ᛲᛲᛸᲈ = Executors.newSingleThreadExecutor();
    public ᛷᲀᛶᲇ ᲁᛵᛵᛶ = (ᛷᲀᛶᲇ) ᛴᛸᲁᛷ.get(0);
    public final ᲇᛴᛸᲇ ᛶᛲᲈᲈ = new ᲇᛴᛸᲇ(this);
    public final ᛷᲀᛲᛶ ᲇᛱᲈᛵ = new ᛷᲀᛲᛶ(new ᛲᛴᲈᛱ(this, 5));
    public final ᛸᛵᛵᛷ ᲁᛳᛵᲀ = new ᛸᛵᛵᛷ(this, 1);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
    static final class ᛶᛴᛵᲁ {

        @ᛲᛱᲀᛲ(alternate = {Name.MARK}, value = "packageName")
        private final String ᛶᛴᛵᲁ = "";

        @ᛲᛱᲀᛲ(alternate = {"versionCode"}, value = "updateVersionCode")
        private final String ᲈᛵᲇᛶ = "";

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ᛶᛴᛵᲁ)) {
                return false;
            }
            ᛶᛴᛵᲁ r5 = (ᛶᛴᛵᲁ) obj;
            return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
        }

        public final int hashCode() {
            return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AdaptedVersion(packageName=");
            ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -1337002389147648L);
            return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᲈᛵᲇᛶ, ')');
        }

        public final String ᛶᛴᛵᲁ() {
            return this.ᛶᛴᛵᲁ;
        }

        public final String ᲈᛵᲇᛶ() {
            return this.ᲈᛵᲇᛶ;
        }
    }

    private final boolean isLauncherIconShowing() {
        Object objValueOf;
        try {
            int componentEnabledSetting = getPackageManager().getComponentEnabledSetting((ComponentName) this.ᲇᛱᲈᛵ.getValue());
            objValueOf = Boolean.valueOf((componentEnabledSetting == 2 || componentEnabledSetting == 3 || componentEnabledSetting == 4) ? false : true);
        } catch (Throwable th) {
            objValueOf = new ᛴᲇᛴᛶ(th);
        }
        Object obj = Boolean.TRUE;
        if (objValueOf instanceof ᛴᲇᛴᛶ) {
            objValueOf = obj;
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    public static int ᛲᲀᛳᛶ(MainActivity mainActivity) {
        int i = mainActivity.ᛷᲀᛴᛱ(true);
        mainActivity.getClass();
        return (Math.max(ᲇᛵᲀᛷ(-1), ᲇᛵᲀᛷ(i)) + 0.05d) / (Math.min(ᲇᛵᲀᛷ(-1), ᲇᛵᲀᛷ(i)) + 0.05d) >= (Math.max(ᲇᛵᲀᛷ(-15261654), ᲇᛵᲀᛷ(i)) + 0.05d) / (Math.min(ᲇᛵᲀᛷ(-15261654), ᲇᛵᲀᛷ(i)) + 0.05d) ? -1 : -15261654;
    }

    public static final GradientDrawable ᛴᛱᛲᛵ(int i, MainActivity mainActivity) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(mainActivity.ᛵᛷᛶ(13));
        gradientDrawable.setSize(mainActivity.ᛲᛴᲁᛷ(48), mainActivity.ᛲᛴᲁᛷ(26));
        return gradientDrawable;
    }

    public static GradientDrawable ᛶᲈᛸ(int i, float f, Integer num, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(f);
        if (num != null && i2 > 0) {
            gradientDrawable.setStroke(i2, num.intValue());
        }
        return gradientDrawable;
    }

    public static int ᛸᛲᛵᲁ(float f, int i, int i2) {
        float f2 = 1.0f - f;
        return (((int) ((((i2 >> 16) & 255) * f2) + (((i >> 16) & 255) * f))) << 16) | (-16777216) | (((int) ((((i2 >> 8) & 255) * f2) + (((i >> 8) & 255) * f))) << 8) | ((int) (((i2 & 255) * f2) + ((i & 255) * f)));
    }

    public static int ᲀᛵᛵᲁ(int i, int i2) {
        return Color.argb(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i2, 0, 255), Color.red(i), Color.green(i), Color.blue(i));
    }

    public static final double ᲀᲈᛳᲁ(int i) {
        double d = ((double) i) / 255.0d;
        return d <= 0.03928d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
    }

    public static double ᲇᛵᲀᛷ(int i) {
        return (ᲀᲈᛳᲁ(Color.blue(i)) * 0.0722d) + (ᲀᲈᛳᲁ(Color.green(i)) * 0.7152d) + (ᲀᲈᛳᲁ(Color.red(i)) * 0.2126d);
    }

    public static ᛴᛲᛱ ᲈᛴᛱᲇ() {
        return new ᛴᛲᛱ("正在读取应用", "正在扫描已安装应用并匹配模块适配列表。", null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r22v0, types: [android.app.Activity, android.content.Context, com.ss.android.ugc.awemes.MainActivity, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v16, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r8v13, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r9v4, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object next;
        ᲀᲈᛸᛳ r5;
        List list = ᛴᛸᲁᛷ;
        super.onCreate(bundle);
        byte b = 2;
        ᛱᲇᲇᲈ.ᲁᲈᛳᛸ = 2;
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            Log.e(">>>", "DialogX.init: 初始化异常，context 为 null 或未初始化，详情请查看 https://github.com/kongzue/DialogX/wiki");
        } else {
            ᛱᲇᲇᲈ.ᛶᛴᛵᲁ = new WeakReference(applicationContext);
            ᛱᛴᲀᲁ.ᛶᛱᛳᛸ(applicationContext);
        }
        getWindow().addFlags(8192);
        if (Build.VERSION.SDK_INT >= 33) {
            setRecentsScreenshotEnabled(false);
        }
        String string = getPreferences(0).getString("app_theme", null);
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ᛷᲀᛶᲇ) next).ᛶᛴᛵᲁ.equals(string));
        ᛷᲀᛶᲇ r7 = (ᛷᲀᛶᲇ) next;
        if (r7 == null) {
            r7 = (ᛷᲀᛶᲇ) list.get(0);
        }
        this.ᲁᛵᛵᛶ = r7;
        int i = Build.VERSION.SDK_INT;
        ᲈᲀᛳᛷ.ᛶᛱᛳᛸ(getWindow(), i >= 31);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        getWindow().setStatusBarContrastEnforced(false);
        getWindow().setNavigationBarContrastEnforced(false);
        Window window = getWindow();
        ᛸᛴᲀᲈ r9 = new ᛸᛴᲀᲈ(getWindow().getDecorView());
        ᲁᛱᛸᛱ r8 = Build.VERSION.SDK_INT >= 35 ? new ᛲᛳᛳᛵ(window, r9) : new ᲁᛱᛸᛱ(window, r9);
        r8.ᲈᛵᲇᛶ(!ᛸᛳᛶᲁ());
        r8.ᛶᛴᛵᲁ(!ᛸᛳᛶᲁ());
        ᲇᛴᛸᲇ r10 = this.ᛶᛲᲈᲈ;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, ᛲᛴᲁᛷ(8), 0, 0);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.ᲁᲈᲁᛶ = linearLayout;
        linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ᛱᲈᛶ(this, (byte) 3));
        LinearLayout linearLayout2 = this.ᲁᲈᲁᛶ;
        if (linearLayout2 == null) {
            linearLayout2 = null;
        }
        ᲇᛳᲁᛶ r11 = new ᲇᛳᲁᛶ(this);
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(linearLayout2, r11);
        LinearLayout linearLayout3 = this.ᲁᲈᲁᛶ;
        if (linearLayout3 == null) {
            linearLayout3 = null;
        }
        linearLayout3.requestApplyInsets();
        LinearLayout linearLayout4 = this.ᲁᲈᲁᛶ;
        ?? r12 = linearLayout4;
        if (linearLayout4 == null) {
            r12 = 0;
        }
        ?? linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(1);
        linearLayout5.setPadding(ᛲᛴᲁᛷ(14), ᛲᛴᲁᛷ(14), ᛲᛴᲁᛷ(14), ᛲᛴᲁᛷ(12));
        linearLayout5.setBackground(ᛳᲈᲁᛲ());
        linearLayout5.setElevation(0.0f);
        linearLayout5.setTranslationZ(0.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = ᛲᛴᲁᛷ(12);
        layoutParams.rightMargin = ᛲᛴᲁᛷ(12);
        layoutParams.bottomMargin = ᛲᛴᲁᛷ(4);
        linearLayout5.setLayoutParams(layoutParams);
        this.ᛸᛴᲈᛳ = linearLayout5;
        ?? linearLayout6 = new LinearLayout(this);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(16);
        ?? frameLayout = new FrameLayout(this);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(ᛲᛴᲁᛷ(46), ᛲᛴᲁᛷ(46)));
        frameLayout.setBackground(ᲇᲈᛷᲈ());
        frameLayout.setElevation(0.0f);
        this.ᛵᲇᛴᲇ = frameLayout;
        ImageView imageView = new ImageView(this);
        imageView.setImageDrawable(getApplicationInfo().loadIcon(getPackageManager()));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(ᛲᛴᲁᛷ(36), ᛲᛴᲁᛷ(36));
        layoutParams2.gravity = 17;
        imageView.setLayoutParams(layoutParams2);
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(new ᲈᛱᛶᛱ(this, (byte) 3));
        imageView.setClickable(true);
        imageView.setFocusable(true);
        TypedValue typedValue = new TypedValue();
        imageView.getContext().getTheme().resolveAttribute(R.attr.selectableItemBackgroundBorderless, typedValue, true);
        imageView.setForeground(imageView.getContext().getDrawable(typedValue.resourceId));
        imageView.setOnClickListener(new ᛸᛵᛱᛱ(this, imageView, (byte) 0));
        frameLayout.addView(imageView);
        linearLayout6.addView(frameLayout);
        LinearLayout linearLayout7 = new LinearLayout(this);
        linearLayout7.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams3.leftMargin = ᛲᛴᲁᛷ(10);
        linearLayout7.setLayoutParams(layoutParams3);
        TextView textView = new TextView(this);
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-407365307863040L));
        textView.setTextSize(18.0f);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView.setTypeface(typeface);
        textView.setTextColor(ᛸᛳᛱᛷ(1711669495));
        textView.setOnLongClickListener(new ᛴᲀᲈᲀ(this, b));
        linearLayout7.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-407386782699520L));
        textView2.setTextSize(11.0f);
        textView2.setTextColor(ᛸᛳᛱᛷ(1711669509));
        textView2.setPadding(0, ᛲᛴᲁᛷ(4), 0, 0);
        textView2.setMaxLines(2);
        textView2.setLineSpacing(ᛵᛷᛶ(1), 1.0f);
        this.ᲇᲈᛱᛵ = textView2;
        linearLayout7.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setText("模块版本  261223130608");
        textView3.setTextSize(10.5f);
        textView3.setTextColor(ᛸᛳᛱᛷ(1711669509));
        textView3.setPadding(0, ᛲᛴᲁᛷ(3), 0, 0);
        textView3.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView3.setEllipsize(truncateAt);
        this.ᛸᛳᛶᲁ = textView3;
        linearLayout7.addView(textView3);
        linearLayout6.addView(linearLayout7);
        linearLayout5.addView(linearLayout6);
        LinearLayout linearLayout8 = new LinearLayout(this);
        linearLayout8.setOrientation(0);
        linearLayout8.setGravity(16);
        linearLayout8.setPadding(ᛲᛴᲁᛷ(11), ᛲᛴᲁᛷ(10), ᛲᛴᲁᛷ(11), ᛲᛴᲁᛷ(10));
        linearLayout8.setBackground(ᛶᛲᲁᲀ(ᛷᲀᛴᛱ(true)));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = ᛲᛴᲁᛷ(9);
        linearLayout8.setLayoutParams(layoutParams4);
        this.ᲁᛵᲀᛵ = linearLayout8;
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(ᛲᛴᲁᛷ(3), ᛲᛴᲁᛷ(30));
        layoutParams5.rightMargin = ᛲᛴᲁᛷ(9);
        view.setLayoutParams(layoutParams5);
        view.setBackground(ᛶᲈᛸ(ᛷᲀᛴᛱ(true), ᛵᛷᛶ(999), null, 0));
        this.ᲈᛶᛱᛳ = view;
        linearLayout8.addView(view);
        TextView textView4 = new TextView(this);
        textView4.setTextSize(11.0f);
        textView4.setTextColor(ᛸᛳᛱᛷ(1711669509));
        textView4.setLineSpacing(ᛵᛷᛶ(2), 1.05f);
        textView4.setMaxLines(2);
        textView4.setEllipsize(truncateAt);
        textView4.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.ᛵᛷᛶ = textView4;
        linearLayout8.addView(textView4);
        linearLayout5.addView(linearLayout8);
        int i2 = ᛲᛴᲁᛷ(12);
        int i3 = ᛲᛴᲁᛷ(12);
        View view2 = new View(this);
        view2.setBackgroundColor(ᛸᛳᛱᛷ(1711669366));
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, ᛲᛴᲁᛷ(1));
        layoutParams6.topMargin = i2;
        layoutParams6.bottomMargin = i3;
        view2.setLayoutParams(layoutParams6);
        linearLayout5.addView(view2);
        ?? linearLayout9 = new LinearLayout(this);
        linearLayout9.setOrientation(0);
        linearLayout9.setGravity(16);
        LinearLayout linearLayout10 = new LinearLayout(this);
        linearLayout10.setOrientation(1);
        linearLayout10.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView5 = new TextView(this);
        textView5.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-407867819036672L));
        textView5.setTextSize(14.0f);
        textView5.setTypeface(typeface);
        textView5.setTextColor(ᛸᛳᛱᛷ(1711669495));
        linearLayout10.addView(textView5);
        TextView textView6 = new TextView(this);
        textView6.setTextSize(12.0f);
        textView6.setTextColor(ᛸᛳᛱᛷ(1711669509));
        textView6.setPadding(0, ᛲᛴᲁᛷ(4), 0, 0);
        this.ᲇᲈᛷᲈ = textView6;
        linearLayout10.addView(textView6);
        Switch r6 = new Switch(this);
        r6.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-407988078120960L));
        r6.setThumbDrawable(r6.getResources().getDrawable(1711800754, getTheme()));
        r6.setTrackDrawable(ᲇᛸᛵᛶ());
        r6.setSplitTrack(false);
        r6.setPadding(ᛲᛴᲁᛷ(12), 0, 0, 0);
        r6.setOnCheckedChangeListener(new ᛲᲀᛴᛷ(this, (byte) 3));
        this.ᛶᛱᛳᛸ = r6;
        linearLayout9.addView(linearLayout10);
        Switch r4 = this.ᛶᛱᛳᛸ;
        if (r4 == null) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-407992373088256L);
            r4 = null;
        }
        linearLayout9.addView(r4);
        linearLayout5.addView(linearLayout9);
        ᛶᛵ();
        r12.addView(linearLayout5);
        LinearLayout linearLayout11 = this.ᲁᲈᲁᛶ;
        ?? r2 = linearLayout11;
        if (linearLayout11 == null) {
            r2 = 0;
        }
        ?? linearLayout12 = new LinearLayout(this);
        linearLayout12.setOrientation(0);
        linearLayout12.setGravity(16);
        linearLayout12.setPadding(ᛲᛴᲁᛷ(16), ᛲᛴᲁᛷ(4), ᛲᛴᲁᛷ(16), ᛲᛴᲁᛷ(8));
        linearLayout12.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout13 = new LinearLayout(this);
        linearLayout13.setOrientation(1);
        linearLayout13.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView7 = new TextView(this);
        textView7.setText("适配应用");
        textView7.setTextSize(15.0f);
        textView7.setTypeface(typeface);
        textView7.setTextColor(ᛸᛳᛱᛷ(1711669495));
        linearLayout13.addView(textView7);
        TextView textView8 = new TextView(this);
        textView8.setText("正在读取…");
        textView8.setTextSize(11.0f);
        textView8.setTextColor(ᛸᛳᛱᛷ(1711669509));
        textView8.setPadding(0, ᛲᛴᲁᛷ(2), 0, 0);
        textView8.setMaxLines(1);
        textView8.setEllipsize(truncateAt);
        this.ᛳᲈᲁᛲ = textView8;
        linearLayout13.addView(textView8);
        linearLayout12.addView(linearLayout13);
        FrameLayout frameLayout2 = new FrameLayout(this);
        frameLayout2.setLayoutParams(new LinearLayout.LayoutParams(ᛲᛴᲁᛷ(48), ᛲᛴᲁᛷ(48)));
        frameLayout2.setClickable(true);
        frameLayout2.setFocusable(true);
        frameLayout2.setContentDescription("选择主题");
        View view3 = new View(this);
        view3.setBackground(ᲁᛵᛵᛶ());
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(ᛲᛴᲁᛷ(30), ᛲᛴᲁᛷ(30));
        layoutParams7.gravity = 17;
        view3.setLayoutParams(layoutParams7);
        view3.setImportantForAccessibility(2);
        this.ᛲᲀᛳᛶ = view3;
        frameLayout2.addView(view3);
        frameLayout2.setOnClickListener(new ᛵᲇᛴᲇ(this, (byte) 9));
        linearLayout12.addView(frameLayout2);
        r2.addView(linearLayout12);
        ᛶᲇᛸᛵ r3 = new ᛶᲇᛸᛵ(this, null);
        r3.setAdapter(r10);
        r3.setOverScrollMode(2);
        r3.setClipToPadding(false);
        r3.setItemAnimator(null);
        r3.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.ᛸᛳᛱᛷ = r3;
        r3.addOnLayoutChangeListener(new ᛳᛷᛸ(this, (byte) 2));
        ᲇᛶᛳᲀ r13 = this.ᛵᛱᛲᛴ;
        if (r13 != null) {
            r13.ᛶᛴᛵᲁ(null);
        }
        ᛶᲇᛸᛵ r14 = this.ᛸᛳᛱᛷ;
        if (r14 == null) {
            r14 = null;
        }
        ArrayList arrayList = r14.ᲈᛵᛷᛶ;
        if (arrayList != null) {
            arrayList.clear();
        }
        ᛶᲇᛸᛵ r15 = this.ᛸᛳᛱᛷ;
        if (r15 == null) {
            r15 = null;
        }
        r15.setLayoutManager(new LinearLayoutManager(0));
        ᲇᛶᛳᲀ r16 = this.ᛵᛱᛲᛴ;
        if (r16 == null) {
            r16 = new ᲇᛶᛳᲀ();
            this.ᛵᛱᛲᛴ = r16;
        }
        ᛶᲇᛸᛵ r17 = this.ᛸᛳᛱᛷ;
        if (r17 == null) {
            r17 = null;
        }
        r16.ᛶᛴᛵᲁ(r17);
        ᛶᲇᛸᛵ r18 = this.ᛸᛳᛱᛷ;
        if (r18 == null) {
            r18 = null;
        }
        r18.ᛸᛳᛱᛷ(this.ᲁᛳᛵᲀ);
        ᛶᛴᛵᲁ();
        ᛶᲇᛸᛵ r19 = this.ᛸᛳᛱᛷ;
        if (r19 == null) {
            r19 = null;
        }
        r19.ᛶᛵᛵᛷ(0);
        ᛶᲇᛸᛵ r20 = this.ᛸᛳᛱᛷ;
        if (r20 == null) {
            r20 = null;
        }
        r20.setAdapter(r10);
        LinearLayout linearLayout14 = this.ᲁᲈᲁᛶ;
        if (linearLayout14 == null) {
            linearLayout14 = null;
        }
        ᛶᲇᛸᛵ r21 = this.ᛸᛳᛱᛷ;
        if (r21 == null) {
            r21 = null;
        }
        linearLayout14.addView(r21);
        r10.ᲁᲈᲁᛶ(ᲈᛴᛱᲇ());
        ᛱᛴᲇᛴ r22 = new ᛱᛴᲇᛴ(this);
        r22.setAccentColor(ᛷᲀᛴᛱ(true));
        r22.setImportantForAccessibility(2);
        r22.setClickable(false);
        r22.setAlpha(0.4f);
        this.ᲁᛱᲇᛳ = r22;
        ᛳᛲᲀᲁ r23 = new ᛳᛲᲀᲁ(this);
        r23.setAccentColor(ᛷᲀᛴᛱ(true));
        r23.setImportantForAccessibility(2);
        r23.setClickable(false);
        r23.setAlpha(0.15f);
        this.ᛶᛲᲁᲀ = r23;
        ᛶᛱᛳᛴ r24 = new ᛶᛱᛳᛴ(this, (byte) 0);
        r24.ᛲᛲᛸᲈ = ᛵᛱᛲᛴ();
        r24.ᛶᛴᛵᲁ();
        r24.invalidate();
        r24.setImportantForAccessibility(2);
        r24.setClickable(false);
        this.ᛷᲈᛸᲀ = r24;
        ᲇᛶᲀᛵ r25 = new ᲇᛶᲀᛵ(this);
        r25.setAccentColor(ᛷᲀᛴᛱ(true));
        r25.setImportantForAccessibility(2);
        r25.setClickable(false);
        r25.setAlpha(0.6f);
        this.ᛲᛴᲁᛷ = r25;
        ᛶᛱᛳᛴ r26 = new ᛶᛱᛳᛴ(this, (byte) 1);
        r26.ᛲᛲᛸᲈ = ᛵᛱᛲᛴ();
        r26.setImportantForAccessibility(2);
        r26.setClickable(false);
        this.ᲀᛵᛵᲁ = r26;
        ᲈᛷᛱᛷ r27 = new ᲈᛷᛱᛷ(this);
        r27.setImportantForAccessibility(2);
        r27.setClickable(false);
        this.ᲁᲈᛳᛸ = r27;
        ViewGroup frameLayout3 = new FrameLayout(this);
        int i4 = ᛸᛳᛱᛷ(1711669522);
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ᛸᛲᛵᲁ(0.04f, ᛷᲀᛴᛱ(true), i4), i4, i4}));
        ᛱᛴᲇᛴ r28 = this.ᲁᛱᲇᛳ;
        if (r28 == null) {
            r28 = null;
        }
        frameLayout3.addView(r28);
        ᛳᛲᲀᲁ r29 = this.ᛶᛲᲁᲀ;
        if (r29 == null) {
            r29 = null;
        }
        frameLayout3.addView(r29);
        ᛶᛱᛳᛴ r30 = this.ᛷᲈᛸᲀ;
        if (r30 == null) {
            r30 = null;
        }
        frameLayout3.addView(r30);
        ᲇᛶᲀᛵ r31 = this.ᛲᛴᲁᛷ;
        if (r31 == null) {
            r31 = null;
        }
        frameLayout3.addView(r31);
        LinearLayout linearLayout15 = this.ᲁᲈᲁᛶ;
        if (linearLayout15 == null) {
            linearLayout15 = null;
        }
        frameLayout3.addView(linearLayout15);
        ᛶᛱᛳᛴ r32 = this.ᲀᛵᛵᲁ;
        if (r32 == null) {
            r32 = null;
        }
        frameLayout3.addView(r32);
        ᲈᛷᛱᛷ r33 = this.ᲁᲈᛳᛸ;
        if (r33 == null) {
            r33 = null;
        }
        frameLayout3.addView(r33);
        setContentView(frameLayout3);
        if (i >= 31) {
            int i5 = ᲀᲈᛸᛳ.ᛸᛳᛱᛷ;
            ViewParent parent = frameLayout3.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup == null) {
                r5 = null;
            } else {
                int iIndexOfChild = viewGroup.indexOfChild(frameLayout3);
                ViewGroup.LayoutParams layoutParams8 = frameLayout3.getLayoutParams();
                r5 = new ᲀᲈᛸᛳ(frameLayout3.getContext());
                r5.setLayoutParams(layoutParams8);
                r5.setAlpha(frameLayout3.getAlpha());
                r5.setVisibility(frameLayout3.getVisibility());
                r5.ᛸᛲᛵᲁ(frameLayout3);
                viewGroup.addView(r5, iIndexOfChild);
            }
            this.ᲈᛴᛱᲇ = r5;
            if (r5 != null) {
                ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(getWindow().getDecorView(), new ᲀᛱᲀ(this, r5, (byte) 4));
                getWindow().getDecorView().requestApplyInsets();
                r5.post(new ᲈᲈᲁᲀ(this, r5, (byte) 14));
            }
        }
        ᛵᛸᛵᛴ();
        ᛱᛴᲇᛴ r1 = this.ᲁᛱᲇᛳ;
        if (r1 != null) {
            ValueAnimator valueAnimator = r1.ᲁᲈᲁᛶ;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            r1.ᲁᲈᲁᛶ = null;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(100000L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.addUpdateListener(new ᲇᛶᛲ((Object) r1, (byte) 8));
            valueAnimatorOfFloat.start();
            r1.ᲁᲈᲁᛶ = valueAnimatorOfFloat;
        }
        ᛳᛲᲀᲁ r34 = this.ᛶᛲᲁᲀ;
        if (r34 != null) {
            ValueAnimator valueAnimator2 = r34.ᲁᲈᲁᛶ;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            r34.ᲁᲈᲁᛶ = null;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(100000L);
            valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat2.setRepeatCount(-1);
            valueAnimatorOfFloat2.addUpdateListener(new ᲇᛶᛲ((Object) r34, (byte) 6));
            valueAnimatorOfFloat2.start();
            r34.ᲁᲈᲁᛶ = valueAnimatorOfFloat2;
        }
        ᲇᛶᲀᛵ r35 = this.ᛲᛴᲁᛷ;
        if (r35 != null) {
            ValueAnimator valueAnimator3 = r35.ᛸᛳᛱᛷ;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
            r35.ᛸᛳᛱᛷ = null;
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat3.setDuration(3000L);
            valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat3.setRepeatCount(-1);
            valueAnimatorOfFloat3.addUpdateListener(new ᲇᛶᛲ((Object) r35, (byte) 2));
            valueAnimatorOfFloat3.start();
            r35.ᛸᛳᛱᛷ = valueAnimatorOfFloat3;
        }
        ᛵᲇᛴᲇ();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.ᲈᛴᛱᲇ = null;
        this.ᛵᛸᛵᛴ++;
        Thread thread = this.ᛶᲈᛸ;
        if (thread != null) {
            thread.interrupt();
        }
        this.ᛶᲈᛸ = null;
        this.ᛶᛵ = false;
        View view = this.ᛲᲀᛳᛶ;
        if (view != null) {
            view.animate().cancel();
            View view2 = this.ᛲᲀᛳᛶ;
            if (view2 == null) {
                view2 = null;
            }
            view2.setScaleX(1.0f);
            View view3 = this.ᛲᲀᛳᛶ;
            if (view3 == null) {
                view3 = null;
            }
            view3.setScaleY(1.0f);
        }
        ᛱᛴᲇᛴ r1 = this.ᲁᛱᲇᛳ;
        if (r1 != null) {
            ValueAnimator valueAnimator = r1.ᲁᲈᲁᛶ;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            r1.ᲁᲈᲁᛶ = null;
        }
        ᛳᛲᲀᲁ r2 = this.ᛶᛲᲁᲀ;
        if (r2 != null) {
            ValueAnimator valueAnimator2 = r2.ᲁᲈᲁᛶ;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            r2.ᲁᲈᲁᛶ = null;
        }
        ᲇᛶᲀᛵ r3 = this.ᛲᛴᲁᛷ;
        if (r3 != null) {
            ValueAnimator valueAnimator3 = r3.ᛸᛳᛱᛷ;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
            r3.ᛸᛳᛱᛷ = null;
        }
        ᛶᲇᛸᛵ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            r0.animate().cancel();
        }
        ᛶᛱᛳᛴ r4 = this.ᲀᛵᛵᲁ;
        if (r4 != null) {
            r4.animate().cancel();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        this.ᲁᛱᲀᲈ = false;
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.ᲁᛱᲀᲈ = true;
        if (this.ᛷᲀᛴᛱ) {
            ᲁᲈᛳᛸ();
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        ᛶᛵᲀᛱ r0 = MainApp.ᛴᛱᛲᛵ;
        CopyOnWriteArraySet copyOnWriteArraySet = MainApp.ᛲᛲᛸᲈ;
        copyOnWriteArraySet.add(this);
        ᛶᛵᲀᛱ r1 = MainApp.ᛴᛱᛲᛵ;
        if (copyOnWriteArraySet.contains(this)) {
            runOnUiThread(new ᲈᲈᲁᲀ(this, r1, (byte) 13));
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        ᛶᛵᲀᛱ r0 = MainApp.ᛴᛱᛲᛵ;
        MainApp.ᛲᛲᛸᲈ.remove(this);
        super.onStop();
    }

    public final void ᛱᛸᛷᛸ() {
        Object obj;
        ᛶᛵᲀᛱ r0 = this.ᛱᛸᛷᛸ;
        Set set = null;
        if (r0 != null) {
            try {
                obj = ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(r0.ᛲᛲᛸᲈ());
            } catch (Throwable th) {
                obj = new ᛴᲇᛴᛶ(th);
            }
            Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
            if (th2 != null) {
                ᛶᛱᛳᛸ("读取模块作用域失败", th2);
            }
            set = (Set) (obj instanceof ᛴᲇᛴᛶ ? null : obj);
        }
        this.ᲇᛵᲀᛷ = set;
        ᛶᛵ();
        if (this.ᲁᛱᲀᲈ) {
            ᲁᲈᛳᛸ();
        } else {
            this.ᛷᲀᛴᛱ = true;
        }
    }

    public final void ᛲᛲᛸᲈ(View view) {
        if (this.ᲀᛵᛵᲁ != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr);
            ᛶᛱᛳᛴ r3 = this.ᲀᛵᛵᲁ;
            if (r3 == null) {
                r3 = null;
            }
            r3.getLocationOnScreen(iArr2);
            float width = (view.getWidth() / 2.0f) + (iArr[0] - iArr2[0]);
            float height = (view.getHeight() / 2.0f) + (iArr[1] - iArr2[1]);
            ᛶᛱᛳᛴ r2 = this.ᲀᛵᛵᲁ;
            if (r2 == null) {
                r2 = null;
            }
            r2.ᲈᛵᲇᛶ(width, height);
            ᲈᛷᛱᛷ r4 = this.ᲁᲈᛳᛸ;
            if (r4 != null) {
                int[] iArr3 = new int[2];
                r4.getLocationOnScreen(iArr3);
                ᲈᛷᛱᛷ r5 = this.ᲁᲈᛳᛸ;
                final ᲈᛷᛱᛷ r6 = r5 != null ? r5 : null;
                float width2 = (view.getWidth() / 2.0f) + (iArr[0] - iArr3[0]);
                float height2 = (view.getHeight() / 2.0f) + (iArr[1] - iArr3[1]);
                final ᛲᲀᲇᛴ r7 = new ᛲᲀᲇᛴ(width2, height2, Math.max(Math.max(width2, r6.getWidth() - width2), Math.max(height2, r6.getHeight() - height2)) * 1.5f, ᛷᲀᛴᛱ(true));
                r6.ᛴᛱᛲᛵ.add(r7);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(1200L);
                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(2.0f));
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yyds.ᛴᲇᲁᛶ
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ᛲᲀᲇᛴ r1 = r7;
                        r1.ᛸᛲᛵᲁ = fFloatValue;
                        ᲈᛷᛱᛷ r8 = r6;
                        r8.invalidate();
                        if (valueAnimator.getAnimatedFraction() == 1.0f) {
                            r8.ᛴᛱᛲᛵ.remove(r1);
                        }
                    }
                });
                valueAnimatorOfFloat.start();
            }
        }
    }

    public final int ᛲᛴᲁᛷ(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    public final GradientDrawable ᛳᲈᲁᛲ() {
        int i = ᛷᲀᛴᛱ(true);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{ᲀᛵᛵᲁ(i, ᛸᛳᛶᲁ() ? 82 : 46), ᛸᛳᛶᲁ() ? -1105518803 : -486539265, ᛸᛳᛶᲁ() ? -1508764382 : -856163844});
        gradientDrawable.setCornerRadius(ᛵᛷᛶ(22));
        gradientDrawable.setStroke(ᛲᛴᲁᛷ(1), ᲀᛵᛵᲁ(i, ᛸᛳᛶᲁ() ? 112 : 66));
        return gradientDrawable;
    }

    public final int[] ᛵᛱᛲᛴ() {
        int i = ᛷᲀᛴᛱ(true);
        int i2 = ᛷᲀᛴᛱ(false);
        return new int[]{i, ᛸᛲᛵᲁ(0.4f, i, -1), i2, ᛸᛲᛵᲁ(0.4f, i2, -1), ᛸᛳᛱᛷ(1711669395)};
    }

    public final float ᛵᛷᛶ(int i) {
        return i * getResources().getDisplayMetrics().density;
    }

    public final void ᛵᛸᛵᛴ() {
        if (this.ᛲᲀᛳᛶ == null || this.ᛶᛵ) {
            return;
        }
        this.ᛶᛵ = true;
        View view = this.ᛲᲀᛳᛶ;
        if (view == null) {
            view = null;
        }
        view.post(new ᛸᲈ(this, (byte) 0));
    }

    public final void ᛵᲇᛴᲇ() {
        ᲁᛱᛴᛵ r1 = ᲁᛵᛶᛵ.ᛶᛴᛵᲁ("com.android.permission.GET_INSTALLED_APPS");
        if (r1 == null) {
            r1 = new ᛲᛵᛲᲀ();
            ᲁᛵᛶᛵ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ("com.android.permission.GET_INSTALLED_APPS", r1);
        }
        if (r1.ᲁᲈᛳᛸ(this, true)) {
            ᲈᛶᛱᛳ();
            return;
        }
        this.ᛶᛲᲈᲈ.ᲁᲈᲁᛶ(new ᛴᛲᛱ("需要读取应用列表权限", "用于识别当前设备已安装的适配应用，并判断版本是否可用。", "去授权", new ᛲᛴᲈᛱ(this, (byte) 0)));
        ᛲᛷᛷᲈ r0 = new ᛲᛷᛷᲈ(this);
        ArrayList arrayList = (ArrayList) r0.ᛲᛲᛸᲈ;
        arrayList.remove(r1);
        arrayList.add(r1);
        r0.ᲁᲈᛳᛸ(new ᛶᲀᛸᛱ((Object) this, (byte) 23));
    }

    public final GradientDrawable ᛶᛲᲁᲀ(int i) {
        int i2 = ᛸᛳᛱᛷ(1711669323);
        return ᛶᲈᛸ(ᛸᛲᛵᲁ(ᛸᛳᛶᲁ() ? 0.1f : 0.045f, i, i2), ᛵᛷᛶ(13), Integer.valueOf(ᛸᛲᛵᲁ(ᛸᛳᛶᲁ() ? 0.28f : 0.14f, i, i2)), ᛲᛴᲁᛷ(1));
    }

    public final TextView ᛶᛲᲈᲈ(Context context, String str, boolean z, int i) {
        int i2;
        Integer numValueOf;
        int i3;
        int i4 = ᛸᛳᛱᛷ(1711669323);
        if (z) {
            i3 = i;
            i2 = (Math.max(ᲇᛵᲀᛷ(-1), ᲇᛵᲀᛷ(i)) + 0.05d) / (Math.min(ᲇᛵᲀᛷ(-1), ᲇᛵᲀᛷ(i)) + 0.05d) < (Math.max(ᲇᛵᲀᛷ(-15261654), ᲇᛵᲀᛷ(i)) + 0.05d) / (Math.min(ᲇᛵᲀᛷ(-15261654), ᲇᛵᲀᛷ(i)) + 0.05d) ? -15261654 : -1;
            numValueOf = null;
        } else {
            int i5 = ᛸᛲᛵᲁ(0.08f, i, i4);
            i2 = i;
            numValueOf = Integer.valueOf(ᛸᛲᛵᲁ(0.3f, i, i4));
            i3 = i5;
        }
        TextView textView = ᲁᲈᲁᛶ(context, str, i2, i3, numValueOf, z);
        textView.setTypeface(Typeface.create(Typeface.MONOSPACE, z ? 1 : 0));
        return textView;
    }

    public final void ᛶᛴᛵᲁ() {
        if (this.ᛸᛳᛱᛷ == null) {
            return;
        }
        int i = ᲁᛱᲇᛳ();
        ᛶᲇᛸᛵ r1 = this.ᛸᛳᛱᛷ;
        if (r1 == null) {
            r1 = null;
        }
        r1.setPadding(i, ᛲᛴᲁᛷ(4), i, ᛲᛴᲁᛷ(16) + this.ᲀᲈᛳᲁ);
    }

    public final void ᛶᛵ() {
        Object obj;
        if (this.ᲇᲈᛱᛵ != null) {
            TextView textView = this.ᛸᛳᛶᲁ;
            if (textView == null) {
                textView = null;
            }
            textView.setText("模块版本  261223130608");
            TextView textView2 = this.ᛸᛳᛶᲁ;
            if (textView2 == null) {
                textView2 = null;
            }
            textView2.setTextColor(ᛸᛳᛱᛷ(1711669509));
            LinearLayout linearLayout = this.ᛸᛴᲈᛳ;
            if (linearLayout == null) {
                linearLayout = null;
            }
            linearLayout.setBackground(ᛳᲈᲁᛲ());
            FrameLayout frameLayout = this.ᛵᲇᛴᲇ;
            if (frameLayout == null) {
                frameLayout = null;
            }
            frameLayout.setBackground(ᲇᲈᛷᲈ());
            ᛶᛵᲀᛱ r0 = this.ᛱᛸᛷᛸ;
            if (r0 == null) {
                int i = ᛸᛳᛱᛷ(1711669520);
                TextView textView3 = this.ᲇᲈᛱᛵ;
                if (textView3 == null) {
                    textView3 = null;
                }
                textView3.setText("未激活");
                TextView textView4 = this.ᲇᲈᛱᛵ;
                if (textView4 == null) {
                    textView4 = null;
                }
                textView4.setTextColor(i);
                LinearLayout linearLayout2 = this.ᲁᛵᲀᛵ;
                if (linearLayout2 == null) {
                    linearLayout2 = null;
                }
                linearLayout2.setBackground(ᛶᛲᲁᲀ(i));
                View view = this.ᲈᛶᛱᛳ;
                if (view == null) {
                    view = null;
                }
                view.setBackground(ᛶᲈᛸ(i, ᛵᛷᛶ(999), null, 0));
                TextView textView5 = this.ᛵᛷᛶ;
                (textView5 != null ? textView5 : null).setText("请在 LSPosed 或兼容框架中启用模块，并配置作用域。");
            } else {
                try {
                    String str = r0.ᲈᛵᲇᛶ();
                    String str2 = r0.ᛸᛲᛵᲁ();
                    long j = r0.ᲇᛸᛵᛶ();
                    int i2 = r0.ᛶᛴᛵᲁ();
                    long j2 = r0.ᲇᛲᛲᛳ();
                    int size = r0.ᛲᛲᛸᲈ().size();
                    String str3 = str + ' ' + str2 + " (" + j + ')';
                    StringBuilder sb = new StringBuilder();
                    sb.append("API ");
                    sb.append(i2);
                    sb.append(" · 作用域 ");
                    sb.append(size);
                    sb.append(" 个应用 · ");
                    ArrayList arrayList = new ArrayList();
                    if ((j2 & 4) == 4) {
                        arrayList.add("API调用保护");
                    } else {
                        arrayList.add("未开启API调用保护");
                    }
                    sb.append(ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, "、", null, null, null, 62));
                    obj = new ᛷᛸᛶᛴ(str3, sb.toString());
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    String message = th2.getMessage();
                    if (message == null) {
                        message = "未知错误";
                    }
                    obj = new ᛷᛸᛶᛴ("框架服务已连接", "读取框架信息失败：".concat(message));
                }
                ᛷᛸᛶᛴ r12 = (ᛷᛸᛶᛴ) obj;
                TextView textView6 = this.ᲇᲈᛱᛵ;
                if (textView6 == null) {
                    textView6 = null;
                }
                textView6.setText("已激活 · ".concat(r12.ᛶᛴᛵᲁ));
                TextView textView7 = this.ᲇᲈᛱᛵ;
                if (textView7 == null) {
                    textView7 = null;
                }
                textView7.setTextColor(ᛷᲀᛴᛱ(true));
                LinearLayout linearLayout3 = this.ᲁᛵᲀᛵ;
                if (linearLayout3 == null) {
                    linearLayout3 = null;
                }
                linearLayout3.setBackground(ᛶᛲᲁᲀ(ᛷᲀᛴᛱ(true)));
                View view2 = this.ᲈᛶᛱᛳ;
                if (view2 == null) {
                    view2 = null;
                }
                view2.setBackground(ᛶᲈᛸ(ᛷᲀᛴᛱ(true), ᛵᛷᛶ(999), null, 0));
                TextView textView8 = this.ᛵᛷᛶ;
                (textView8 != null ? textView8 : null).setText(r12.ᲈᛵᲇᛶ);
            }
        }
        ᲁᛳᛵᲀ();
    }

    public final int ᛷᲀᛴᛱ(boolean z) {
        ᛷᲀᛶᲇ r0 = this.ᲁᛵᛵᛶ;
        return z ? r0.ᛸᛲᛵᲁ : r0.ᲇᛸᛵᛶ;
    }

    public final GradientDrawable ᛷᲈᛸᲀ() {
        int i = ᛷᲀᛴᛱ(true);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{i, ᛸᛲᛵᲁ(0.12f, -16777216, i)});
        gradientDrawable.setCornerRadius(ᛵᛷᛶ(999));
        return gradientDrawable;
    }

    public final int ᛸᛳᛱᛷ(int i) {
        return getResources().getColor(i, getTheme());
    }

    public final boolean ᛸᛳᛶᲁ() {
        return (getResources().getConfiguration().uiMode & 48) == 32;
    }

    public final List ᛸᛴᲈᛳ(LinkedHashMap linkedHashMap) {
        PackageManager packageManager = getPackageManager();
        ᛶᲁᛵᛷ r4 = new ᛶᲁᛵᛷ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(new ᛵᛴᛲᛷ(Build.VERSION.SDK_INT >= 33 ? packageManager.getInstalledApplications(PackageManager.ApplicationInfoFlags.of(128L)) : packageManager.getInstalledApplications(128), (byte) 1), new ᛸᛲᲁᲀ((Object) linkedHashMap, (byte) 17)), new ᲁᛱᲀᲈ(this, packageManager, linkedHashMap));
        ᛵᛷᛶ r0 = new ᛵᛷᛶ(new ᲁᛶᛳᲈ((byte) 27), (byte) 9);
        ArrayList arrayList = ᲇᛸᛴᲇ.ᛲᲁᛷᛶ(r4);
        ᲁᛷᛲᛴ.ᛴᛸᲁᛷ(arrayList, r0);
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Collections.singletonList(next);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(next);
        while (it.hasNext()) {
            arrayList2.add(it.next());
        }
        return arrayList2;
    }

    public final void ᲁᛱᲀᲈ(ᛸᛴᛴᲈ r20) {
        GradientDrawable gradientDrawable;
        ᛷᲀᛶᲇ r2 = r20.ᲇᛲᛲᛳ;
        TextView textView = r20.ᲈᛵᲇᛶ;
        boolean zEquals = r2.ᛶᛴᛵᲁ.equals(this.ᲁᛵᛵᛶ.ᛶᛴᛵᲁ);
        int i = r20.ᲇᛲᛲᛳ.ᛸᛲᛵᲁ;
        int i2 = ᛸᛳᛱᛷ(1711669323);
        r20.ᛶᛴᛵᲁ.setBackground(ᛶᲈᛸ(zEquals ? ᛸᛲᛵᲁ(0.08f, i, i2) : i2, ᛵᛷᛶ(16), Integer.valueOf(zEquals ? i : ᛸᛳᛱᛷ(1711669366)), zEquals ? ᛲᛴᲁᛷ(2) : ᛲᛴᲁᛷ(1)));
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(zEquals ? -414336039784448L : -414344629719040L));
        textView.setTextColor((Math.max(ᲇᛵᲀᛷ(-1), ᲇᛵᲀᛷ(i)) + 0.05d) / (Math.min(ᲇᛵᲀᛷ(-1), ᲇᛵᲀᛷ(i)) + 0.05d) >= (Math.max(ᲇᛵᲀᛷ(-15261654), ᲇᛵᲀᛷ(i)) + 0.05d) / (Math.min(ᲇᛵᲀᛷ(-15261654), ᲇᛵᲀᛷ(i)) + 0.05d) ? -1 : -15261654);
        if (zEquals) {
            gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{i, ᛸᛲᛵᲁ(0.12f, -16777216, i)});
            gradientDrawable.setShape(1);
        } else {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(i2);
            gradientDrawable2.setStroke(ᛲᛴᲁᛷ(2), ᛸᛳᛱᛷ(1711669366));
            gradientDrawable = gradientDrawable2;
        }
        textView.setBackground(gradientDrawable);
    }

    public final int ᲁᛱᲇᛳ() {
        int width;
        ᛶᲇᛸᛵ r0 = this.ᛸᛳᛱᛷ;
        if (r0 == null || r0.getWidth() <= 0) {
            width = getResources().getDisplayMetrics().widthPixels;
        } else {
            ᛶᲇᛸᛵ r1 = this.ᛸᛳᛱᛷ;
            if (r1 == null) {
                r1 = null;
            }
            width = r1.getWidth();
        }
        int i = (width - ((int) (getResources().getDisplayMetrics().widthPixels * 0.74f))) / 2;
        int i2 = ᛲᛴᲁᛷ(10);
        return i < i2 ? i2 : i;
    }

    public final void ᲁᛳᛵᲀ() {
        if (this.ᛶᛱᛳᛸ == null) {
            return;
        }
        boolean zIsLauncherIconShowing = isLauncherIconShowing();
        this.ᲇᲀᛴᛸ = true;
        Switch r2 = this.ᛶᛱᛳᛸ;
        if (r2 == null) {
            r2 = null;
        }
        r2.setChecked(zIsLauncherIconShowing);
        Switch r3 = this.ᛶᛱᛳᛸ;
        if (r3 == null) {
            r3 = null;
        }
        r3.setText("");
        Switch r4 = this.ᛶᛱᛳᛸ;
        if (r4 == null) {
            r4 = null;
        }
        r4.setContentDescription(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(zIsLauncherIconShowing ? -412892930772992L : -412922995544064L));
        this.ᲇᲀᛴᛸ = false;
        TextView textView = this.ᲇᲈᛷᲈ;
        if (textView == null) {
            textView = null;
        }
        textView.setText(zIsLauncherIconShowing ? "桌面图标已显示，可从桌面直接进入" : "桌面图标已隐藏，可从框架模块页进入");
        TextView textView2 = this.ᲇᲈᛷᲈ;
        (textView2 != null ? textView2 : null).setTextColor(zIsLauncherIconShowing ? ᛷᲀᛴᛱ(true) : ᛸᛳᛱᛷ(1711669520));
    }

    public final GradientDrawable ᲁᛵᛵᛶ() {
        int i = ᛷᲀᛴᛱ(true);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{i, ᛸᛲᛵᲁ(0.45f, i, -1)});
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke(ᛲᛴᲁᛷ(2), ᛸᛲᛵᲁ(0.35f, i, ᛸᛳᛱᛷ(1711669323)));
        return gradientDrawable;
    }

    public final List ᲁᛵᲀᛵ() {
        ᛶᛳᛲᲇ r0 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(getAssets().open("versions.json"), ᛱᛶᛵᛷ.ᛶᛴᛵᲁ), 8192);
            try {
                String str = ᛸᲁᛴᛵ.ᲀᲈᛳᲁ(bufferedReader);
                bufferedReader.close();
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                    return r0;
                }
                List list = (List) new ᛷᛷᛶᛶ().ᲈᛵᲇᛶ(str, new ᲈᛵᲇᛶ().ᲈᛵᲇᛶ);
                return list == null ? r0 : list;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable unused) {
            return r0;
        }
    }

    public final void ᲁᲈᛳᛸ() {
        this.ᛷᲀᛴᛱ = false;
        this.ᛶᛲᲈᲈ.ᲇᛲᛲᛳ();
        ᛶᲇᛸᛵ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            r0.post(new ᛸᲈ(this, (byte) 6));
        }
    }

    public final TextView ᲁᲈᲁᛶ(Context context, String str, int i, int i2, Integer num, boolean z) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(12.0f);
        textView.setTypeface(z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        textView.setGravity(17);
        textView.setTextColor(i);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(ᛲᛴᲁᛷ(10), ᛲᛴᲁᛷ(6), ᛲᛴᲁᛷ(10), ᛲᛴᲁᛷ(6));
        textView.setBackground(ᛶᲈᛸ(i2, ᛵᛷᛶ(999), num, ᛲᛴᲁᛷ(1)));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.rightMargin = ᛲᛴᲁᛷ(8);
        marginLayoutParams.bottomMargin = ᛲᛴᲁᛷ(8);
        textView.setLayoutParams(marginLayoutParams);
        return textView;
    }

    public final void ᲇᛱᲈᛵ() {
        ᛶᲇᛸᛵ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            float width = r0.getWidth() / 2.0f;
            if (width > 0.0f) {
                ᛶᲇᛸᛵ r3 = this.ᛸᛳᛱᛷ;
                if (r3 == null) {
                    r3 = null;
                }
                int childCount = r3.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ᛶᲇᛸᛵ r6 = this.ᛸᛳᛱᛷ;
                    if (r6 == null) {
                        r6 = null;
                    }
                    View childAt = r6.getChildAt(i);
                    float f = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ((((childAt.getRight() + childAt.getLeft()) / 2.0f) - width) / width, -1.0f, 1.0f);
                    float fAbs = Math.abs(f);
                    childAt.setPivotX(childAt.getWidth() / 2.0f);
                    childAt.setPivotY(childAt.getHeight() / 2.0f);
                    childAt.setCameraDistance(getResources().getDisplayMetrics().density * 5600.0f);
                    float f2 = -f;
                    childAt.setRotationY(40.0f * f2);
                    float f3 = 1.0f - (0.16f * fAbs);
                    childAt.setScaleX(f3);
                    childAt.setScaleY(f3);
                    childAt.setAlpha(1.0f - (fAbs * 0.3f));
                    childAt.setTranslationX(f2 * childAt.getWidth() * 0.2f);
                    childAt.setTranslationZ(0.0f);
                    ᛶᲇᛸᛵ r8 = this.ᛸᛳᛱᛷ;
                    if (r8 == null) {
                        r8 = null;
                    }
                    ᛳᛵᲁᲈ r7 = r8.ᛵᛱᛲᛴ(childAt);
                    if (r7 instanceof ᲁᲀᛱᲀ) {
                        ᛴᛳᛲᛶ r9 = ((ᲁᲀᛱᲀ) r7).ᲈᛶᛱᛳ;
                        r9.ᛲᲀᛳᛶ = 1.0f - Math.abs(f);
                        r9.ᛶᛴᛵᲁ();
                    }
                }
            }
        }
    }

    public final void ᲇᛲᛲᛳ(ᛷᲀᛶᲇ r7) {
        this.ᲁᛵᛵᛶ = r7;
        LinearLayout linearLayout = this.ᲁᲈᲁᛶ;
        if (linearLayout != null) {
            Object parent = linearLayout.getParent();
            View view = parent instanceof View ? (View) parent : null;
            if (view != null) {
                int i = ᛸᛳᛱᛷ(1711669522);
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ᛸᛲᛵᲁ(0.04f, ᛷᲀᛴᛱ(true), i), i, i}));
            }
        }
        Switch r8 = this.ᛶᛱᛳᛸ;
        if (r8 != null) {
            r8.setTrackDrawable(ᲇᛸᛵᛶ());
        }
        ᛶᛱᛳᛴ r9 = this.ᲀᛵᛵᲁ;
        if (r9 != null) {
            r9.ᛲᛲᛸᲈ = ᛵᛱᛲᛴ();
        }
        ᛶᛱᛳᛴ r10 = this.ᛷᲈᛸᲀ;
        if (r10 != null) {
            r10.ᛲᛲᛸᲈ = ᛵᛱᛲᛴ();
            r10.ᛶᛴᛵᲁ();
            r10.invalidate();
        }
        ᛱᛴᲇᛴ r11 = this.ᲁᛱᲇᛳ;
        if (r11 != null) {
            r11.setAccentColor(ᛷᲀᛴᛱ(true));
        }
        ᛳᛲᲀᲁ r12 = this.ᛶᛲᲁᲀ;
        if (r12 != null) {
            r12.setAccentColor(ᛷᲀᛴᛱ(true));
        }
        ᲇᛶᲀᛵ r13 = this.ᛲᛴᲁᛷ;
        if (r13 != null) {
            r13.setAccentColor(ᛷᲀᛴᛱ(true));
        }
        View view2 = this.ᛲᲀᛳᛶ;
        if (view2 != null) {
            view2.setBackground(ᲁᛵᛵᛶ());
        }
        ᛶᛵ();
        this.ᛶᛲᲈᲈ.ᲇᛲᛲᛳ();
        ᛶᲇᛸᛵ r14 = this.ᛸᛳᛱᛷ;
        if (r14 != null) {
            r14.post(new ᛸᲈ(this, (byte) 5));
        }
    }

    public final StateListDrawable ᲇᛸᛵᛶ() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, ᛴᛱᛲᛵ(ᛷᲀᛴᛱ(true), this));
        stateListDrawable.addState(new int[]{-16842912}, ᛴᛱᛲᛵ(ᛸᛳᛱᛷ(1711669530), this));
        return stateListDrawable;
    }

    public final void ᲇᲀᛴᛸ(ImageView imageView) {
        imageView.animate().rotation((((float) Math.ceil(imageView.getRotation() / 360.0f)) * 360.0f) + 360.0f).setDuration(650L).setInterpolator(new OvershootInterpolator(1.3f)).withEndAction(new ᲀᛱᛶ(imageView, (byte) 13)).start();
        if (this.ᲀᛵᛵᲁ == null) {
            return;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        imageView.getLocationOnScreen(iArr);
        ᛶᛱᛳᛴ r2 = this.ᲀᛵᛵᲁ;
        if (r2 == null) {
            r2 = null;
        }
        r2.getLocationOnScreen(iArr2);
        ᛶᛱᛳᛴ r6 = this.ᲀᛵᛵᲁ;
        (r6 != null ? r6 : null).ᲈᛵᲇᛶ((imageView.getWidth() / 2.0f) + (iArr[0] - iArr2[0]), (imageView.getHeight() / 2.0f) + (iArr[1] - iArr2[1]));
    }

    public final float ᲇᲈᛱᛵ(float f) {
        return f * getResources().getDisplayMetrics().density;
    }

    public final GradientDrawable ᲇᲈᛷᲈ() {
        int i = ᛷᲀᛴᛱ(true);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{i, ᛸᛲᛵᲁ(0.42f, i, ᛸᛳᛱᛷ(1711669323))});
        gradientDrawable.setCornerRadius(ᛵᛷᛶ(15));
        return gradientDrawable;
    }

    public final void ᲈᛵᲇᛶ(ᲀᲈᛸᛳ r6, ᲀᲇᲈᲇ r7) {
        ᛱᛵᲁᲇ r8 = r7.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(647);
        int i = r8.ᛸᛲᛵᲁ;
        int i2 = r8.ᲇᛲᛲᛳ;
        int i3 = r8.ᲈᛵᲇᛶ;
        ViewGroup.LayoutParams layoutParams = r6.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            int i4 = marginLayoutParams.leftMargin;
            int i5 = r8.ᛶᛴᛵᲁ;
            if (i4 != i5 || marginLayoutParams.topMargin != i3 || marginLayoutParams.rightMargin != i2 || marginLayoutParams.bottomMargin != i) {
                marginLayoutParams.leftMargin = i5;
                marginLayoutParams.topMargin = i3;
                marginLayoutParams.rightMargin = i2;
                marginLayoutParams.bottomMargin = i;
                r6.setLayoutParams(marginLayoutParams);
            }
            LinearLayout linearLayout = this.ᲁᲈᲁᛶ;
            if (linearLayout != null) {
                linearLayout.setPadding(0, ᛲᛴᲁᛷ(8), 0, 0);
                this.ᲀᲈᛳᲁ = 0;
                ᛶᛴᛵᲁ();
            }
        }
    }

    public final void ᲈᛶᛱᛳ() {
        this.ᛵᛸᛵᛴ++;
        final int i = this.ᛵᛸᛵᛴ;
        Thread thread = this.ᛶᲈᛸ;
        if (thread != null) {
            thread.interrupt();
        }
        this.ᛶᛲᲈᲈ.ᲁᲈᲁᛶ(ᲈᛴᛱᲇ());
        Thread thread2 = new Thread(new Runnable() { // from class: com.ss.android.ugc.awemes.ᛶᛴᛵᲁ
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity mainActivity = this;
                int i2 = i;
                List list = MainActivity.ᛴᛸᲁᛷ;
                try {
                    List list2 = mainActivity.ᲁᛵᲀᛵ();
                    if (Thread.currentThread().isInterrupted() || i2 != mainActivity.ᛵᛸᛵᛴ) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
                        MainActivity.ᛶᛴᛵᲁ r4 = (MainActivity.ᛶᛴᛵᲁ) obj;
                        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(r4.ᛶᛴᛵᲁ()) && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(r4.ᲈᛵᲇᛶ())) {
                            arrayList.add(obj);
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj2 : arrayList) {
                        String str = ((MainActivity.ᛶᛴᛵᲁ) obj2).ᛶᛴᛵᲁ();
                        Object arrayList2 = linkedHashMap.get(str);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            linkedHashMap.put(str, arrayList2);
                        }
                        ((List) arrayList2).add(obj2);
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(linkedHashMap.size()));
                    for (Object obj3 : linkedHashMap.entrySet()) {
                        Object key = ((Map.Entry) obj3).getKey();
                        Iterable iterable = (Iterable) ((Map.Entry) obj3).getValue();
                        ArrayList arrayList3 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(iterable, 10));
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(((MainActivity.ᛶᛴᛵᲁ) it.next()).ᲈᛵᲇᛶ());
                        }
                        linkedHashMap2.put(key, ᲈᛴᛱᛵ.ᛲᛸᛱᛷ(ᲈᛴᛱᛵ.ᛳᛱᲈᛳ(arrayList3)));
                    }
                    List list3 = mainActivity.ᛸᛴᲈᛳ(linkedHashMap2);
                    if (Thread.currentThread().isInterrupted() || i2 != mainActivity.ᛵᛸᛵᛴ) {
                        return;
                    }
                    mainActivity.runOnUiThread(new ᛳᲈᛶᲀ(i2, mainActivity, list3, linkedHashMap2));
                } catch (Throwable th) {
                    if (Thread.currentThread().isInterrupted() || i2 != mainActivity.ᛵᛸᛵᛴ) {
                        return;
                    }
                    mainActivity.ᛶᛱᛳᛸ("扫描适配应用失败", th);
                    mainActivity.runOnUiThread(new ᲇᲀᛷᛶ(i2, mainActivity, th));
                }
            }
        }, "adapted-app-scan-" + i);
        thread2.start();
        this.ᛶᲈᛸ = thread2;
    }

    public final void ᛶᛱᛳᛸ(String str, Throwable th) {
        Log.d("dyyds", str, th);
        this.ᛲᛲᛸᲈ.execute(new ᛷᛸᛷᲀ(this, str, th, (byte) 3));
    }
}
