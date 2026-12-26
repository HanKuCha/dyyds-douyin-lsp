package yyds;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛶᛸᛳ extends ᛱᲈᲀᲈ {
    public final boolean ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:23:0x0043 A[EDGE_INSN: B:23:0x0043->B:24:0x0044 BREAK  A[LOOP:0: B:12:0x0024->B:31:?]] */
    public ᛶᛸᛳ(ᛵᛳᛵᛶ r7) {
        super(true);
        boolean z = true;
        ᛴᛸᲁᛷ(r7);
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        long j = ᛱᲈᲀᲈ.ᛴᛱᛲᛵ;
        ᲈᛵᛸᲈ r8 = (ᲈᛵᛸᲈ) unsafe.getObjectVolatile(this, j);
        ᲁᛶᲁᲈ r9 = r8 instanceof ᲁᛶᲁᲈ ? (ᲁᛶᲁᲈ) r8 : null;
        if (r9 != null) {
            ᛱᲈᲀᲈ r10 = r9.ᛸᛳᛱᛷ;
            r10 = r10 == null ? null : r10;
            if (r10 == null) {
                z = false;
                break;
            }
            while (!r10.ᛷᲀᛴᛱ()) {
                ᲈᛵᛸᲈ r11 = (ᲈᛵᛸᲈ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r10, j);
                ᲁᛶᲁᲈ r12 = r11 instanceof ᲁᛶᲁᲈ ? (ᲁᛶᲁᲈ) r11 : null;
                if (r12 != null) {
                    r10 = r12.ᛸᛳᛱᛷ;
                    if (r10 == null) {
                        r10 = null;
                    }
                    if (r10 == null) {
                    }
                }
                z = false;
            }
        } else {
            z = false;
            break;
        }
        this.ᲁᲈᲁᛶ = z;
    }

    @Override // yyds.ᛱᲈᲀᲈ
    public final boolean ᛵᛱᛲᛴ() {
        return true;
    }

    @Override // yyds.ᛱᲈᲀᲈ
    public final boolean ᛷᲀᛴᛱ() {
        return this.ᲁᲈᲁᛶ;
    }
}
