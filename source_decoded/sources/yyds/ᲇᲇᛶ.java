package yyds;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲇᛶ {
    public static final ᲇᲇᛶ ᛶᛴᛵᲁ = new ᲇᲇᛶ();

    public static final void ᛲᛲᛸᲈ(LinkedHashSet linkedHashSet, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ᛸᛳᛱᛷ(linkedHashMap, linkedHashMap2, str, true);
            ᛸᛳᛱᛷ(linkedHashMap, linkedHashMap2, str, false);
        }
    }

    public static Drawable ᛴᛱᛲᛵ(Context context) {
        int i;
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true) || (i = typedValue.resourceId) == 0) {
            return null;
        }
        return context.getDrawable(i);
    }

    public static ᛶᛵᛲᛱ ᛶᛴᛵᲁ(Context context, String str) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(ᲈᛵᲇᛶ(context, 6), ᲈᛵᲇᛶ(context, 6), ᲈᛵᲇᛶ(context, 6), ᲈᛵᲇᛶ(context, 4));
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(ᲈᛵᲇᛶ(context, 10));
        gradientDrawable.setColor(context.getColor(1711669348));
        gradientDrawable.setStroke(ᲈᛵᲇᛶ(context, 1), context.getColor(1711669366));
        linearLayout.setBackground(gradientDrawable);
        Drawable drawable = ᛴᛱᛲᛵ(context);
        if (drawable != null) {
            linearLayout.setForeground(drawable);
        }
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setTextColor(context.getColor(1711669495));
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new ᛶᛲᛳᛶ(ᲈᛵᲇᛶ(context, 10), (byte) 1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setPadding(ᲈᛵᲇᛶ(context, 5), ᲈᛵᲇᛶ(context, 5), ᲈᛵᲇᛶ(context, 5), ᲈᛵᲇᛶ(context, 5));
        imageView.setImportantForAccessibility(2);
        TextView textView2 = new TextView(context);
        textView2.setText("默认");
        textView2.setTextSize(10.0f);
        textView2.setGravity(17);
        textView2.setTextColor(-1);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(ᲈᛵᲇᛶ(context, 9));
        gradientDrawable2.setColor(-1728053248);
        textView2.setBackground(gradientDrawable2);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(ᲈᛵᲇᛶ(context, 62), ᲈᛵᲇᛶ(context, 62)));
        frameLayout.addView(textView2, new FrameLayout.LayoutParams(-2, -2, 17));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ᲈᛵᲇᛶ(context, 62), ᲈᛵᲇᛶ(context, 62));
        layoutParams.topMargin = ᲈᛵᲇᛶ(context, 4);
        layoutParams.bottomMargin = ᲈᛵᲇᛶ(context, 2);
        linearLayout.addView(frameLayout, layoutParams);
        TextView textView3 = new TextView(context);
        textView3.setTextSize(10.0f);
        textView3.setGravity(17);
        textView3.setTextColor(context.getColor(1711669509));
        linearLayout.addView(textView3, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        TextView textView4 = new TextView(context);
        textView4.setText("选择");
        textView4.setTextSize(11.0f);
        textView4.setGravity(17);
        textView4.setMinWidth(ᲈᛵᲇᛶ(context, 42));
        textView4.setMinimumHeight(ᲈᛵᲇᛶ(context, 32));
        textView4.setTextColor(context.getColor(1711669384));
        Drawable drawable2 = ᛴᛱᛲᛵ(context);
        if (drawable2 != null) {
            textView4.setBackground(drawable2);
        }
        TextView textView5 = new TextView(context);
        textView5.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-299248096120832L));
        textView5.setTextSize(11.0f);
        textView5.setGravity(17);
        textView5.setMinWidth(ᲈᛵᲇᛶ(context, 42));
        textView5.setMinimumHeight(ᲈᛵᲇᛶ(context, 32));
        textView5.setTextColor(context.getColor(1711669509));
        Drawable drawable3 = ᛴᛱᛲᛵ(context);
        if (drawable3 != null) {
            textView5.setBackground(drawable3);
        }
        linearLayout2.addView(textView4);
        linearLayout2.addView(textView5);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        return new ᛶᛵᛲᛱ(linearLayout, imageView, textView2, textView3, textView4, textView5);
    }

    public static void ᛸᛲᛵᲁ(String str, boolean z) {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("未找到可用页面");
            return;
        }
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        intent.addFlags(1);
        try {
            ᲈᛱᛱᛱ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(str, z);
            String str2 = ᲈᛱᛱᛱ.ᲀᛵᛵᲁ(str);
            if (str2.length() <= 0) {
                str2 = null;
            }
            ᲈᛱᛱᛱ.ᛸᛳᛱᛷ = str2 != null ? new ᲇᲇᛷᛷ(str2, z) : null;
            topActivity.startActivityForResult(intent, 14287);
        } catch (Throwable th) {
            ᲈᛱᛱᛱ r6 = ᲈᛱᛱᛱ.ᛶᛴᛵᲁ;
            String str3 = ᲈᛱᛱᛱ.ᲀᛵᛵᲁ(null);
            if (str3.length() <= 0) {
                str3 = null;
            }
            ᲈᛱᛱᛱ.ᛸᛳᛱᛷ = str3 != null ? new ᲇᲇᛷᛷ(str3, true) : null;
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("打开底栏图标选择器失败", th);
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("无法打开图片选择器");
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    public static final void ᛸᛳᛱᛷ(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String str, boolean z) {
        ᛶᛵᛲᛱ r7;
        String str2;
        String str3;
        ᛴᲇᛶᛸ r8 = (ᛴᲇᛶᛸ) linkedHashMap.get(str);
        if (r8 == null || (r7 = (ᛶᛵᛲᛱ) r8.ᲈᛵᲇᛶ.get(Boolean.valueOf(z))) == null) {
            return;
        }
        TextView textView = r7.ᛸᛲᛵᲁ;
        TextView textView2 = r7.ᲇᛲᛲᛳ;
        ImageView imageView = r7.ᲈᛵᲇᛶ;
        ᲈᛱᛱᛱ r3 = ᲈᛱᛱᛱ.ᛶᛴᛵᲁ;
        Drawable drawable = r3.ᛸᛳᛱᛷ(imageView.getResources(), str, z);
        imageView.setImageDrawable(drawable);
        boolean z2 = r3.ᛴᛱᛲᛵ(str, Boolean.valueOf(z));
        boolean z3 = r3.ᛴᛱᛲᛵ(str, null);
        textView2.setVisibility(drawable == null ? 0 : 8);
        if (drawable == null) {
            if (z2) {
                str2 = "加载中";
            } else if (z3) {
                str2 = "沿用另一状态";
            } else {
                str2 = "默认";
            }
        } else if (z2) {
            str2 = "已设置";
        } else if (z3) {
            str2 = "沿用";
        } else if (z2) {
            str2 = "加载中";
        } else if (z3) {
            str2 = "沿用另一状态";
        } else {
            str2 = "默认";
        }
        textView2.setText(str2);
        if (drawable == null) {
            if (z2) {
                str3 = "正在加载";
            } else if (z3) {
                str3 = "未单独设置";
            } else {
                str3 = "默认图标";
            }
        } else if (z2) {
            str3 = "已设置";
        } else if (z3) {
            str3 = "沿用另一状态";
        } else if (z2) {
            str3 = "正在加载";
        } else if (z3) {
            str3 = "未单独设置";
        } else {
            str3 = "默认图标";
        }
        textView.setText(str3);
        textView.setTextColor(textView.getContext().getColor(z2 ? 1711669384 : 1711669509));
        r7.ᛴᛱᛲᛵ.setAlpha(z2 ? 1.0f : 0.45f);
        LinearLayout linearLayout = r7.ᛶᛴᛵᲁ;
        String str4 = (String) linkedHashMap2.get(str);
        if (str4 == null) {
            str4 = "未识别标签";
        }
        StringBuilder sb = new StringBuilder(str4);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -300931723300864L : -300944608202752L), -300961788071936L);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z2 ? -300978967941120L : -301030507548672L));
        linearLayout.setContentDescription(sb.toString());
    }

    public static final void ᲀᛵᛵᲁ(AtomicBoolean atomicBoolean, ᛳᲈᲁᛲ r5, AtomicBoolean atomicBoolean2, ᲁᛱᲀᲈ r7) {
        if (atomicBoolean.compareAndSet(true, false)) {
            ᲈᛱᛱᛱ r4 = ᲈᛱᛱᛱ.ᛶᛴᛵᲁ;
            ᲈᛱᛱᛱ.ᲇᛸᛵᛶ.remove(r5);
        }
        if (atomicBoolean2.compareAndSet(true, false)) {
            ᛷᛷᛵᛶ r6 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
            ᛷᛷᛵᛶ.ᲁᲈᲁᛶ.remove(r7);
        }
    }

    public static final void ᲁᲈᲁᛶ(ᛶᛵᛲᛱ r7, Context context) {
        String str;
        ᛷᛷᛵᛶ r0 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
        ImageView imageView = r7.ᲈᛵᲇᛶ;
        TextView textView = r7.ᛸᛲᛵᲁ;
        TextView textView2 = r7.ᲇᛲᛲᛳ;
        Resources resources = imageView.getResources();
        ᲇᲈᲁᲈ r4 = ᲇᲈᲁᲈ.ᛲᛴᲁᛷ;
        Drawable drawable = ᛷᛷᛵᛶ.ᛲᛴᲁᛷ(resources, r4);
        imageView.setImageDrawable(drawable);
        boolean z = ᛷᛷᛵᛶ.ᲁᲈᛳᛸ(r4);
        boolean z2 = drawable != null;
        textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -301163651534848L : -301180831404032L));
        textView2.setVisibility(z2 ? 8 : 0);
        if (z2) {
            str = "已设置";
        } else {
            str = z ? "正在加载" : "默认图标";
        }
        textView.setText(str);
        textView.setTextColor(context.getColor(z2 ? 1711669384 : 1711669509));
        r7.ᛴᛱᛲᛵ.setAlpha(z ? 1.0f : 0.45f);
        r7.ᛶᛴᛵᲁ.setContentDescription("底栏加号图标，".concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -301288205586432L : -301339745193984L)));
    }

    public static boolean ᲇᛲᛲᛳ(String str) {
        String lowerCase = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString().toLowerCase(Locale.ROOT);
        return lowerCase.equals("publish") || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase, "publish", false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase, "release", false);
    }

    public static void ᲇᛸᛵᛶ() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("未找到可用页面");
            return;
        }
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        intent.addFlags(1);
        try {
            ᛷᛷᛵᛶ r2 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
            ᲇᲈᲁᲈ r3 = ᲇᲈᲁᲈ.ᛲᛴᲁᛷ;
            ᛷᛷᛵᛶ.ᲇᛲᛲᛳ(r3);
            topActivity.startActivityForResult(intent, r3.ᛲᛲᛸᲈ);
        } catch (Throwable th) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("打开底栏加号图标选择器失败", th);
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("无法打开图片选择器");
        }
    }

    public static int ᲈᛵᲇᛶ(Context context, int i) {
        return (int) (i * context.getResources().getDisplayMetrics().density);
    }
}
