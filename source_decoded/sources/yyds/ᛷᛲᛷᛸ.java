package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᛷᛸ extends ᛷᛶᲈᛲ {
    public boolean ᲈᲇᛱᲀ;
    public float ᛸᛸᛶᲈ = -1.0f;
    public int ᛲᛸᛱᛷ = -1;
    public int ᛲᛶᲀᲀ = -1;
    public ᲀᲁᛷᲁ ᲇᲀᛵᛴ = this.ᲁᛱᲀᲈ;
    public int ᛷᛵᲈᛱ = 0;

    public ᛷᛲᛷᛸ() {
        this.ᛳᲁᲇ.clear();
        this.ᛳᲁᲇ.add(this.ᲇᲀᛵᛴ);
        int length = this.ᛴᛸᲁᛷ.length;
        for (int i = 0; i < length; i++) {
            this.ᛴᛸᲁᛷ[i] = this.ᲇᲀᛵᛴ;
        }
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final ᲀᲁᛷᲁ ᛲᛲᛸᲈ(int i) {
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        return null;
                    }
                }
            }
            if (this.ᛷᛵᲈᛱ == 0) {
                return this.ᲇᲀᛵᛴ;
            }
            return null;
        }
        if (this.ᛷᛵᲈᛱ == 1) {
            return this.ᲇᲀᛵᛴ;
        }
        return null;
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final boolean ᛳᲈᲁᛲ() {
        return this.ᲈᲇᛱᲀ;
    }

    public final void ᛶᛵ(int i) {
        ᲀᲁᛷᲁ r0;
        if (this.ᛷᛵᲈᛱ != i) {
            this.ᛷᛵᲈᛱ = i;
            ArrayList arrayList = this.ᛳᲁᲇ;
            arrayList.clear();
            if (this.ᛷᛵᲈᛱ == 1) {
                r0 = this.ᛵᛸᛵᛴ;
                this.ᲇᲀᛵᛴ = r0;
            } else {
                r0 = this.ᲁᛱᲀᲈ;
                this.ᲇᲀᛵᛴ = r0;
            }
            arrayList.add(r0);
            ᲀᲁᛷᲁ[] r4 = this.ᛴᛸᲁᛷ;
            int length = r4.length;
            for (int i2 = 0; i2 < length; i2++) {
                r4[i2] = this.ᲇᲀᛵᛴ;
            }
        }
    }

    public final void ᲁᛳᛵᲀ(int i) {
        this.ᲇᲀᛵᛴ.ᛸᛳᛱᛷ(i);
        this.ᲈᲇᛱᲀ = true;
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final void ᲇᛱᲈᛵ(ᛷᛱᛸᲁ r3, boolean z) {
        if (this.ᛸᛲᲁᲀ == null) {
            return;
        }
        ᲀᲁᛷᲁ r4 = this.ᲇᲀᛵᛴ;
        r3.getClass();
        int i = ᛷᛱᛸᲁ.ᲁᛱᲇᛳ(r4);
        if (this.ᛷᛵᲈᛱ == 1) {
            this.ᲇᛳᛸᛱ = i;
            this.ᛷᲇᛲᛷ = 0;
            ᛵᛸᛵᛴ(this.ᛸᛲᲁᲀ.ᛸᛳᛱᛷ());
            ᛵᛱᛲᛴ(0);
            return;
        }
        this.ᲇᛳᛸᛱ = 0;
        this.ᛷᲇᛲᛷ = i;
        ᛵᛱᛲᛴ(this.ᛸᛲᲁᲀ.ᛲᛴᲁᛷ());
        ᛵᛸᛵᛴ(0);
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final boolean ᲇᛲᛲᛳ() {
        return true;
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final boolean ᲇᲈᛷᲈ() {
        return this.ᲈᲇᛱᲀ;
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final void ᲈᛵᲇᛶ(ᛷᛱᛸᲁ r9, boolean z) {
        ᛱᛳᲁᲇ r10 = this.ᛸᛲᲁᲀ;
        if (r10 != null) {
            Object obj = r10.ᛲᛲᛸᲈ(2);
            Object obj2 = r10.ᛲᛲᛸᲈ(4);
            ᛱᛳᲁᲇ r3 = this.ᛸᛲᲁᲀ;
            boolean z2 = r3 != null && r3.ᛳᛶᲇᛵ[0] == 2;
            if (this.ᛷᛵᲈᛱ == 0) {
                obj = r10.ᛲᛲᛸᲈ(3);
                obj2 = r10.ᛲᛲᛸᲈ(5);
                ᛱᛳᲁᲇ r11 = this.ᛸᛲᲁᲀ;
                z2 = r11 != null && r11.ᛳᛶᲇᛵ[1] == 2;
            }
            if (this.ᲈᲇᛱᲀ) {
                ᲀᲁᛷᲁ r12 = this.ᲇᲀᛵᛴ;
                if (r12.ᲇᛲᛲᛳ) {
                    ᛸᲈᛴᲁ r13 = r9.ᛷᲈᛸᲀ(r12);
                    r9.ᛸᛲᛵᲁ(r13, this.ᲇᲀᛵᛴ.ᲇᛲᛲᛳ());
                    if (this.ᛲᛸᛱᛷ != -1) {
                        if (z2) {
                            r9.ᛴᛱᛲᛵ(r9.ᛷᲈᛸᲀ(obj2), r13, 0, 5);
                        }
                    } else if (this.ᛲᛶᲀᲀ != -1 && z2) {
                        ᛸᲈᛴᲁ r0 = r9.ᛷᲈᛸᲀ(obj2);
                        r9.ᛴᛱᛲᛵ(r13, r9.ᛷᲈᛸᲀ(obj), 0, 5);
                        r9.ᛴᛱᛲᛵ(r0, r13, 0, 5);
                    }
                    this.ᲈᲇᛱᲀ = false;
                    return;
                }
            }
            if (this.ᛲᛸᛱᛷ != -1) {
                ᛸᲈᛴᲁ r14 = r9.ᛷᲈᛸᲀ(this.ᲇᲀᛵᛴ);
                r9.ᲇᛸᛵᛶ(r14, r9.ᛷᲈᛸᲀ(obj), this.ᛲᛸᛱᛷ, 8);
                if (z2) {
                    r9.ᛴᛱᛲᛵ(r9.ᛷᲈᛸᲀ(obj2), r14, 0, 5);
                    return;
                }
                return;
            }
            if (this.ᛲᛶᲀᲀ != -1) {
                ᛸᲈᛴᲁ r15 = r9.ᛷᲈᛸᲀ(this.ᲇᲀᛵᛴ);
                ᛸᲈᛴᲁ r1 = r9.ᛷᲈᛸᲀ(obj2);
                r9.ᲇᛸᛵᛶ(r15, r1, -this.ᛲᛶᲀᲀ, 8);
                if (z2) {
                    r9.ᛴᛱᛲᛵ(r15, r9.ᛷᲈᛸᲀ(obj), 0, 5);
                    r9.ᛴᛱᛲᛵ(r1, r15, 0, 5);
                    return;
                }
                return;
            }
            if (this.ᛸᛸᛶᲈ != -1.0f) {
                ᛸᲈᛴᲁ r16 = r9.ᛷᲈᛸᲀ(this.ᲇᲀᛵᛴ);
                ᛸᲈᛴᲁ r2 = r9.ᛷᲈᛸᲀ(obj2);
                float f = this.ᛸᛸᛶᲈ;
                ᛷᲇᛷᲇ r4 = r9.ᲁᲈᛳᛸ();
                r4.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r16, -1.0f);
                r4.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r2, f);
                r9.ᲇᛲᛲᛳ(r4);
            }
        }
    }
}
