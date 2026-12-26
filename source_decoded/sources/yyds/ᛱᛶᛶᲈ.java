package yyds;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛶᛶᲈ extends ᛷᲀᛸᛶ {
    public final ᛳᛷᲀᛴ ᛲᛴᲁᛷ;
    public boolean ᲇᲈᛱᛵ;

    public ᛱᛶᛶᲈ(Context context) {
        super(context);
        this.ᛲᛴᲁᛷ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(null);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return ᛱᛶᛶᲈ.class.getName();
    }

    @Override // yyds.ᛷᲀᛸᛶ
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.ᲇᲈᛱᛵ;
    }

    public final void setContent(ᛶᲀᲇᲁ r2) {
        this.ᲇᲈᛱᛵ = true;
        this.ᛲᛴᲁᛷ.setValue(r2);
        if (isAttachedToWindow() || getComposeViewContext$ui() != null) {
            ᲇᛸᛵᛶ();
        }
    }

    @Override // yyds.ᛷᲀᛸᛶ
    public final void ᛶᛴᛵᲁ(ᛶᲁᲀᲁ r6, int i) {
        r6.ᲇᛳᛸᛱ(420213850);
        byte b = 2;
        int i2 = (r6.ᲁᲈᲁᛶ(this) ? 4 : 2) | i;
        if (r6.ᛶᛵ(i2 & 1, (i2 & 3) != 2)) {
            ᛶᲀᲇᲁ r0 = (ᛶᲀᲇᲁ) this.ᛲᛴᲁᛷ.getValue();
            if (r0 == null) {
                r6.ᛷᲀᛸᛶ(-1238823553);
            } else {
                r6.ᛷᲀᛸᛶ(98585282);
                r0.ᛴᛱᛲᛵ(r6, 0);
            }
            r6.ᲇᲈᛱᛵ(false);
        } else {
            r6.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r7 = r6.ᛸᛳᛶᲁ();
        if (r7 != null) {
            r7.ᛸᛲᛵᲁ = new ᛳᛱᲈᛳ(this, i, b);
        }
    }
}
