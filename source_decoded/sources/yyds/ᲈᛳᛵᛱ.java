package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᛵᛱ implements ᛳᲁᛶᛴ {
    public final ᛱᛶᲁᛸ ᛲᛲᛸᲈ;
    public final float ᛴᛱᛲᛵ;
    public final float ᲁᲈᲁᛶ;

    public ᲈᛳᛵᛱ(float f, ᛱᛶᲁᛸ r2) {
        this.ᛴᛱᛲᛵ = f;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᲈᛳᛵᛱ) {
            ᲈᛳᛵᛱ r5 = (ᲈᛳᛵᛱ) obj;
            return ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ) && this.ᛲᛲᛸᲈ == r5.ᛲᛲᛸᲈ;
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛲᛲᛸᲈ.hashCode() + (((Float.hashCode(this.ᛴᛱᛲᛵ) * 31) + 1231) * 31);
    }

    public final String toString() {
        return "Arrangement#spacedAligned(" + ((Object) ᛴᛶᛵᛲ.ᲇᛲᛲᛳ(this.ᛴᛱᛲᛵ)) + ", " + this.ᛲᛲᛸᲈ + ')';
    }

    @Override // yyds.ᛸᲇᛲᲀ
    public final void ᛴᛱᛲᛵ(int i, ᛱ r8, int[] iArr, int[] iArr2) {
        ᛸᛲᛵᲁ(r8, i, iArr, ᲀᲈᲈᲁ.ᛴᛱᛲᛵ, iArr2);
    }

    @Override // yyds.ᛴᛳᛷᛶ, yyds.ᛸᲇᛲᲀ
    public final float ᛶᛴᛵᲁ() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛴᛳᛷᛶ
    public final void ᛸᛲᛵᲁ(ᛱ r9, int i, int[] iArr, ᲀᲈᲈᲁ r12, int[] iArr2) {
        int i2;
        if (iArr.length != 0) {
            int i3 = r9.ᛲᲀᛳᛶ(this.ᛴᛱᛲᛵ);
            boolean z = r12 == ᲀᲈᲈᲁ.ᛲᛲᛸᲈ;
            if (z) {
                int length = iArr.length;
                int i4 = 0;
                int iMin = 0;
                int i5 = 0;
                while (i4 < length) {
                    int iMax = Math.max(0, i - iArr[i4]);
                    iArr2[i5] = iMax;
                    iMin = Math.min(i3, iMax);
                    i = iArr2[i5] - iMin;
                    i4++;
                    i5++;
                }
                i2 = i + iMin;
            } else {
                int length2 = iArr.length;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                while (i6 < length2) {
                    int i10 = iArr[i6];
                    int iMin2 = Math.min(i7, i - i10);
                    iArr2[i9] = iMin2;
                    int iMin3 = Math.min(i3, (i - iMin2) - i10);
                    int i11 = iArr2[i9] + i10 + iMin3;
                    i6++;
                    i8 = iMin3;
                    i7 = i11;
                    i9++;
                }
                i2 = i - (i7 - i8);
            }
            if (i2 > 0) {
                int iRound = Math.round((1.0f + (r12 == ᲀᲈᲈᲁ.ᛴᛱᛲᛵ ? -1.0f : 1.0f)) * (i2 / 2.0f));
                if (z) {
                    iRound -= i2;
                }
                if (iRound != 0) {
                    int length3 = iArr2.length;
                    for (int i12 = 0; i12 < length3; i12++) {
                        iArr2[i12] = iArr2[i12] + iRound;
                    }
                }
            }
        }
    }
}
