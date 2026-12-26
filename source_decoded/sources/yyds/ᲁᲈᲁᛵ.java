package yyds;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲈᲁᛵ extends ᛷᲁᛷᛳ {
    public final ᛷᲁᛷᛳ ᛲᛴᲁᛷ;
    public boolean ᲇᲈᛱᛵ;

    public ᲁᲈᲁᛵ(long j, ᛶᛳᛶᛳ r3, ᲀᛸᲁᛱ r4, ᲀᛸᲁᛱ r5, ᛷᲁᛷᛳ r6) {
        super(j, r3, r4, r5);
        this.ᛲᛴᲁᛷ = r6;
        r6.ᛷᲈᛸᲀ();
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final void ᲇᛲᛲᛳ() {
        if (this.ᲇᛲᛲᛳ) {
            return;
        }
        super.ᲇᛲᛲᛳ();
        if (this.ᲇᲈᛱᛵ) {
            return;
        }
        this.ᲇᲈᛱᛵ = true;
        this.ᛲᛴᲁᛷ.ᲁᲈᛳᛸ();
    }

    @Override // yyds.ᛷᲁᛷᛳ
    public final ᛷᛴᛱᲀ ᲈᛴᛱᲇ() {
        ᲁᲈᲁᛵ r2;
        ᛷᲁᛷᛳ r0 = this.ᛲᛴᲁᛷ;
        if (r0.ᛶᛲᲁᲀ || r0.ᲇᛲᛲᛳ) {
            return new ᛱᛳᲁᛸ(this);
        }
        ᛷᛲᛱᲇ r5 = this.ᲁᲈᲁᛶ;
        long j = this.ᲈᛵᲇᛶ;
        HashMap map = r5 != null ? ᛲᲁᲈᲇ.ᛶᛲᲁᲀ(r0.ᛲᛲᛸᲈ(), this, this.ᛲᛴᲁᛷ.ᛸᛲᛵᲁ()) : null;
        Object obj = ᛲᲁᲈᲇ.ᲇᛲᛲᛳ;
        synchronized (obj) {
            ᛲᲁᲈᲇ.ᛸᛴᲈᛳ(this);
            if (r5 == null || r5.ᛸᛲᛵᲁ == 0) {
                r2 = this;
                r2.ᛶᛴᛵᲁ();
            } else {
                r2 = this;
                ᛷᛴᛱᲀ r11 = r2.ᛳᲈᲁᛲ(this.ᛲᛴᲁᛷ.ᛲᛲᛸᲈ(), r5, map, this.ᛲᛴᲁᛷ.ᛸᛲᛵᲁ());
                if (!r11.equals(ᲇᛳᛲᛳ.ᛲᛲᛸᲈ)) {
                    return r11;
                }
                ᛷᛲᛱᲇ r12 = r2.ᛲᛴᲁᛷ.ᛶᛱᛳᛸ();
                if (r12 != null) {
                    r12.ᲀᛵᛵᲁ(r5);
                } else {
                    r2.ᛲᛴᲁᛷ.ᲁᛵᛵᛶ(r5);
                    r2.ᲁᲈᲁᛶ = null;
                }
            }
            if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(r2.ᛲᛴᲁᛷ.ᛲᛲᛸᲈ(), j) < 0) {
                r2.ᛲᛴᲁᛷ.ᛸᛴᲈᛳ();
            }
            ᛷᲁᛷᛳ r13 = r2.ᛲᛴᲁᛷ;
            r13.ᛸᛳᛶᲁ(r13.ᛸᛲᛵᲁ().ᲈᛵᲇᛶ(j).ᛶᛴᛵᲁ(r2.ᲀᛵᛵᲁ));
            r2.ᛲᛴᲁᛷ.ᛲᲀᛳᛶ(j);
            ᛷᲁᛷᛳ r14 = r2.ᛲᛴᲁᛷ;
            int i = r2.ᛸᛲᛵᲁ;
            r2.ᛸᛲᛵᲁ = -1;
            if (i >= 0) {
                int[] iArr = r14.ᛷᲈᛸᲀ;
                int length = iArr.length;
                int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                iArrCopyOf[length] = i;
                r14.ᛷᲈᛸᲀ = iArrCopyOf;
            } else {
                r14.getClass();
            }
            ᛷᲁᛷᛳ r15 = r2.ᛲᛴᲁᛷ;
            ᛶᛳᛶᛳ r1 = r2.ᲀᛵᛵᲁ;
            r15.getClass();
            synchronized (obj) {
                r15.ᲀᛵᛵᲁ = r15.ᲀᛵᛵᲁ.ᛸᛲᛵᲁ(r1);
                ᛷᲁᛷᛳ r16 = r2.ᛲᛴᲁᛷ;
                int[] iArr2 = r2.ᛷᲈᛸᲀ;
                r16.getClass();
                if (iArr2.length != 0) {
                    int[] iArr3 = r16.ᛷᲈᛸᲀ;
                    if (iArr3.length != 0) {
                        int length2 = iArr3.length;
                        int length3 = iArr2.length;
                        int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                        System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                        iArr2 = iArrCopyOf2;
                    }
                    r16.ᛷᲈᛸᲀ = iArr2;
                }
            }
            r2.ᛶᛲᲁᲀ = true;
            if (!r2.ᲇᲈᛱᛵ) {
                r2.ᲇᲈᛱᛵ = true;
                r2.ᛲᛴᲁᛷ.ᲁᲈᛳᛸ();
            }
            return ᲇᛳᛲᛳ.ᛲᛲᛸᲈ;
        }
    }
}
