package yyds;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲈᛵᛲ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Button ᛲᛴᲁᛷ;
    public final /* synthetic */ LinkedHashMap ᛵᛷᛶ;
    public final /* synthetic */ Aweme ᛵᲇᛴᲇ;
    public final /* synthetic */ ᛱᛵᛶᛱ ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛸᛸᲇᛴ ᛷᲈᛸᲀ;
    public final /* synthetic */ Context ᛸᛳᛶᲁ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛱᲀᲀᲇ ᲁᛱᲇᛳ;
    public final /* synthetic */ LinearLayout ᲁᛵᲀᛵ;
    public final /* synthetic */ TextView ᲁᲈᛳᛸ;
    public final /* synthetic */ Map ᲇᲈᛱᛵ;
    public final /* synthetic */ ᛱᛷᲇᛸ ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᲈᛵᛲ(ᛶᲀᛳᛲ r1, ᛸᛸᲇᛴ r2, TextView textView, ᛱᛵᛶᛱ r4, ᛱᲀᲀᲇ r5, Button button, Map map, LinkedHashMap linkedHashMap, Context context, LinearLayout linearLayout, ᛱᛷᲇᛸ r11, Aweme aweme, ᛲᛲᛷ r13) {
        super(2, r13);
        this.ᲀᛵᛵᲁ = r1;
        this.ᛷᲈᛸᲀ = r2;
        this.ᲁᲈᛳᛸ = textView;
        this.ᛶᛲᲁᲀ = r4;
        this.ᲁᛱᲇᛳ = r5;
        this.ᛲᛴᲁᛷ = button;
        this.ᲇᲈᛱᛵ = map;
        this.ᛵᛷᛶ = linkedHashMap;
        this.ᛸᛳᛶᲁ = context;
        this.ᲁᛵᲀᛵ = linearLayout;
        this.ᲈᛶᛱᛳ = r11;
        this.ᛵᲇᛴᲇ = aweme;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᛶᲀᛳᛲ r13 = this.ᲀᛵᛵᲁ;
        if (r13.ᛴᛱᛲᛵ == this.ᛷᲈᛸᲀ) {
            r13.ᛴᛱᛲᛵ = null;
            ᛸᛴᛷᛷ.ᛸᛲᛵᲁ(this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, false);
            TextView textView = this.ᲁᲈᛳᛸ;
            ᛱᛵᛶᛱ r0 = this.ᛶᛲᲁᲀ;
            textView.setText(r0.ᛶᛴᛵᲁ);
            for (ᛱᲈᲇᛳ r8 : r0.ᲈᛵᲇᛶ) {
                ᛱᛷᲇᛸ r5 = this.ᲈᛶᛱᛳ;
                Context context = this.ᛸᛳᛶᲁ;
                ᲁᛵᛶᛲ r4 = new ᲁᛵᛶᛲ(r5, context, this.ᛵᲇᛴᲇ, r8, (byte) 2);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                int i = ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(12);
                int i2 = ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(6);
                int i3 = ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(8);
                linearLayout.setPadding(i, i2, i3, ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(6));
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(12));
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.colorBackgroundFloating});
                try {
                    int color = typedArrayObtainStyledAttributes.getColor(0, context.getColor(1711669323));
                    typedArrayObtainStyledAttributes.recycle();
                    gradientDrawable.setColor(color);
                    gradientDrawable.setStroke(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(1), context.getColor(1711669366));
                    linearLayout.setBackground(gradientDrawable);
                    TextView textView2 = new TextView(context);
                    textView2.setText(r8.ᲈᛵᲇᛶ());
                    TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{R.attr.textColorPrimary});
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(i3);
                    try {
                        int color2 = typedArrayObtainStyledAttributes2.getColor(0, context.getColor(1711669495));
                        typedArrayObtainStyledAttributes2.recycle();
                        textView2.setTextColor(color2);
                        textView2.setTextSize(14.0f);
                        linearLayout.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
                        ᛸᛴᛷᛷ.ᲈᛵᲇᛶ(context, linearLayout, "复制", 1711800448, new ᲀᛶᛱᲀ(context, r8, (byte) 17));
                        ᛸᛴᛷᛷ.ᲈᛵᲇᛶ(context, linearLayout, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(r8 instanceof ᲇᲁᲁᲈ ? -392225548144640L : -392247022981120L), 1711800585, r4);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams.bottomMargin = ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(8);
                        this.ᲁᛵᲀᛵ.addView(linearLayout, layoutParams);
                    } catch (Throwable th) {
                        typedArrayObtainStyledAttributes2.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th2;
                }
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        ᛵᲈᛵᛲ r0 = (ᛵᲈᛵᛲ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2);
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        r0.ᛲᛴᲁᛷ(r1);
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r16) {
        return new ᛵᲈᛵᛲ(this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, r16);
    }
}
