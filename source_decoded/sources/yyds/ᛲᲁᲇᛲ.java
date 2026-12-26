package yyds;

import android.graphics.Paint;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲁᲇᛲ extends ᛴᛶᛴᲀ {
    public static final ᛲᛸᛱᲇ ᛷᲀᛸᛶ;
    public ᛷᛳᛱ ᛳᛱᲈᛳ;
    public final ᛸᲈᛸᛶ ᲀᛱᛶ;

    static {
        ᛲᛸᛱᲇ r0 = ᛸᛴᛷᛷ.ᛶᛴᛵᲁ();
        long j = ᲀᛷᛳᲇ.ᲇᛸᛵᛶ;
        Paint paint = (Paint) r0.ᲇᛲᛲᛳ;
        paint.setColor(ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(j));
        paint.setStrokeWidth(1.0f);
        r0.ᛴᛱᛲᛵ(1);
        ᛷᲀᛸᛶ = r0;
    }

    public ᛲᲁᲇᛲ(ᲀᛷᲈᲁ r3) {
        super(r3);
        ᛸᲈᛸᛶ r0 = new ᛸᲈᛸᛶ();
        r0.ᛸᛳᛱᛷ = 0;
        this.ᲀᛱᛶ = r0;
        r0.ᛶᛲᲁᲀ = this;
        this.ᛳᛱᲈᛳ = r3.ᛶᛲᲁᲀ != null ? new ᛷᛳᛱ(this) : null;
    }

    @Override // yyds.ᛴᛶᛴᲀ
    public final ᲁᛱᛵᲁ ᛲᲈᛳᲀ() {
        return this.ᲀᛱᛶ;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    @Override // yyds.ᛴᛶᛴᲀ
    public final void ᛵᛸᲈᲀ(ᲁᛲᛱᛱ r12, long j, ᛷᛶᛱᲁ r15, int i, boolean z) {
        int i2;
        boolean z2;
        Object[] objArr;
        int i3;
        ᲀᛷᲈᲁ r5;
        long j2;
        ᲀᛷᲈᲁ r0 = this.ᲁᛵᲀᛵ;
        boolean z3 = false;
        if (r12.ᛷᲈᛸᲀ(r0)) {
            i2 = i;
            if (!ᲁᲀᲈᛳ(j)) {
                if (i2 == 1 && (Float.floatToRawIntBits(ᲈᲇᛱᲀ(j, ᛱᛸᛷᲁ())) & Integer.MAX_VALUE) < 2139095040) {
                    z2 = false;
                }
                if (z3) {
                    int i4 = r15.ᲁᲈᲁᛶ;
                    ᛵᲈᛴᛳ r1 = r0.ᛸᛴᲈᛳ();
                    objArr = r1.ᛴᛱᛲᛵ;
                    i3 = r1.ᲁᲈᲁᛶ - 1;
                    while (i3 >= 0) {
                        r5 = (ᲀᛷᲈᲁ) objArr[i3];
                        if (r5.ᲀᲈᛳᲁ()) {
                            r12.ᲁᲈᲁᛶ(r5, j, r15, i2, z2);
                            j2 = r15.ᛶᛴᛵᲁ();
                            if (ᲈᲀᛳᛷ.ᛶᛲᲁᲀ(j2) >= 0.0f && ᲈᲀᛳᛷ.ᲁᛵᲀᛵ(j2) && !ᲈᲀᛳᛷ.ᛸᛳᛶᲁ(j2) && !r12.ᲈᛵᲇᛶ(r15, r5)) {
                                break;
                            }
                        }
                        i3--;
                        i2 = i;
                    }
                    r15.ᲁᲈᲁᛶ = i4;
                }
            }
            z2 = z;
            z3 = true;
            if (z3) {
                int i5 = r15.ᲁᲈᲁᛶ;
                ᛵᲈᛴᛳ r2 = r0.ᛸᛴᲈᛳ();
                objArr = r2.ᛴᛱᛲᛵ;
                i3 = r2.ᲁᲈᲁᛶ - 1;
                while (i3 >= 0) {
                    r5 = (ᲀᛷᲈᲁ) objArr[i3];
                    if (r5.ᲀᲈᛳᲁ()) {
                        r12.ᲁᲈᲁᛶ(r5, j, r15, i2, z2);
                        j2 = r15.ᛶᛴᛵᲁ();
                        if (ᲈᲀᛳᛷ.ᛶᛲᲁᲀ(j2) >= 0.0f) {
                            continue;
                        }
                    }
                    i3--;
                    i2 = i;
                }
                r15.ᲁᲈᲁᛶ = i5;
            }
        }
        i2 = i;
        z2 = z;
        if (z3) {
            int i6 = r15.ᲁᲈᲁᛶ;
            ᛵᲈᛴᛳ r3 = r0.ᛸᛴᲈᛳ();
            objArr = r3.ᛴᛱᛲᛵ;
            i3 = r3.ᲁᲈᲁᛶ - 1;
            while (i3 >= 0) {
                r5 = (ᲀᛷᲈᲁ) objArr[i3];
                if (r5.ᲀᲈᛳᲁ()) {
                    r12.ᲁᲈᲁᛶ(r5, j, r15, i2, z2);
                    j2 = r15.ᛶᛴᛵᲁ();
                    if (ᲈᲀᛳᛷ.ᛶᛲᲁᲀ(j2) >= 0.0f) {
                        continue;
                    }
                }
                i3--;
                i2 = i;
            }
            r15.ᲁᲈᲁᛶ = i6;
        }
    }

    @Override // yyds.ᛳᛱ
    public final void ᛶᛱᛸᛲ(long j, float f, ᲀᛸᲁᛱ r4) {
        ᛳᛴᛴᛴ(j, f, r4);
        if (this.ᲁᛱᲇᛳ) {
            return;
        }
        this.ᲁᛵᲀᛵ.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛸᲀᲇᛲ();
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final int ᛷᲇᛲᛷ(ᛳᛵᛳᛷ r5) {
        ᛷᛳᛱ r0 = this.ᛳᛱᲈᛳ;
        if (r0 != null) {
            return r0.ᛷᲇᛲᛷ(r5);
        }
        ᲈᲈᛱᛵ r4 = this.ᲁᛵᲀᛵ.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ;
        int i = r4.ᛷᲈᛸᲀ.ᛸᛲᛵᲁ;
        ᲀᲇᲇᲇ r1 = r4.ᛲᲀᛳᛶ;
        if (i == 1) {
            r1.ᲈᛵᲇᛶ = true;
            if (r1.ᛶᛴᛵᲁ) {
                r4.ᲇᲈᛷᲈ = true;
                r4.ᛳᲈᲁᛲ = true;
            }
        } else {
            r1.ᲇᛲᛲᛳ = true;
        }
        ᛲᲁᲇᛲ r2 = r4.ᛶᛲᲁᲀ();
        boolean z = r2.ᛲᛴᲁᛷ;
        r2.ᛲᛴᲁᛷ = true;
        r4.ᲁᛵᛵᛶ();
        r2.ᛲᛴᲁᛷ = z;
        Integer num = (Integer) ((HashMap) r1.ᛴᛱᛲᛵ).get(r5);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // yyds.ᛲᲈᲀᲇ
    public final ᛳᛱ ᲇᛸᛵᛶ(long j) {
        ᛳᛱᲈᛳ(j);
        ᲀᛷᲈᲁ r0 = this.ᲁᛵᲀᛵ;
        ᛵᲈᛴᛳ r1 = r0.ᲈᛴᛱᲇ();
        Object[] objArr = r1.ᛴᛱᛲᛵ;
        int i = r1.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ((ᲀᛷᲈᲁ) objArr[i2]).ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛶᛵ = 3;
        }
        ᛲᛸᛱᲀ(r0.ᛲᲀᛳᛶ.ᛴᛱᛲᛵ(this, r0.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᲇᛳᛸᛱ(), j));
        ᛱᛴᛸ();
        return this;
    }

    @Override // yyds.ᛴᛶᛴᲀ
    public final void ᲈᛲᛵᛶ() {
        if (this.ᛳᛱᲈᛳ == null) {
            this.ᛳᛱᲈᛳ = new ᛷᛳᛱ(this);
        }
    }

    @Override // yyds.ᛴᛶᛴᲀ
    public final ᲁᛶᛵᲀ ᲈᛷᛵᛱ() {
        return this.ᛳᛱᲈᛳ;
    }
}
