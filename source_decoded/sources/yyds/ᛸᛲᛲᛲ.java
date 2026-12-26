package yyds;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᛲᛲ extends ᛵᛶᲈᛱ {
    public final long ᛸᛲᛵᲁ;
    public final List ᲇᛲᛲᛳ;
    public final long ᲇᛸᛵᛶ;

    public ᛸᛲᛲᛲ(List list, long j, long j2) {
        this.ᲇᛲᛲᛳ = list;
        this.ᛸᛲᛵᲁ = j;
        this.ᲇᛸᛵᛶ = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᛲᛲᛲ)) {
            return false;
        }
        ᛸᛲᛲᛲ r6 = (ᛸᛲᛲᛲ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r6.ᲇᛲᛲᛳ) && ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r6.ᛸᛲᛵᲁ) && ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ, r6.ᲇᛸᛵᛶ);
    }

    public final int hashCode() {
        return ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(this.ᲇᛲᛲᛳ.hashCode() * 961, 31, this.ᛸᛲᛵᲁ), 31, this.ᲇᛸᛵᛶ);
    }

    public final String toString() {
        String str;
        long j = this.ᛸᛲᛵᲁ;
        String str2 = "";
        if (((((j & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str = "start=" + ((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(j)) + ", ";
        } else {
            str = "";
        }
        long j2 = this.ᲇᛸᛵᛶ;
        if (((((j2 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str2 = "end=" + ((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(j2)) + ", ";
        }
        return "LinearGradient(colors=" + this.ᲇᛲᛲᛳ + ", stops=null, " + str + str2 + "tileMode=Clamp)";
    }

    @Override // yyds.ᛵᛶᲈᛱ
    public final Shader ᛶᛴᛵᲁ(long j) {
        long j2 = this.ᛸᛲᛵᲁ;
        int i = (int) (j2 >> 32);
        if (Float.intBitsToFloat(i) == Float.POSITIVE_INFINITY) {
            i = (int) (j >> 32);
        }
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        int i2 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY) {
            i2 = (int) (j & 4294967295L);
        }
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2);
        long j3 = this.ᲇᛸᛵᛶ;
        int i3 = (int) (j3 >> 32);
        if (Float.intBitsToFloat(i3) == Float.POSITIVE_INFINITY) {
            i3 = (int) (j >> 32);
        }
        float fIntBitsToFloat3 = Float.intBitsToFloat(i3);
        int i4 = (int) (j3 & 4294967295L);
        if (Float.intBitsToFloat(i4) == Float.POSITIVE_INFINITY) {
            i4 = (int) (j & 4294967295L);
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat(i4);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L);
        List list = this.ᲇᛲᛲᛳ;
        ᛲᛸᛸᛲ.ᛶᛱᛳᛸ(list, null);
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L));
        int size = list.size();
        int[] iArr = new int[size];
        for (int i5 = 0; i5 < size; i5++) {
            iArr[i5] = ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(((ᲀᛷᛳᲇ) list.get(i5)).ᛶᛴᛵᲁ);
        }
        return new LinearGradient(fIntBitsToFloat5, fIntBitsToFloat6, fIntBitsToFloat7, fIntBitsToFloat8, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }
}
