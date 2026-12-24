package yyds;

import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᲁᛳᛱ extends ᛷᲈᛱᛶ {
    public final /* synthetic */ ᛶᛳᛱᛵ ᛷᲈᛸᲀ;
    public final /* synthetic */ TextView ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ int ᲁᲈᛳᛸ;

    public ᛱᲁᛳᛱ(TextView textView, Object obj, ᛶᛳᛱᛵ r3, int i) {
        this.ᛸᛳᛱᛷ = textView;
        this.ᲀᛵᛵᲁ = obj;
        this.ᛷᲈᛸᲀ = r3;
        this.ᲁᲈᛳᛸ = i;
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᲁᛵᲀᛵ(Drawable drawable) {
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᲈᛵᲇᛶ(Object obj) {
        Drawable drawable = (Drawable) obj;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-639083088449536L);
        TextView textView = this.ᛸᛳᛱᛷ;
        if (textView.getTag(1711866356) == this.ᲀᛵᛵᲁ) {
            CharSequence text = textView.getText();
            Spannable spannable = text instanceof Spannable ? (Spannable) text : null;
            if (spannable != null) {
                ᛶᛳᛱᛵ r2 = this.ᛷᲈᛸᲀ;
                if (r2.ᲇᛲᛲᛳ <= spannable.length()) {
                    ᛶᲀᛱᛴ.ᛶᛴᛵᲁ.getClass();
                    ᛶᲀᛱᛴ.ᛶᛴᛵᲁ(spannable, r2, drawable, this.ᲁᲈᛳᛸ);
                    textView.invalidate();
                    textView.requestLayout();
                }
            }
        }
    }
}
