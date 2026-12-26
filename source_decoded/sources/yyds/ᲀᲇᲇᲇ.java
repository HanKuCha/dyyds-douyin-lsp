package yyds;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲇᲇᲇ extends ᲇᲇᛳᛳ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲀᲇᲇᲇ(ᛶᲇᛱᛲ r1, byte b) {
        super(r1);
        this.ᛲᛲᛸᲈ = b;
    }

    @Override // yyds.ᲇᲇᛳᛳ
    public final int ᛸᛲᛵᲁ(ᛴᛶᛴᲀ r1, ᛳᛵᛳᛷ r2) {
        switch (this.ᛲᛲᛸᲈ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return r1.ᲇᛴᲈᲈ(r2);
            default:
                return r1.ᲈᛷᛵᛱ().ᲇᛴᲈᲈ(r2);
        }
    }

    @Override // yyds.ᲇᲇᛳᛳ
    public final Map ᲇᛲᛲᛳ(ᛴᛶᛴᲀ r1) {
        switch (this.ᛲᛲᛸᲈ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return r1.ᛵᛵᛴ().ᛶᛴᛵᲁ();
            default:
                return r1.ᲈᛷᛵᛱ().ᛵᛵᛴ().ᛶᛴᛵᲁ();
        }
    }

    @Override // yyds.ᲇᲇᛳᛳ
    public final long ᲈᛵᲇᛶ(ᛴᛶᛴᲀ r7, long j) {
        switch (this.ᛲᛲᛸᲈ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᛸᛵᲁ r6 = r7.ᛴᛸᲁᛷ;
                if (r6 != null) {
                    ᛱᲀᛲᛱ r8 = (ᛱᲀᛲᛱ) r6;
                    float[] fArr = r8.ᲈᛵᲇᛶ();
                    if (!r8.ᛶᛱᛳᛸ) {
                        j = ᛱᛵᲀᛸ.ᲈᛶᛱᛳ(fArr, j);
                    }
                }
                return ᲁᛱᛶᛷ.ᛳᲈᲁᛲ(j, r7.ᛱᛸᛷᛸ);
            default:
                long j2 = r7.ᲈᛷᛵᛱ().ᲈᛶᛱᛳ;
                return ᛳᛵᛸᛲ.ᛸᛲᛵᲁ((((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L), j);
        }
    }
}
