package yyds;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᛴᲈ extends CharacterStyle {
    public final int ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public final float ᲇᛲᛲᛳ;
    public final float ᲈᛵᲇᛶ;

    public ᛸᛲᛴᲈ(float f, float f2, float f3, int i) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = f;
        this.ᲇᛲᛲᛳ = f2;
        this.ᛸᛲᛵᲁ = f3;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.ᛸᛲᛵᲁ, this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ, this.ᛶᛴᛵᲁ);
    }
}
