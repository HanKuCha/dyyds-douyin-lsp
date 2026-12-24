package yyds;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛲᛵᛲ extends ᛱᛶᛴᛷ {
    public final ArrayList ᲈᛵᲇᛶ;

    public ᲁᛲᛵᛲ(ArrayList arrayList) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-348532845842432L);
        this.ᲈᛵᲇᛶ = arrayList;
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-348558615646208L);
        Context context = viewGroup.getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(10), ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(6), ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(8), ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(6));
        int color = context.getColor(1711669323);
        int i2 = ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(12);
        int color2 = context.getColor(1711669366);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(i2);
        gradientDrawable.setStroke(1, color2);
        linearLayout.setBackground(gradientDrawable);
        ᲈᲁᲀᲀ r2 = new ᲈᲁᲀᲀ(-1, ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(48));
        ((ViewGroup.MarginLayoutParams) r2).bottomMargin = ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(6);
        linearLayout.setLayoutParams(r2);
        TextView textView = new TextView(context);
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-348588680417280L));
        textView.setTextSize(18.0f);
        textView.setGravity(17);
        textView.setTextColor(context.getColor(1711669509));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(15.0f);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        textView2.setTextColor(context.getColor(1711669495));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(13.0f);
        textView3.setTypeface(typeface);
        textView3.setGravity(17);
        textView3.setClickable(true);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(36), -1));
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textView3, new LinearLayout.LayoutParams(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(60), ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(28)));
        return new ᛵᲁᲇᛵ(linearLayout, textView2, textView3);
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲈᛵᲇᛶ.size();
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r3, int i) {
        ᛵᲁᲇᛵ r4 = (ᛵᲁᲇᛵ) r3;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-348597270351872L);
        ᲀᛲᲇᛸ r2 = (ᲀᛲᲇᛸ) this.ᲈᛵᲇᛶ.get(i);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329158248370176L);
        r4.ᲈᛶᛱᛳ.setText(r2.ᲈᛵᲇᛶ);
        List list = ᲁᲇᲇᛴ.ᛶᛴᛵᲁ;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        r4.ᛸᛳᛶᲁ(!ᛷᛸᛵᛴ.ᛲᲈᛳᲀ().contains(r2.ᛶᛴᛵᲁ));
        r4.ᛵᲇᛴᲇ.setOnClickListener(new ᛲᛲᛸᲈ(r2, r4, (byte) 26));
    }
}
