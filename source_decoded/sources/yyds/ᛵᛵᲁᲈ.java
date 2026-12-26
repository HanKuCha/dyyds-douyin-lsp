package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛵᲁᲈ {
    public int ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public final boolean ᛶᛴᛵᲁ() {
        int i;
        int i2;
        int i3;
        int i4 = this.ᛶᛴᛵᲁ;
        int i5 = 2;
        if ((i4 & 7) != 0) {
            int i6 = this.ᛸᛲᛵᲁ;
            int i7 = this.ᲈᛵᲇᛶ;
            if (i6 > i7) {
                i3 = 1;
            } else {
                i3 = i6 == i7 ? 2 : 4;
            }
            if ((i3 & i4) == 0) {
                return false;
            }
        }
        if ((i4 & 112) != 0) {
            int i8 = this.ᛸᛲᛵᲁ;
            int i9 = this.ᲇᛲᛲᛳ;
            if (i8 > i9) {
                i2 = 1;
            } else {
                i2 = i8 == i9 ? 2 : 4;
            }
            if (((i2 << 4) & i4) == 0) {
                return false;
            }
        }
        if ((i4 & 1792) != 0) {
            int i10 = this.ᲇᛸᛵᛶ;
            int i11 = this.ᲈᛵᲇᛶ;
            if (i10 > i11) {
                i = 1;
            } else {
                i = i10 == i11 ? 2 : 4;
            }
            if (((i << 8) & i4) == 0) {
                return false;
            }
        }
        if ((i4 & 28672) != 0) {
            int i12 = this.ᲇᛸᛵᛶ;
            int i13 = this.ᲇᛲᛲᛳ;
            if (i12 > i13) {
                i5 = 1;
            } else if (i12 != i13) {
                i5 = 4;
            }
            if ((i4 & (i5 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}
