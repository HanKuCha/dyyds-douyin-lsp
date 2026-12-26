package yyds;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲇᲇᲀ implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i6)) != layout.getLineCount() - 1) {
            return;
        }
        ThreadLocal threadLocal = ᛶᛴᛶ.ᛶᛴᛵᲁ;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float f = ᲈᲀᛳᛷ.ᛲᛴᲁᛷ(layout, lineForOffset, paint) + ᲈᲀᛳᛷ.ᲁᛱᲇᛳ(layout, lineForOffset, paint);
            if (f == 0.0f) {
                return;
            }
            canvas.translate(f, 0.0f);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return 0;
    }
}
