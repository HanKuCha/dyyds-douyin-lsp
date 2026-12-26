package yyds;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᛸᛴ implements ᲁᲇᲀᲀ, ᛱ {
    public final /* synthetic */ ᛷᲈᲁᛱ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᛸᲁᛶ ᛴᛱᛲᛵ;

    public ᛵᛸᛸᛴ(ᛷᲈᲁᛱ r1) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᛴᛱᛲᛵ = r1.ᲁᲈᛳᛸ;
    }

    @Override // yyds.ᛱ
    public final ᲀᲈᲈᲁ getLayoutDirection() {
        return this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final int ᛲᲀᛳᛶ(float f) {
        return this.ᛴᛱᛲᛵ.ᛲᲀᛳᛶ(f);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛲᲁᛷᛶ(float f) {
        return f / this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ();
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᛳᲁᲇ(float f) {
        return this.ᛴᛱᛲᛵ.ᛳᲁᲇ(f);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᛵᛸᛵᛴ(long j) {
        return this.ᛴᛱᛲᛵ.ᛵᛸᛵᛴ(j);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛶᛱᛳᛸ(long j) {
        return this.ᛴᛱᛲᛵ.ᛶᛱᛳᛸ(j);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛷᲀᛴᛱ(long j) {
        return this.ᛴᛱᛲᛵ.ᛷᲀᛴᛱ(j);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛷᲀᛸᛶ(int i) {
        return this.ᛴᛱᛲᛵ.ᛷᲀᛸᛶ(i);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᛸᛳᛶᲁ(long j) {
        return this.ᛴᛱᛲᛵ.ᛸᛳᛶᲁ(j);
    }

    @Override // yyds.ᛱ
    public final ᛸᛳᛸᛷ ᲀᛱᛶ(int i, int i2, Map map, ᲀᛸᲁᛱ r10) {
        return this.ᛴᛱᛲᛵ.ᲀᛷᛲᲈ(i, i2, map, null, r10);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲀᛵᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛱ
    public final ᛸᛳᛸᛷ ᲀᛷᛲᲈ(int i, int i2, Map map, ᲁᛷᛸᲇ r4, ᲀᛸᲁᛱ r5) {
        return this.ᛴᛱᛲᛵ.ᲀᛷᛲᲈ(i, i2, map, r4, r5);
    }

    @Override // yyds.ᛱ
    public final boolean ᲁᛱᲇᛳ() {
        return this.ᛴᛱᛲᛵ.ᲁᛱᲇᛳ();
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲁᛵᲀᛵ(float f) {
        return this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ() * f;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x011e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0127  */
    @Override // yyds.ᲁᲇᲀᲀ
    public final List ᲇᲀᛴᛸ(Object obj, ᛶᲀᲇᲁ r11) {
        ᲀᛷᲈᲁ r0;
        ᲇᛲᛷᲀ r1;
        ᛷᲈᲁᛱ r9 = this.ᛲᛲᛸᲈ;
        ᲀᛷᲈᲁ r2 = r9.ᛴᛱᛲᛵ;
        ᛴᲀᛶᛷ r3 = r9.ᛷᲈᛸᲀ;
        ᲀᛷᲈᲁ r4 = (ᲀᛷᲈᲁ) r3.ᛲᛲᛸᲈ(obj);
        if (r4 != null && ((ᛳᛶᛸᲀ) r2.ᛶᛲᲁᲀ()).ᛴᛱᛲᛵ.ᛸᛳᛱᛷ(r4) < r9.ᲁᲈᲁᛶ) {
            return r4.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᲇᛳᛸᛱ();
        }
        ᛴᲀᛶᛷ r5 = r9.ᲇᲈᛱᛵ;
        ᛴᲀᛶᛷ r6 = r9.ᲁᛱᲇᛳ;
        ᛵᲈᛴᛳ r7 = r9.ᛵᛷᛶ;
        if (r7.ᲁᲈᲁᛶ < r9.ᛸᛳᛱᛷ) {
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        ᲀᛷᲈᲁ r8 = (ᲀᛷᲈᲁ) r3.ᛲᛲᛸᲈ(obj);
        int i = r7.ᲁᲈᲁᛶ;
        int i2 = r9.ᛸᛳᛱᛷ;
        if (i == i2) {
            r7.ᲈᛵᲇᛶ(obj);
        } else {
            Object[] objArr = r7.ᛴᛱᛲᛵ;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        r9.ᛸᛳᛱᛷ++;
        if (r6.ᲈᛵᲇᛶ(obj)) {
            r0 = (ᲀᛷᲈᲁ) r6.ᛲᛲᛸᲈ(obj);
            if (r0 != null) {
                r1 = (ᲇᛲᛷᲀ) r9.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ(r0);
            } else {
                r1 = null;
            }
            if (r1 != null && r1.ᛸᛲᛵᲁ) {
                r9.ᛸᛳᛱᛷ(r0, obj, r11);
            }
        } else if (r8 == null) {
            if (r2.ᲇᛵᲀᛷ()) {
                r9.ᲇᛸᛵᛶ();
                if (!r3.ᲇᛲᛲᛳ(obj)) {
                    r5.ᲀᛵᛵᲁ(obj);
                    Object obj3 = r6.ᛲᛲᛸᲈ(obj);
                    if (obj3 == null) {
                        obj3 = r9.ᲀᛵᛵᲁ(obj);
                        if (obj3 != null) {
                            r9.ᛲᛲᛸᲈ(((ᛳᛶᛸᲀ) r2.ᛶᛲᲁᲀ()).ᛴᛱᛲᛵ.ᛸᛳᛱᛷ(obj3), ((ᛳᛶᛸᲀ) r2.ᛶᛲᲁᲀ()).ᛴᛱᛲᛵ.ᲁᲈᲁᛶ);
                            r9.ᲁᛵᲀᛵ++;
                        } else {
                            int i3 = ((ᛳᛶᛸᲀ) r2.ᛶᛲᲁᲀ()).ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
                            ᲀᛷᲈᲁ r10 = new ᲀᛷᲈᲁ(2);
                            r2.ᛵᲇᛴᲇ = true;
                            r2.ᲇᲈᛷᲈ(i3, r10);
                            r2.ᛵᲇᛴᲇ = false;
                            r9.ᲁᛵᲀᛵ++;
                            obj3 = r10;
                        }
                        r6.ᲁᲈᛳᛸ(obj, obj3);
                    }
                    r9.ᛸᛳᛱᛷ((ᲀᛷᲈᲁ) obj3, obj, r11);
                }
            }
            r5.ᲁᲈᛳᛸ(obj, !r2.ᲇᛵᲀᛷ() ? new ᛳᛸᛲᲀ() : new ᲁᛵᛳᛶ(r9, obj));
        } else {
            r9.ᛲᛲᛸᲈ(((ᛳᛶᛸᲀ) r2.ᛶᛲᲁᲀ()).ᛴᛱᛲᛵ.ᛸᛳᛱᛷ(r8), ((ᛳᛶᛸᲀ) r2.ᛶᛲᲁᲀ()).ᛴᛱᛲᛵ.ᲁᲈᲁᛶ);
            r9.ᲁᛵᲀᛵ++;
            r3.ᲀᛵᛵᲁ(obj);
            r6.ᲁᲈᛳᛸ(obj, r8);
            r5.ᲁᲈᛳᛸ(obj, !r2.ᲇᛵᲀᛷ() ? new ᛳᛸᛲᲀ() : new ᲁᛵᛳᛶ(r9, obj));
            if (r2.ᲇᛵᲀᛷ()) {
                r9.ᲇᛸᛵᛶ();
            }
            r0 = (ᲀᛷᲈᲁ) r6.ᛲᛲᛸᲈ(obj);
            if (r0 != null) {
                r1 = (ᲇᛲᛷᲀ) r9.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ(r0);
            } else {
                r1 = null;
            }
            if (r1 != null) {
                r9.ᛸᛳᛱᛷ(r0, obj, r11);
            }
        }
        ᲀᛷᲈᲁ r12 = (ᲀᛷᲈᲁ) r6.ᛲᛲᛸᲈ(obj);
        if (r12 == null) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        List list = r12.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᲇᛳᛸᛱ();
        ᛳᛶᛸᲀ r13 = (ᛳᛶᛸᲀ) list;
        int i4 = r13.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
        for (int i5 = 0; i5 < i4; i5++) {
            ((ᲈᲈᛱᛵ) r13.get(i5)).ᛷᲈᛸᲀ.ᲈᛵᲇᛶ = true;
        }
        return list;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᲇᲈᛱᛵ(float f) {
        return this.ᛴᛱᛲᛵ.ᲇᲈᛱᛵ(f);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲈᛵᲇᛶ() {
        return this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ;
    }
}
