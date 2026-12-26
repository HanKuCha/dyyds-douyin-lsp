package yyds;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᛶᛶ {
    public int ᛴᛱᛲᛵ;
    public byte ᛶᛴᛵᲁ = 1;
    public ᲁᲇᲀᛵ ᛸᛲᛵᲁ;
    public ᲁᲇᲀᛵ ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public final ᲁᲇᲀᛵ ᲈᛵᲇᛶ;

    public ᛴᲀᛶᛶ(ᲁᲇᲀᛵ r2) {
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r2;
    }

    public final void ᛶᛴᛵᲁ() {
        this.ᛶᛴᛵᲁ = (byte) 1;
        this.ᲇᛲᛲᛳ = this.ᲈᛵᲇᛶ;
        this.ᛴᛱᛲᛵ = 0;
    }

    public final boolean ᲈᛵᲇᛶ() {
        ᛵᲁᲀᲇ r0 = this.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ();
        int i = r0.ᛶᛴᛵᲁ(6);
        return !(i == 0 || ((ByteBuffer) r0.ᛸᛳᛱᛷ).get(i + r0.ᛴᛱᛲᛵ) == 0) || this.ᲇᛸᛵᛶ == 65039;
    }
}
