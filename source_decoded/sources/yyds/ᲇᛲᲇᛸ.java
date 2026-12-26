package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᛲᲇᛸ implements ᛳᛵᛳᲁ {
    public final ᛴᲇᛷᛶ ᛲᛲᛸᲈ;
    public final ᲀᛳᛱᲈ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛲᛸᲈᲁ ᛸᛳᛱᛷ;
    public boolean ᲁᲈᲁᛶ;

    public ᲇᛲᲇᛸ(ᛲᛸᲈᲁ r1, ᲀᛳᛱᲈ r2) {
        this.ᛸᛳᛱᛷ = r1;
        this.ᛴᛱᛲᛵ = r2;
        this.ᛲᛲᛸᲈ = new ᛴᲇᛷᛶ(((ᲁᛴᛸᛳ) r1.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ.ᛶᛴᛵᲁ());
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    public final void ᲈᛵᲇᛶ(ᛱᛳᛸᲈ r6) {
        ᛷᛳᛱᲁ r0;
        ᛴᛶᛲᲀ r1;
        ᛲᛸᲈᲁ r2 = this.ᛸᛳᛱᛷ;
        byte b = r2.ᛸᛲᛵᲁ;
        if (b != 6) {
            if (b != 5) {
                throw new IllegalStateException("state: " + ((int) r2.ᛸᛲᛵᲁ));
            }
            ᛴᲇᛷᛶ r3 = this.ᛲᛲᛸᲈ;
            ᛳᲀᲁᛲ r4 = r3.ᲇᛸᛵᛶ;
            r3.ᲇᛸᛵᛶ = ᛳᲀᲁᛲ.ᛸᛲᛵᲁ;
            r4.ᛶᛴᛵᲁ();
            r4.ᲈᛵᲇᛶ();
            r2.ᛸᛲᛵᲁ = (byte) 6;
            if (r6.size() <= 0 || (r0 = r2.ᛶᛴᛵᲁ) == null || (r1 = r0.ᲀᛵᛵᲁ) == null) {
                return;
            }
            ᲇᲁᛷᲀ.ᛸᛲᛵᲁ(r1, this.ᛴᛱᛲᛵ, r6);
        }
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r5) throws IOException {
        ᛲᛸᲈᲁ r0 = this.ᛸᛳᛱᛷ;
        try {
            return ((ᲁᛴᛸᛳ) r0.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ).ᲈᛶᛱᛳ(j, r5);
        } catch (IOException e) {
            r0.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ();
            ᲈᛵᲇᛶ(ᛲᛸᲈᲁ.ᛴᛱᛲᛵ);
            throw e;
        }
    }
}
