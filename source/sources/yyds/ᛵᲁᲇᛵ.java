package yyds;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲁᲇᛵ extends ᛳᛵᲁᲈ {
    public final TextView ᛵᲇᛴᲇ;
    public final TextView ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᲁᲇᛵ(LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(linearLayout);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329059464122368L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329098118828032L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329123888631808L);
        this.ᲈᛶᛱᛳ = textView;
        this.ᛵᲇᛴᲇ = textView2;
    }

    public final void ᛸᛳᛶᲁ(boolean z) {
        GradientDrawable gradientDrawable;
        TextView textView = this.ᛵᲇᛴᲇ;
        Context context = textView.getContext();
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -329179723206656L : -329192608108544L));
        textView.setTextColor(z ? context.getColor(1711669401) : context.getColor(1711669509));
        if (z) {
            gradientDrawable = ᛱᲇᛵ.ᛲᛴᲁᛷ(context.getColor(1711669384), ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(16));
        } else {
            int color = context.getColor(1711669522);
            int i = ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(16);
            int color2 = context.getColor(1711669366);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(color);
            gradientDrawable2.setCornerRadius(i);
            gradientDrawable2.setStroke(1, color2);
            gradientDrawable = gradientDrawable2;
        }
        textView.setBackground(gradientDrawable);
    }
}
