package yyds;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛶᛲᛸ extends CharacterStyle implements UpdateAppearance {
    public final float ᛲᛲᛸᲈ;
    public final ᛵᛶᲈᛱ ᛴᛱᛲᛵ;
    public final ᛱᛸᲇᛱ ᛸᛳᛱᛷ;
    public final ᛳᛷᲀᛴ ᲁᲈᲁᛶ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(new ᛶᲁᛲᛵ(9205357640488583168L));

    public ᛸᛶᛲᛸ(ᛵᛶᲈᛱ r3, float f) {
        this.ᛴᛱᛲᛵ = r3;
        this.ᛲᛲᛸᲈ = f;
        ᛷᲀᛴᛱ r4 = new ᛷᲀᛴᛱ(this, (byte) 25);
        ᲁᛴᛱᛵ r5 = ᲈᛲᛴᛸ.ᛶᛴᛵᲁ;
        this.ᛸᛳᛱᛷ = new ᛱᛸᲇᛱ(r4);
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        ᛱᲈᛳᛲ.ᲈᛴᛱᲇ(textPaint, this.ᛲᛲᛸᲈ);
        textPaint.setShader((Shader) this.ᛸᛳᛱᛷ.getValue());
    }
}
