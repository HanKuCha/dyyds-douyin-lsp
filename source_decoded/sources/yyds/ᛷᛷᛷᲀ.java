package yyds;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛷᛷᲀ extends CharacterStyle implements UpdateAppearance {
    public final ᛸᲁᛴᛵ ᛴᛱᛲᛵ;

    public ᛷᛷᛷᲀ(ᛸᲁᛴᛵ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            ᛷᲈᛵᛶ r0 = ᛷᲈᛵᛶ.ᲁᲈᛳᛸ;
            ᛸᲁᛴᛵ r1 = this.ᛴᛱᛲᛵ;
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1, r0)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(r1 instanceof ᲀᛶᲇᛳ)) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
            textPaint.setStyle(Paint.Style.STROKE);
            textPaint.setStrokeWidth(((ᲀᛶᲇᛳ) r1).ᲁᲈᛳᛸ);
            textPaint.setStrokeMiter(4.0f);
            textPaint.setStrokeJoin(Paint.Join.MITER);
            textPaint.setStrokeCap(Paint.Cap.BUTT);
            textPaint.setPathEffect(null);
        }
    }
}
