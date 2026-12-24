package yyds;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛱᛳᛲ extends Dialog {
    public final int ᛲᛲᛸᲈ;
    public final ᛲᛷᛳᲇ ᛴᛱᛲᛵ;
    public final int ᛸᛳᛱᛷ;
    public final int ᲀᛵᛵᲁ;
    public final int ᲁᲈᲁᛶ;

    public ᛳᛱᛳᛲ(Context context, ᛲᛷᛳᲇ r3) {
        super(context, 0);
        this.ᛴᛱᛲᛵ = r3;
        this.ᛲᛲᛸᲈ = -1;
        this.ᲁᲈᲁᛶ = -14606047;
        this.ᛸᛳᛱᛷ = -12434878;
        this.ᲀᛵᛵᲁ = -13980690;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
            window.setLayout(-1, -1);
            window.setGravity(17);
            window.addFlags(2);
            window.setDimAmount(0.4f);
        }
        Context context = getContext();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-347325960032256L);
        float f = context.getResources().getDisplayMetrics().density;
        int i = (int) (context.getResources().getDisplayMetrics().widthPixels * 0.92f);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setOnClickListener(new ᛵᲇᛴᲇ(this, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, -2);
        layoutParams.gravity = 17;
        linearLayout.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(20.0f * f);
        gradientDrawable.setColor(this.ᛲᛲᛸᲈ);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setClipToOutline(true);
        linearLayout.setOutlineProvider(new ᲈᲈᲀᛱ(f));
        linearLayout.setOnClickListener(new ᲀᲇᲈᛷ((byte) 2));
        ᛲᛷᛳᲇ r10 = this.ᛴᛱᛲᛵ;
        String str = r10.ᛶᛴᛵᲁ;
        String str2 = r10.ᲇᛸᛵᛶ;
        String str3 = r10.ᛸᛲᛵᲁ;
        String str4 = r10.ᲇᛲᛲᛳ;
        String str5 = r10.ᲈᛵᲇᛶ;
        if (str.length() > 0) {
            TextView textView = new TextView(context);
            textView.setText(str);
            textView.setTextSize(22.0f);
            textView.setTypeface(null, 1);
            textView.setTextColor(this.ᲁᲈᲁᛶ);
            int i2 = (int) (24.0f * f);
            textView.setPadding(i2, i2, i2, (int) (str5.length() == 0 ? 8.0f * f : 12.0f * f));
            linearLayout.addView(textView);
        }
        final byte b = 0;
        if (str5.length() > 0) {
            TextView textView2 = new TextView(context);
            textView2.setText(str5);
            textView2.setTextSize(16.0f);
            textView2.setTextColor(this.ᛸᛳᛱᛷ);
            textView2.setLineSpacing(0.0f, 1.5f);
            int i3 = (int) (24.0f * f);
            textView2.setPadding(i3, str.length() == 0 ? i3 : 0, i3, (int) (8.0f * f));
            linearLayout.addView(textView2);
        }
        if (str2.length() > 0 || str3.length() > 0 || str4.length() > 0) {
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            int i4 = (int) (12.0f * f);
            linearLayout2.setPadding(i4, (int) (8.0f * f), i4, (int) (16.0f * f));
            View view = new View(context);
            view.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
            linearLayout2.addView(view);
            if (str2.length() > 0) {
                linearLayout2.addView(ᛶᛴᛵᲁ(context, str2, null, f, new ᛷᛲᲁᛶ(this) { // from class: yyds.ᛱᲈᛸᛴ
                    public final /* synthetic */ ᛳᛱᛳᛲ ᛲᛲᛸᲈ;

                    {
                        this.ᛲᛲᛸᲈ = this;
                    }

                    @Override // yyds.ᛷᛲᲁᛶ
                    public final Object ᲈᛵᲇᛶ() {
                        byte b2 = b;
                        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        ᛳᛱᛳᛲ r2 = this.ᛲᛲᛸᲈ;
                        switch (b2) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                r2.ᛴᛱᛲᛵ.getClass();
                                r2.dismiss();
                                break;
                            case 1:
                                r2.ᛴᛱᛲᛵ.getClass();
                                r2.dismiss();
                                break;
                            default:
                                ᛷᛲᲁᛶ r0 = r2.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ;
                                if (r0 != null) {
                                    r0.ᲈᛵᲇᛶ();
                                }
                                r2.dismiss();
                                break;
                        }
                        return r1;
                    }
                }));
            }
            if (str3.length() > 0) {
                final byte b2 = 1;
                linearLayout2.addView(ᛶᛴᛵᲁ(context, str3, null, f, new ᛷᛲᲁᛶ(this) { // from class: yyds.ᛱᲈᛸᛴ
                    public final /* synthetic */ ᛳᛱᛳᛲ ᛲᛲᛸᲈ;

                    {
                        this.ᛲᛲᛸᲈ = this;
                    }

                    @Override // yyds.ᛷᛲᲁᛶ
                    public final Object ᲈᛵᲇᛶ() {
                        byte b3 = b2;
                        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        ᛳᛱᛳᛲ r2 = this.ᛲᛲᛸᲈ;
                        switch (b3) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                r2.ᛴᛱᛲᛵ.getClass();
                                r2.dismiss();
                                break;
                            case 1:
                                r2.ᛴᛱᛲᛵ.getClass();
                                r2.dismiss();
                                break;
                            default:
                                ᛷᛲᲁᛶ r0 = r2.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ;
                                if (r0 != null) {
                                    r0.ᲈᛵᲇᛶ();
                                }
                                r2.dismiss();
                                break;
                        }
                        return r1;
                    }
                }));
            }
            if (str4.length() > 0) {
                final byte b3 = 2;
                linearLayout2.addView(ᛶᛴᛵᲁ(context, str4, r10.ᛴᛱᛲᛵ, f, new ᛷᛲᲁᛶ(this) { // from class: yyds.ᛱᲈᛸᛴ
                    public final /* synthetic */ ᛳᛱᛳᛲ ᛲᛲᛸᲈ;

                    {
                        this.ᛲᛲᛸᲈ = this;
                    }

                    @Override // yyds.ᛷᛲᲁᛶ
                    public final Object ᲈᛵᲇᛶ() {
                        byte b4 = b3;
                        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        ᛳᛱᛳᛲ r2 = this.ᛲᛲᛸᲈ;
                        switch (b4) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                r2.ᛴᛱᛲᛵ.getClass();
                                r2.dismiss();
                                break;
                            case 1:
                                r2.ᛴᛱᛲᛵ.getClass();
                                r2.dismiss();
                                break;
                            default:
                                ᛷᛲᲁᛶ r0 = r2.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ;
                                if (r0 != null) {
                                    r0.ᲈᛵᲇᛶ();
                                }
                                r2.dismiss();
                                break;
                        }
                        return r1;
                    }
                }));
            }
            linearLayout.addView(linearLayout2);
        }
        frameLayout.addView(linearLayout);
        frameLayout.post(new ᲀᛱᛶ(linearLayout, (byte) 14));
        setContentView(frameLayout);
        setCancelable(r10.ᲁᲈᲁᛶ);
    }

    public final TextView ᛶᛴᛵᲁ(Context context, String str, Integer num, float f, ᛷᛲᲁᛶ r8) {
        TextView textView = new TextView(context);
        int iIntValue = num != null ? num.intValue() : this.ᲀᛵᛵᲁ;
        textView.setText(str);
        textView.setTextSize(16.0f);
        textView.setTypeface(null, 1);
        textView.setTextColor(iIntValue);
        textView.setGravity(17);
        int i = (int) (12.0f * f);
        int i2 = (int) (8.0f * f);
        textView.setPadding(i, i2, i, i2);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf((iIntValue & 16777215) | 436207616);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-347394679508992L);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(6.0f * f);
        gradientDrawable.setColor(-1);
        textView.setBackground(new RippleDrawable(colorStateListValueOf, null, gradientDrawable));
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setOnClickListener(new ᛴᛳᛱᛳ(r8, (byte) 1));
        return textView;
    }
}
