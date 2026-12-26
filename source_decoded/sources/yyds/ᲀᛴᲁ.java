package yyds;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛴᲁ extends ᛵᛶᲈᛱ {
    public final ArrayList ᛸᛲᛵᲁ;
    public final ArrayList ᲇᛲᛲᛳ;
    public final float ᲇᛸᛵᛶ;

    public ᲀᛴᲁ(ArrayList arrayList, ArrayList arrayList2, float f) {
        this.ᲇᛲᛲᛳ = arrayList;
        this.ᛸᛲᛵᲁ = arrayList2;
        this.ᲇᛸᛵᛶ = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲀᛴᲁ)) {
            return false;
        }
        ᲀᛴᲁ r4 = (ᲀᛴᲁ) obj;
        return this.ᲇᛲᛲᛳ.equals(r4.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r4.ᛸᛲᛵᲁ) && ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(9205357640488583168L, 9205357640488583168L) && this.ᲇᛸᛵᛶ == r4.ᲇᛸᛵᛶ;
    }

    public final int hashCode() {
        return ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛸᛵᛶ, (this.ᛸᛲᛵᲁ.hashCode() + (this.ᲇᛲᛲᛳ.hashCode() * 31)) * 961, 31);
    }

    public final String toString() {
        String str;
        float f = this.ᲇᛸᛵᛶ;
        if ((Float.floatToRawIntBits(f) & Integer.MAX_VALUE) < 2139095040) {
            str = "radius=" + f + ", ";
        } else {
            str = "";
        }
        return "RadialGradient(colors=" + this.ᲇᛲᛲᛳ + ", stops=" + this.ᛸᛲᛵᲁ + ", " + str + "tileMode=Clamp)";
    }

    @Override // yyds.ᛵᛶᲈᛱ
    public final Shader ᛶᛴᛵᲁ(long j) {
        float[] fArr;
        long j2 = ᲀᛵᛴᛶ.ᛸᛳᛶᲁ(j);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L);
        float f = this.ᲇᛸᛵᛶ;
        if (f == Float.POSITIVE_INFINITY) {
            f = ᛶᲁᛲᛵ.ᛶᛴᛵᲁ(j) / 2.0f;
        }
        float f2 = f;
        ArrayList arrayList = this.ᲇᛲᛲᛳ;
        ArrayList arrayList2 = this.ᛸᛲᛵᲁ;
        ᛲᛸᛸᛲ.ᛶᛱᛳᛸ(arrayList, arrayList2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
        int size = arrayList.size();
        int[] iArr = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(((ᲀᛷᛳᲇ) arrayList.get(i2)).ᛶᛴᛵᲁ);
        }
        if (arrayList2 != null) {
            fArr = new float[arrayList2.size()];
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                fArr[i] = ((Number) it.next()).floatValue();
                i++;
            }
        } else {
            fArr = null;
        }
        return new RadialGradient(fIntBitsToFloat, fIntBitsToFloat2, f2, iArr, fArr, Shader.TileMode.CLAMP);
    }
}
