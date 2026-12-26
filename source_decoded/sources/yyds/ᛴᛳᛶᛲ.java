package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛳᛶᛲ extends ᛷᲇᛷᲇ {
    public ᛸᲈᛴᲁ[] ᛲᛲᛸᲈ;
    public ᛸᲈᛴᲁ[] ᛴᛱᛲᛵ;
    public ᲇᛱᛳᛶ ᛸᛳᛱᛷ;
    public int ᲁᲈᲁᛶ;

    @Override // yyds.ᛷᲇᛷᲇ
    public final String toString() {
        ᲇᛱᛳᛶ r0 = this.ᛸᛳᛱᛷ;
        String str = " goal -> (" + this.ᲈᛵᲇᛶ + ") : ";
        for (int i = 0; i < this.ᲁᲈᲁᛶ; i++) {
            r0.ᛲᛲᛸᲈ = this.ᛴᛱᛲᛵ[i];
            str = str + r0 + " ";
        }
        return str;
    }

    public final void ᛷᲈᛸᲀ(ᛸᲈᛴᲁ r6) {
        int i = 0;
        while (i < this.ᲁᲈᲁᛶ) {
            if (this.ᛴᛱᛲᛵ[i] == r6) {
                while (true) {
                    int i2 = this.ᲁᲈᲁᛶ;
                    if (i >= i2 - 1) {
                        this.ᲁᲈᲁᛶ = i2 - 1;
                        r6.ᛴᛱᛲᛵ = false;
                        return;
                    } else {
                        ᛸᲈᛴᲁ[] r2 = this.ᛴᛱᛲᛵ;
                        int i3 = i + 1;
                        r2[i] = r2[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // yyds.ᛷᲇᛷᲇ
    public final ᛸᲈᛴᲁ ᛸᛲᛵᲁ(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.ᲁᲈᲁᛶ; i2++) {
            ᛸᲈᛴᲁ[] r3 = this.ᛴᛱᛲᛵ;
            ᛸᲈᛴᲁ r4 = r3[i2];
            if (!zArr[r4.ᛲᛲᛸᲈ]) {
                ᲇᛱᛳᛶ r5 = this.ᛸᛳᛱᛷ;
                r5.ᛲᛲᛸᲈ = r4;
                int i3 = 8;
                if (i == -1) {
                    while (i3 >= 0) {
                        float f = ((ᛸᲈᛴᲁ) r5.ᛲᛲᛸᲈ).ᛶᛲᲁᲀ[i3];
                        if (f > 0.0f) {
                            break;
                        }
                        if (f < 0.0f) {
                            i = i2;
                            break;
                        }
                        i3--;
                    }
                } else {
                    ᛸᲈᛴᲁ r6 = r3[i];
                    while (i3 >= 0) {
                        float f2 = r6.ᛶᛲᲁᲀ[i3];
                        float f3 = ((ᛸᲈᛴᲁ) r5.ᛲᛲᛸᲈ).ᛶᛲᲁᲀ[i3];
                        if (f3 != f2) {
                            if (f3 >= f2) {
                                break;
                            }
                            i = i2;
                            break;
                            break;
                        }
                        i3--;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.ᛴᛱᛲᛵ[i];
    }

    @Override // yyds.ᛷᲇᛷᲇ
    public final void ᛸᛳᛱᛷ(ᛷᛱᛸᲁ r19, ᛷᲇᛷᲇ r20, boolean z) {
        ᛸᲈᛴᲁ r2 = r20.ᛶᛴᛵᲁ;
        if (r2 == null) {
            return;
        }
        float[] fArr = r2.ᛶᛲᲁᲀ;
        ᲀᛴᛴᛲ r4 = r20.ᛸᛲᛵᲁ;
        int i = r4.ᛸᛲᛵᲁ();
        for (int i2 = 0; i2 < i; i2++) {
            ᛸᲈᛴᲁ r8 = r4.ᲇᛸᛵᛶ(i2);
            float f = r4.ᛴᛱᛲᛵ(i2);
            ᲇᛱᛳᛶ r10 = this.ᛸᛳᛱᛷ;
            r10.ᛲᛲᛸᲈ = r8;
            if (r8.ᛴᛱᛲᛵ) {
                boolean z2 = true;
                for (int i3 = 0; i3 < 9; i3++) {
                    float[] fArr2 = ((ᛸᲈᛴᲁ) r10.ᛲᛲᛸᲈ).ᛶᛲᲁᲀ;
                    float f2 = (fArr[i3] * f) + fArr2[i3];
                    fArr2[i3] = f2;
                    if (Math.abs(f2) < 1.0E-4f) {
                        ((ᛸᲈᛴᲁ) r10.ᛲᛲᛸᲈ).ᛶᛲᲁᲀ[i3] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((ᛴᛳᛶᛲ) r10.ᲁᲈᲁᛶ).ᛷᲈᛸᲀ((ᛸᲈᛴᲁ) r10.ᛲᛲᛸᲈ);
                }
            } else {
                for (int i4 = 0; i4 < 9; i4++) {
                    float f3 = fArr[i4];
                    if (f3 != 0.0f) {
                        float f4 = f3 * f;
                        if (Math.abs(f4) < 1.0E-4f) {
                            f4 = 0.0f;
                        }
                        ((ᛸᲈᛴᲁ) r10.ᛲᛲᛸᲈ).ᛶᛲᲁᲀ[i4] = f4;
                    } else {
                        ((ᛸᲈᛴᲁ) r10.ᛲᛲᛸᲈ).ᛶᛲᲁᲀ[i4] = 0.0f;
                    }
                }
                ᲀᛵᛵᲁ(r8);
            }
            this.ᲈᛵᲇᛶ = (r20.ᲈᛵᲇᛶ * f) + this.ᲈᛵᲇᛶ;
        }
        ᛷᲈᛸᲀ(r2);
    }

    public final void ᲀᛵᛵᲁ(ᛸᲈᛴᲁ r7) {
        int i;
        ᛸᲈᛴᲁ[] r4;
        int i2 = this.ᲁᲈᲁᛶ + 1;
        ᛸᲈᛴᲁ[] r2 = this.ᛴᛱᛲᛵ;
        if (i2 > r2.length) {
            ᛸᲈᛴᲁ[] r0 = (ᛸᲈᛴᲁ[]) Arrays.copyOf(r2, r2.length << 1);
            this.ᛴᛱᛲᛵ = r0;
            this.ᛲᛲᛸᲈ = (ᛸᲈᛴᲁ[]) Arrays.copyOf(r0, r0.length << 1);
        }
        ᛸᲈᛴᲁ[] r1 = this.ᛴᛱᛲᛵ;
        int i3 = this.ᲁᲈᲁᛶ;
        r1[i3] = r7;
        int i4 = i3 + 1;
        this.ᲁᲈᲁᛶ = i4;
        if (i4 > 1 && r1[i3].ᛲᛲᛸᲈ > r7.ᛲᛲᛸᲈ) {
            int i5 = 0;
            while (true) {
                i = this.ᲁᲈᲁᛶ;
                r4 = this.ᛲᛲᛸᲈ;
                if (i5 >= i) {
                    break;
                }
                r4[i5] = this.ᛴᛱᛲᛵ[i5];
                i5++;
            }
            Arrays.sort(r4, 0, i, new ᲁᛶᛳᲈ((byte) 28));
            for (int i6 = 0; i6 < this.ᲁᲈᲁᛶ; i6++) {
                this.ᛴᛱᛲᛵ[i6] = this.ᛲᛲᛸᲈ[i6];
            }
        }
        r7.ᛴᛱᛲᛵ = true;
        r7.ᛶᛴᛵᲁ(this);
    }

    @Override // yyds.ᛷᲇᛷᲇ
    public final boolean ᲇᛸᛵᛶ() {
        return this.ᲁᲈᲁᛶ == 0;
    }
}
