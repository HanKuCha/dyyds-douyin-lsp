package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᲁᛳ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ ᲁᛵᲈᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ int ᛸᛳᛱᛷ;
    public final /* synthetic */ int ᲁᲈᲁᛶ;

    public /* synthetic */ ᛸᲁᛳ(ᲁᛵᲈᛶ r1, int i, int i2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = i;
        this.ᛸᛳᛱᛷ = i2;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        int i = this.ᛸᛳᛱᛷ;
        int i2 = this.ᲁᲈᲁᛶ;
        ᲁᛵᲈᛶ r6 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                try {
                    r6.ᲁᛵᛵᛶ.ᲁᛱᲇᛳ(i2, i);
                } catch (IOException e) {
                    r6.ᲈᛵᲇᛶ(2, 2, e);
                }
                break;
            default:
                try {
                    r6.ᲁᛵᛵᛶ.ᲀᛵᛵᲁ(i2, i, true);
                } catch (IOException e2) {
                    r6.ᲈᛵᲇᛶ(2, 2, e2);
                }
                break;
        }
        return r1;
        return r1;
    }
}
