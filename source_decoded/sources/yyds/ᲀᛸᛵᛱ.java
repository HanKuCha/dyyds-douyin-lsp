package yyds;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲀᛸᛵᛱ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ ᲁᛵᲈᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 2;
    public final /* synthetic */ int ᲁᲈᲁᛶ;

    public /* synthetic */ ᲀᛸᛵᛱ(ᲁᛵᲈᛶ r1, int i, int i2) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = i;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛵᲈᛶ r0 = this.ᛲᛲᛸᲈ;
                int i = this.ᲁᲈᲁᛶ;
                r0.ᲇᲈᛱᛵ.getClass();
                try {
                    r0.ᲁᛵᛵᛶ.ᲁᛱᲇᛳ(i, 9);
                    synchronized (r0) {
                        r0.ᛱᛸᛷᛸ.remove(Integer.valueOf(i));
                    }
                } catch (IOException unused) {
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 1:
                ᲁᛵᲈᛶ r1 = this.ᛲᛲᛸᲈ;
                int i2 = this.ᲁᲈᲁᛶ;
                r1.ᲇᲈᛱᛵ.getClass();
                try {
                    r1.ᲁᛵᛵᛶ.ᲁᛱᲇᛳ(i2, 9);
                    synchronized (r1) {
                        r1.ᛱᛸᛷᛸ.remove(Integer.valueOf(i2));
                    }
                } catch (IOException unused2) {
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                ᲁᛵᲈᛶ r2 = this.ᛲᛲᛸᲈ;
                int i3 = this.ᲁᲈᲁᛶ;
                r2.ᲇᲈᛱᛵ.getClass();
                synchronized (r2) {
                    r2.ᛱᛸᛷᛸ.remove(Integer.valueOf(i3));
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }

    public /* synthetic */ ᲀᛸᛵᛱ(ᲁᛵᲈᛶ r1, int i, List list) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = i;
    }

    public /* synthetic */ ᲀᛸᛵᛱ(ᲁᛵᲈᛶ r1, int i, List list, boolean z) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = i;
    }
}
