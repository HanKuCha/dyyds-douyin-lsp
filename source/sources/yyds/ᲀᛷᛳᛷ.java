package yyds;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛷᛳᛷ {
    public static final ᲀᛷᛳᛷ ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377837407703040L);
        ᛶᛴᛵᲁ = new ᲀᛷᛳᛷ();
    }

    public static void ᛶᛴᛵᲁ(ᛷᛳᛸᛳ r19, ᛱᛱᛷᲀ r20, boolean z, int i) {
        String strValueOf;
        String str;
        int i2 = r20.ᛸᛲᛵᲁ;
        View view = ᛸᲁᲇᛱ.ᲀᛵᛵᲁ(i2);
        int visibility = view != null ? view.getVisibility() : 8;
        if (visibility == 0) {
            strValueOf = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377382141169664L);
        } else if (visibility != 4) {
            strValueOf = visibility != 8 ? String.valueOf(visibility) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377459450580992L);
        } else {
            strValueOf = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377416500908032L);
        }
        int i3 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(ᛶᛵᲈ.ᲇᛵᲀᛷ((view != null ? view.getAlpha() : 1.0f) * 100.0f), 0, 100);
        String name = view != null ? view.getClass().getName() : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377480925417472L);
        TextView textView = r19.ᲁᲈᛳᛸ;
        SeekBar seekBar = r19.ᲁᲈᲁᛶ;
        TextView textView2 = r19.ᛶᛲᲁᲀ;
        TextView textView3 = r19.ᛸᛳᛱᛷ;
        TextView textView4 = r19.ᲁᛱᲇᛳ;
        TextView textView5 = r19.ᲀᛵᛵᲁ;
        TextView textView6 = r19.ᛲᛲᛸᲈ;
        textView.setText(r20.ᲇᛲᛲᛳ);
        r19.ᛷᲈᛸᲀ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377498105286656L) + r20.ᲈᛵᲇᛶ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377536759992320L) + i2);
        textView5.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377592594567168L).concat(name));
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377626954305536L));
        sb.append(strValueOf);
        textView4.setText(sb.toString());
        textView3.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377682788880384L) + i3 + '%');
        textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -377717148618752L : -377734328487936L));
        textView2.setTextColor(z ? i : -2130706433);
        RelativeLayout relativeLayout = r19.ᛴᛱᛲᛵ;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(10));
        if (z) {
            gradientDrawable.setColor((16777215 & i) | 570425344);
            gradientDrawable.setStroke(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(1), i);
        } else {
            gradientDrawable.setColor(335544320);
            gradientDrawable.setStroke(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(1), 536870911);
        }
        relativeLayout.setBackground(gradientDrawable);
        seekBar.setProgress(i3);
        seekBar.setEnabled(view != null);
        textView6.setEnabled(view != null);
        textView6.setAlpha(view != null ? 1.0f : 0.5f);
        if (view == null) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377755803324416L);
        } else {
            str = view.getVisibility() == 0 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377772983193600L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377785868095488L);
        }
        textView6.setText(str);
        int i4 = view != null ? -1076372253 : 2141893309;
        textView5.setTextColor(i4);
        textView4.setTextColor(i4);
        textView3.setTextColor(i4);
    }
}
