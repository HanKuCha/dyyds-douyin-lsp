package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᛲᲀ {
    public int ᛶᛴᛵᲁ;
    public final int[] ᲈᛵᲇᛶ = new int[10];

    public final int ᛶᛴᛵᲁ() {
        if ((this.ᛶᛴᛵᲁ & 16) != 0) {
            return this.ᲈᛵᲇᛶ[4];
        }
        return 65535;
    }

    public final void ᲈᛵᲇᛶ(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.ᲈᛵᲇᛶ;
            if (i < iArr.length) {
                this.ᛶᛴᛵᲁ |= 1 << i;
                iArr[i] = i2;
            }
        }
    }
}
