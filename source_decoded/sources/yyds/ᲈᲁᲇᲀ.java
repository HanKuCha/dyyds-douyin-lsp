package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲁᲇᲀ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ ᲁᛵᲈᛶ ᛲᛲᛸᲈ;
    public final ᛶᛲᲀᲇ ᛴᛱᛲᛵ;

    public ᲈᲁᲇᲀ(ᲁᛵᲈᛶ r1, ᛶᛲᲀᲇ r2) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᛴᛱᛲᛵ = r2;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        ᲁᛵᲈᛶ r0 = this.ᛲᛲᛸᲈ;
        ᛶᛲᲀᲇ r1 = this.ᛴᛱᛲᛵ;
        try {
            if (!r1.ᲈᛵᲇᛶ(true, this)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            while (r1.ᲈᛵᲇᛶ(false, this)) {
            }
            r0.ᲈᛵᲇᛶ(1, 9, null);
            ᛷᲇᛱᛳ.ᲈᛵᲇᛶ(r1);
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        } catch (IOException e) {
            r0.ᲈᛵᲇᛶ(2, 2, e);
        } catch (Throwable th) {
            r0.ᲈᛵᲇᛶ(3, 3, null);
            ᛷᲇᛱᛳ.ᲈᛵᲇᛶ(r1);
            throw th;
        }
    }
}
