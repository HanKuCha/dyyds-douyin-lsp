package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛲᛶᲁ {
    public int[] ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public int[] ᛶᛴᛵᲁ;
    public boolean[] ᛷᲈᛸᲀ;
    public int[] ᛸᛲᛵᲁ;
    public int ᛸᛳᛱᛷ;
    public int[] ᲀᛵᛵᲁ;
    public int ᲁᲈᛳᛸ;
    public String[] ᲁᲈᲁᛶ;
    public int ᲇᛲᛲᛳ;
    public float[] ᲇᛸᛵᛶ;
    public int[] ᲈᛵᲇᛶ;

    public final void ᛶᛴᛵᲁ(int i, float f) {
        int i2 = this.ᛴᛱᛲᛵ;
        int[] iArr = this.ᛸᛲᛵᲁ;
        if (i2 >= iArr.length) {
            this.ᛸᛲᛵᲁ = Arrays.copyOf(iArr, iArr.length << 1);
            float[] fArr = this.ᲇᛸᛵᛶ;
            this.ᲇᛸᛵᛶ = Arrays.copyOf(fArr, fArr.length << 1);
        }
        int[] iArr2 = this.ᛸᛲᛵᲁ;
        int i3 = this.ᛴᛱᛲᛵ;
        iArr2[i3] = i;
        float[] fArr2 = this.ᲇᛸᛵᛶ;
        this.ᛴᛱᛲᛵ = i3 + 1;
        fArr2[i3] = f;
    }

    public final void ᛸᛲᛵᲁ(int i, boolean z) {
        int i2 = this.ᲁᲈᛳᛸ;
        int[] iArr = this.ᲀᛵᛵᲁ;
        if (i2 >= iArr.length) {
            this.ᲀᛵᛵᲁ = Arrays.copyOf(iArr, iArr.length << 1);
            boolean[] zArr = this.ᛷᲈᛸᲀ;
            this.ᛷᲈᛸᲀ = Arrays.copyOf(zArr, zArr.length << 1);
        }
        int[] iArr2 = this.ᲀᛵᛵᲁ;
        int i3 = this.ᲁᲈᛳᛸ;
        iArr2[i3] = i;
        boolean[] zArr2 = this.ᛷᲈᛸᲀ;
        this.ᲁᲈᛳᛸ = i3 + 1;
        zArr2[i3] = z;
    }

    public final void ᲇᛲᛲᛳ(int i, String str) {
        int i2 = this.ᛸᛳᛱᛷ;
        int[] iArr = this.ᛲᛲᛸᲈ;
        if (i2 >= iArr.length) {
            this.ᛲᛲᛸᲈ = Arrays.copyOf(iArr, iArr.length << 1);
            String[] strArr = this.ᲁᲈᲁᛶ;
            this.ᲁᲈᲁᛶ = (String[]) Arrays.copyOf(strArr, strArr.length << 1);
        }
        int[] iArr2 = this.ᛲᛲᛸᲈ;
        int i3 = this.ᛸᛳᛱᛷ;
        iArr2[i3] = i;
        String[] strArr2 = this.ᲁᲈᲁᛶ;
        this.ᛸᛳᛱᛷ = i3 + 1;
        strArr2[i3] = str;
    }

    public final void ᲈᛵᲇᛶ(int i, int i2) {
        int i3 = this.ᲇᛲᛲᛳ;
        int[] iArr = this.ᛶᛴᛵᲁ;
        if (i3 >= iArr.length) {
            this.ᛶᛴᛵᲁ = Arrays.copyOf(iArr, iArr.length << 1);
            int[] iArr2 = this.ᲈᛵᲇᛶ;
            this.ᲈᛵᲇᛶ = Arrays.copyOf(iArr2, iArr2.length << 1);
        }
        int[] iArr3 = this.ᛶᛴᛵᲁ;
        int i4 = this.ᲇᛲᛲᛳ;
        iArr3[i4] = i;
        int[] iArr4 = this.ᲈᛵᲇᛶ;
        this.ᲇᛲᛲᛳ = i4 + 1;
        iArr4[i4] = i2;
    }
}
