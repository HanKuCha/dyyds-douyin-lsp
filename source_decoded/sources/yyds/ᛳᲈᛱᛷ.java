package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲈᛱᛷ extends ᛲᲁᛵᲈ {
    public final /* synthetic */ ᛲᲁᛵᲈ ᛶᛴᛵᲁ;

    public ᛳᲈᛱᛷ(ᛲᲁᛵᲈ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final String toString() {
        return "NullSafeTypeAdapter[" + this.ᛶᛴᛵᲁ + "]";
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) {
        if (obj == null) {
            r1.ᲇᲈᛱᛵ();
        } else {
            this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(r1, obj);
        }
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r3) throws IOException {
        if (r3.ᛷᲀᛴᛱ() != 9) {
            return this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r3);
        }
        r3.ᲀᲈᛳᲁ();
        return null;
    }
}
