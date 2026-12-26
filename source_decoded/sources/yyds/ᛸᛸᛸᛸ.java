package yyds;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛸᛸᛸ extends CharacterStyle {
    public final boolean ᛶᛴᛵᲁ;
    public final boolean ᲈᛵᲇᛶ;

    public ᛸᛸᛸᛸ(boolean z, boolean z2) {
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = z2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.ᛶᛴᛵᲁ);
        textPaint.setStrikeThruText(this.ᲈᛵᲇᛶ);
    }
}
