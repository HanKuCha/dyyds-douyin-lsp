package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛷᛳᛸ extends ᛲᲁᛵᲈ {
    public static final ᛱᲇᛴᛷ ᲈᛵᲇᛶ = new ᛱᲇᛴᛷ(new ᛵᛷᛳᛸ(2), (byte) 0);
    public final int ᛶᛴᛵᲁ;

    public ᛵᛷᛳᛸ(int i) {
        this.ᛶᛴᛵᲁ = i;
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) throws IOException {
        r1.ᛳᲈᲁᛲ((Number) obj);
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r4) throws IOException {
        int i = r4.ᛷᲀᛴᛱ();
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 == 5 || i2 == 6) {
            return ᲁᛲᲀᛸ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r4);
        }
        if (i2 == 8) {
            r4.ᲀᲈᛳᲁ();
            return null;
        }
        throw new ᲁᛶᲇᛲ("Expecting number, got: " + ᲁᛴᛸᛱ.ᛳᲈᲁᛲ(i) + "; at path " + r4.ᛲᛴᲁᛷ(false));
    }
}
