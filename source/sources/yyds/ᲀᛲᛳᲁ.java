package yyds;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemes.WardDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲀᛲᛳᲁ implements Runnable {
    public final /* synthetic */ boolean ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲀᛲᛳᲁ(Context context, ᛶᛷᛶᛸ r3, boolean z) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᲁᲈᲁᛶ = context;
        this.ᛸᛳᛱᛷ = r3;
        this.ᛲᛲᛸᲈ = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛸᛳᛱᛷ;
        Object obj2 = this.ᲁᲈᲁᛶ;
        boolean z = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                List list = (List) obj2;
                ᛶᲇᛸᛵ r2 = (ᛶᲇᛸᛵ) obj;
                if (!z || list.isEmpty()) {
                    return;
                }
                r2.ᛶᛵᛵᛷ(0);
                return;
            case 1:
                final Context context = (Context) obj2;
                final ᛶᛷᛶᛸ r3 = (ᛶᛷᛶᛸ) obj;
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null) {
                    context = topActivity;
                }
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-371386366824448L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-371420726562816L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
                Dialog dialog = new Dialog(context);
                dialog.requestWindowFeature(1);
                float f = context.getResources().getDisplayMetrics().density;
                if (z) {
                    i2 = -5328712;
                    i3 = -15395302;
                    i4 = -855051;
                    i5 = -14473941;
                    i = -1;
                } else {
                    i = -14737372;
                    i2 = -9671050;
                    i3 = -526344;
                    i4 = -14342613;
                    i5 = -1;
                }
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(i3);
                float f2 = 18.0f * f;
                gradientDrawable.setCornerRadii(new float[]{f2, f2, f2, f2, 0.0f, 0.0f, 0.0f, 0.0f});
                linearLayout.setBackground(gradientDrawable);
                linearLayout.setPadding(ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(16, f), ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(8, f), ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(16, f), 0);
                View view = new View(context);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(z ? -11118496 : -2960425);
                gradientDrawable2.setCornerRadius(ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(2, f));
                view.setBackground(gradientDrawable2);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(36, f), ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(4, f));
                layoutParams.gravity = 1;
                layoutParams.bottomMargin = ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(8, f);
                linearLayout.addView(view, layoutParams);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setGravity(16);
                linearLayout2.setOrientation(0);
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(1);
                TextView textView = new TextView(context);
                String str = r3.ᛶᛴᛵᲁ;
                String str2 = r3.ᲈᛵᲇᛶ;
                textView.setText(str);
                textView.setTextSize(20.0f);
                textView.setTypeface(textView.getTypeface(), 1);
                textView.setTextColor(i);
                textView.setMaxLines(1);
                linearLayout3.addView(textView);
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                    i6 = 0;
                } else {
                    TextView textView2 = new TextView(context);
                    textView2.setText(str2);
                    textView2.setTextSize(12.0f);
                    textView2.setTextColor(i2);
                    textView2.setMaxLines(2);
                    i6 = 0;
                    textView2.setPadding(0, ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(3, f), 0, 0);
                    linearLayout3.addView(textView2);
                }
                linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(i6, -2, 1.0f));
                TextView textView3 = new TextView(context);
                textView3.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-371459381268480L));
                textView3.setTextSize(14.0f);
                textView3.setGravity(17);
                textView3.setTextColor(-119723);
                float f3 = ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(10, f);
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setColor(-1);
                gradientDrawable3.setCornerRadius(f3);
                textView3.setBackground(new RippleDrawable(ColorStateList.valueOf(587082837), null, gradientDrawable3));
                int i7 = 14;
                textView3.setPadding(ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(14, f), ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(9, f), ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(14, f), ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(9, f));
                textView3.setOnClickListener(new ᛶᛱᛳᛸ(dialog, (byte) 15));
                linearLayout2.addView(textView3);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                int i8 = 12;
                layoutParams2.bottomMargin = ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(12, f);
                linearLayout.addView(linearLayout2, layoutParams2);
                LinearLayout linearLayout4 = new LinearLayout(context);
                linearLayout4.setOrientation(1);
                linearLayout4.setPadding(0, 0, 0, ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(10, f));
                Iterator it = r3.ᲇᛲᛲᛳ.iterator();
                while (it.hasNext()) {
                    ᛳᛱᛴᛸ r9 = (ᛳᛱᛴᛸ) it.next();
                    LinearLayout linearLayout5 = new LinearLayout(context);
                    linearLayout5.setOrientation(1);
                    boolean z2 = z;
                    Iterator it2 = it;
                    linearLayout5.setPadding(ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(i7, f), ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(i8, f), ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(i7, f), ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(i8, f));
                    GradientDrawable gradientDrawable4 = new GradientDrawable();
                    gradientDrawable4.setColor(i5);
                    gradientDrawable4.setCornerRadius(ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(14, f));
                    linearLayout5.setBackground(gradientDrawable4);
                    TextView textView4 = new TextView(context);
                    textView4.setText(r9.ᛶᛴᛵᲁ);
                    textView4.setTextSize(13.0f);
                    textView4.setTypeface(textView4.getTypeface(), 1);
                    textView4.setTextColor(-119723);
                    textView4.setPadding(0, 0, 0, ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(5, f));
                    linearLayout5.addView(textView4);
                    int i9 = 0;
                    for (Iterator it3 = r9.ᲈᛵᲇᛶ.iterator(); it3.hasNext(); it3 = it3) {
                        Object next = it3.next();
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                            throw null;
                        }
                        ᲇᲀᛶᛲ r10 = (ᲇᲀᛶᛲ) next;
                        if (i9 > 0) {
                            View view2 = new View(context);
                            view2.setBackgroundColor(i2 & 587202559);
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 1);
                            layoutParams3.topMargin = ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(7, f);
                            layoutParams3.bottomMargin = ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(7, f);
                            linearLayout5.addView(view2, layoutParams3);
                        }
                        TextView textView5 = new TextView(context);
                        Object obj3 = r10.ᛴᛱᛲᛵ;
                        Object obj4 = r10.ᛲᛲᛸᲈ;
                        textView5.setText((CharSequence) obj3);
                        textView5.setTextSize(11.0f);
                        textView5.setTextColor(i2);
                        linearLayout5.addView(textView5);
                        TextView textView6 = new TextView(context);
                        textView6.setText((CharSequence) obj4);
                        textView6.setTextSize(13.0f);
                        textView6.setTextColor(i4);
                        textView6.setTextIsSelectable(true);
                        textView6.setLineSpacing(ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(2, f), 1.0f);
                        String str3 = (String) obj4;
                        if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-371519510810624L), false) || ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-371536690679808L), false) || ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-371545280614400L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-371553870548992L), true)) {
                            textView6.setTypeface(Typeface.MONOSPACE);
                        }
                        linearLayout5.addView(textView6);
                        i9 = i10;
                    }
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams4.bottomMargin = ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(10, f);
                    linearLayout4.addView(linearLayout5, layoutParams4);
                    z = z2;
                    it = it2;
                    i7 = 14;
                    i8 = 12;
                }
                boolean z3 = z;
                ScrollView scrollView = new ScrollView(context);
                scrollView.setFillViewport(true);
                final byte b2 = 0;
                scrollView.setClipToPadding(false);
                scrollView.addView(linearLayout4, new FrameLayout.LayoutParams(-1, -2));
                linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                LinearLayout linearLayout6 = new LinearLayout(context);
                linearLayout6.setOrientation(0);
                linearLayout6.setGravity(17);
                linearLayout6.setPadding(0, ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(8, f), 0, ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(12, f));
                TextView textView7 = ᲀᛵᛴᛶ.ᲇᛸᛵᛶ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-371472266170368L), i4, f, new ᛷᛲᲁᛶ() { // from class: yyds.ᛲᛴᛷᛴ
                    @Override // yyds.ᛷᛲᲁᛶ
                    public final Object ᲈᛵᲇᛶ() {
                        byte b3 = b2;
                        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        Context context2 = context;
                        ᛶᛷᛶᛸ r11 = r3;
                        switch (b3) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛱᲇᛵ r0 = ᛱᲇᛵ.ᛲᛲᛸᲈ;
                                StringBuilder sb = new StringBuilder(r11.ᛶᛴᛵᲁ);
                                sb.append('\n');
                                String str4 = r11.ᲈᛵᲇᛶ;
                                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
                                    sb.append(str4);
                                    sb.append('\n');
                                }
                                for (ᛳᛱᛴᛸ r5 : r11.ᲇᛲᛲᛳ) {
                                    sb.append('\n');
                                    sb.append("[" + r5.ᛶᛴᛵᲁ + ']');
                                    sb.append('\n');
                                    for (ᲇᲀᛶᛲ r6 : r5.ᲈᛵᲇᛶ) {
                                        String str5 = (String) r6.ᛴᛱᛲᛵ;
                                        String str6 = (String) r6.ᛲᛲᛸᲈ;
                                        sb.append(str5);
                                        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87789676269568L));
                                        sb.append(str6);
                                        sb.append('\n');
                                    }
                                }
                                r0.ᛲᛲᛸᲈ(context2, ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(sb.toString()).toString(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-371583935320064L));
                                break;
                            default:
                                ᛱᲇᛵ.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ(context2, r11.ᛸᛲᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-371618295058432L));
                                break;
                        }
                        return r1;
                    }
                });
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(44, f), 1.0f);
                layoutParams5.setMarginEnd(ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(6, f));
                linearLayout6.addView(textView7, layoutParams5);
                final byte b3 = 1;
                TextView textView8 = ᲀᛵᛴᛶ.ᲇᛸᛵᛶ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-371493741006848L), i4, f, new ᛷᛲᲁᛶ() { // from class: yyds.ᛲᛴᛷᛴ
                    @Override // yyds.ᛷᛲᲁᛶ
                    public final Object ᲈᛵᲇᛶ() {
                        byte b4 = b3;
                        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        Context context2 = context;
                        ᛶᛷᛶᛸ r11 = r3;
                        switch (b4) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛱᲇᛵ r0 = ᛱᲇᛵ.ᛲᛲᛸᲈ;
                                StringBuilder sb = new StringBuilder(r11.ᛶᛴᛵᲁ);
                                sb.append('\n');
                                String str4 = r11.ᲈᛵᲇᛶ;
                                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
                                    sb.append(str4);
                                    sb.append('\n');
                                }
                                for (ᛳᛱᛴᛸ r5 : r11.ᲇᛲᛲᛳ) {
                                    sb.append('\n');
                                    sb.append("[" + r5.ᛶᛴᛵᲁ + ']');
                                    sb.append('\n');
                                    for (ᲇᲀᛶᛲ r6 : r5.ᲈᛵᲇᛶ) {
                                        String str5 = (String) r6.ᛴᛱᛲᛵ;
                                        String str6 = (String) r6.ᛲᛲᛸᲈ;
                                        sb.append(str5);
                                        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87789676269568L));
                                        sb.append(str6);
                                        sb.append('\n');
                                    }
                                }
                                r0.ᛲᛲᛸᲈ(context2, ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(sb.toString()).toString(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-371583935320064L));
                                break;
                            default:
                                ᛱᲇᛵ.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ(context2, r11.ᛸᛲᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-371618295058432L));
                                break;
                        }
                        return r1;
                    }
                });
                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(44, f), 1.0f);
                layoutParams6.setMarginStart(ᲀᛵᛴᛶ.ᛶᛲᲁᲀ(6, f));
                linearLayout6.addView(textView8, layoutParams6);
                linearLayout.addView(linearLayout6, new LinearLayout.LayoutParams(-1, -2));
                dialog.setContentView(linearLayout);
                dialog.setCanceledOnTouchOutside(true);
                dialog.setCancelable(true);
                Window window = dialog.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(0));
                    window.addFlags(2);
                    window.setDimAmount(0.48f);
                    window.setGravity(80);
                    window.setNavigationBarColor(z3 ? -15395302 : -526344);
                }
                dialog.show();
                Window window2 = dialog.getWindow();
                if (window2 != null) {
                    window2.setLayout(-1, (int) (context.getResources().getDisplayMetrics().heightPixels * 0.9f));
                    return;
                }
                return;
            default:
                WardDatabase wardDatabase = (WardDatabase) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!z) {
                    wardDatabase.ᲁᛱᲇᛳ().ᛶᛴᛵᲁ();
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                ᲈᲀᲇᛳ r0 = wardDatabase.ᲁᛱᲇᛳ();
                r0.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344784869888000L);
                ᛸᛴᛷᛷ.ᛸᛳᛶᲁ(r0.ᛶᛴᛵᲁ, new ᛵᛸᲈᲈ(r0, arrayList));
                return;
        }
    }

    public /* synthetic */ ᲀᛲᛳᲁ(byte b, Object obj, Object obj2, boolean z) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = obj2;
    }
}
