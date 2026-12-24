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
/* JADX INFO: loaded from: classes.dex */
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
        textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-299222326317056L));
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
        textView4.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-299235211218944L));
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
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-299260981022720L));
            return;
        }
        Intent intent = new Intent(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-299295340761088L));
        intent.addCategory(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-299449959583744L));
        intent.setType(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-299591693504512L));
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
            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-299626053242880L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, th);
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-299677592850432L));
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:18:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7  */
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
        Resources resources = imageView.getResources();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300622485655552L);
        Drawable drawable = r3.ᛸᛳᛱᛷ(resources, str, z);
        imageView.setImageDrawable(drawable);
        boolean z2 = r3.ᛴᛱᛲᛵ(str, Boolean.valueOf(z));
        boolean z3 = r3.ᛴᛱᛲᛵ(str, null);
        textView2.setVisibility(drawable == null ? 0 : 8);
        if (drawable == null) {
            if (z2) {
                str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300729859837952L);
            } else if (z3) {
                str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300747039707136L);
            } else {
                str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300777104478208L);
            }
        } else if (z2) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300699795066880L);
        } else if (z3) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300716974936064L);
        } else if (z2) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300729859837952L);
        } else if (z3) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300747039707136L);
        } else {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300777104478208L);
        }
        textView2.setText(str2);
        if (drawable == null) {
            if (z2) {
                str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300837234020352L);
            } else if (z3) {
                str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300858708856832L);
            } else {
                str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300884478660608L);
            }
        } else if (z2) {
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300789989380096L);
        } else if (z3) {
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300807169249280L);
        } else if (z2) {
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300837234020352L);
        } else if (z3) {
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300858708856832L);
        } else {
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300884478660608L);
        }
        textView.setText(str3);
        textView.setTextColor(textView.getContext().getColor(z2 ? 1711669384 : 1711669509));
        r7.ᛴᛱᛲᛵ.setAlpha(z2 ? 1.0f : 0.45f);
        LinearLayout linearLayout = r7.ᛶᛴᛵᲁ;
        String str4 = (String) linkedHashMap2.get(str);
        if (str4 == null) {
            str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300905953497088L);
        }
        StringBuilder sb = new StringBuilder(str4);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -300931723300864L : -300944608202752L), -300961788071936L);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z2 ? -300978967941120L : -301030507548672L));
        linearLayout.setContentDescription(sb.toString());
    }

    public static final void ᲀᛵᛵᲁ(AtomicBoolean atomicBoolean, ᛳᲈᲁᛲ r5, AtomicBoolean atomicBoolean2, ᲁᛱᲀᲈ r7) {
        if (atomicBoolean.compareAndSet(true, false)) {
            ᲈᛱᛱᛱ r4 = ᲈᛱᛱᛱ.ᛶᛴᛵᲁ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433534543597568L);
            ᲈᛱᛱᛱ.ᲇᛸᛵᛶ.remove(r5);
        }
        if (atomicBoolean2.compareAndSet(true, false)) {
            ᛷᛷᛵᛶ r6 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-629788779220992L);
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
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301086342123520L);
        ᲇᲈᲁᲈ r4 = ᲇᲈᲁᲈ.ᛲᛴᲁᛷ;
        Drawable drawable = ᛷᛷᛵᛶ.ᛲᛴᲁᛷ(resources, r4);
        imageView.setImageDrawable(drawable);
        boolean z = ᛷᛷᛵᛶ.ᲁᲈᛳᛸ(r4);
        boolean z2 = drawable != null;
        textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -301163651534848L : -301180831404032L));
        textView2.setVisibility(z2 ? 8 : 0);
        if (z2) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301193716305920L);
        } else {
            str = z ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301210896175104L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301232371011584L);
        }
        textView.setText(str);
        textView.setTextColor(context.getColor(z2 ? 1711669384 : 1711669509));
        r7.ᛴᛱᛲᛵ.setAlpha(z ? 1.0f : 0.45f);
        r7.ᛶᛴᛵᲁ.setContentDescription(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301253845848064L).concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -301288205586432L : -301339745193984L)));
    }

    public static boolean ᲇᛲᛲᛳ(String str) {
        String lowerCase = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString().toLowerCase(Locale.ROOT);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300227348664320L);
        return lowerCase.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300300363108352L)) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300334722846720L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300369082585088L), false);
    }

    public static void ᲇᛸᛵᛶ() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-299720542523392L));
            return;
        }
        Intent intent = new Intent(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-299754902261760L));
        intent.addCategory(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-299909521084416L));
        intent.setType(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300051255005184L));
        intent.addFlags(1);
        try {
            ᛷᛷᛵᛶ r2 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
            ᲇᲈᲁᲈ r3 = ᲇᲈᲁᲈ.ᛲᛴᲁᛷ;
            ᛷᛷᛵᛶ.ᲇᛲᛲᛳ(r3);
            topActivity.startActivityForResult(intent, r3.ᛲᛲᛸᲈ);
        } catch (Throwable th) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300085614743552L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th);
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300145744285696L));
        }
    }

    public static int ᲈᛵᲇᛶ(Context context, int i) {
        return (int) (i * context.getResources().getDisplayMetrics().density);
    }
}
