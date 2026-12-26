package yyds;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛷᛵᛵ {
    public final ᛷᛷᲇᛵ ᛶᛴᛵᲁ;
    public ArrayList ᛸᛲᛵᲁ;
    public ArrayList ᲇᛲᛲᛳ;
    public HashMap ᲇᛸᛵᛶ;
    public ᛷᛷᲇᛵ ᲈᛵᲇᛶ;

    public ᛷᛷᛵᛵ(ᛷᛷᲇᛵ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᛷᛷᛵᛵ) && this.ᛶᛴᛵᲁ.equals(((ᛷᛷᛵᛵ) obj).ᛶᛴᛵᲁ);
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
    }

    public final String toString() {
        return "TemperatureCache(input=" + this.ᛶᛴᛵᲁ + ")";
    }

    public final List ᛶᛴᛵᲁ() {
        ArrayList arrayList = this.ᛸᛲᛵᲁ;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (double d = 0.0d; d <= 360.0d; d += 1.0d) {
            ᛷᛷᲇᛵ r1 = this.ᛶᛴᛵᲁ;
            arrayList2.add(ᛳᲁᛲᲁ.ᲁᲈᛳᛸ(d, r1.ᲇᛲᛲᛳ, r1.ᛸᛲᛵᲁ));
        }
        List listSingletonList = Collections.singletonList(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = listSingletonList.iterator();
        while (it.hasNext()) {
            ᲁᛱᛶᛶ.ᛳᲁᲇ((Iterable) it.next(), arrayList3);
        }
        this.ᛸᛲᛵᲁ = arrayList3;
        return arrayList3;
    }

    public final Map ᛸᛲᛵᲁ() {
        HashMap map = this.ᲇᛸᛵᛶ;
        if (map != null) {
            return map;
        }
        ArrayList<ᛷᛷᲇᛵ> arrayList = new ArrayList(ᛶᛴᛵᲁ());
        arrayList.add(this.ᛶᛴᛵᲁ);
        HashMap map2 = new HashMap();
        for (ᛷᛷᲇᛵ r3 : arrayList) {
            int i = r3.ᛶᛴᛵᲁ;
            double d = ᛳᛴᛱᛸ.ᛸᛳᛶᲁ((i >> 16) & 255);
            double d2 = ᛳᛴᛱᛸ.ᛸᛳᛶᲁ((i >> 8) & 255);
            double d3 = ᛳᛴᛱᛸ.ᛸᛳᛶᲁ(i & 255);
            double[][] dArr = ᛳᛴᛱᛸ.ᛶᛴᛵᲁ;
            double[] dArr2 = dArr[0];
            double d4 = (dArr2[2] * d3) + (dArr2[1] * d2) + (dArr2[0] * d);
            double[] dArr3 = dArr[1];
            double d5 = (dArr3[2] * d3) + (dArr3[1] * d2) + (dArr3[0] * d);
            double[] dArr4 = dArr[2];
            double d6 = (dArr4[2] * d3) + (dArr4[1] * d2) + (dArr4[0] * d);
            double[] dArr5 = ᛳᛴᛱᛸ.ᲈᛵᲇᛶ;
            double d7 = d4 / dArr5[0];
            double d8 = d5 / dArr5[1];
            double d9 = d6 / dArr5[2];
            double d10 = ᛳᛴᛱᛸ.ᲇᲈᛱᛵ(d7);
            double d11 = ᛳᛴᛱᛸ.ᲇᲈᛱᛵ(d8);
            double[] dArr6 = {(116.0d * d11) - 16.0d, (d10 - d11) * 500.0d, (d11 - ᛳᛴᛱᛸ.ᲇᲈᛱᛵ(d9)) * 200.0d};
            double dAtan2 = (Math.atan2(dArr6[2], dArr6[1]) * 57.29577951308232d) % 360.0d;
            if (dAtan2 < 0.0d) {
                dAtan2 += 360.0d;
            }
            double dPow = Math.pow(Math.hypot(dArr6[1], dArr6[2]), 1.07d) * 0.02d;
            double d12 = (dAtan2 - 50.0d) % 360.0d;
            if (d12 < 0.0d) {
                d12 += 360.0d;
            }
            map2.put(r3, Double.valueOf((Math.cos(d12 * 0.017453292519943295d) * dPow) - 0.5d));
        }
        this.ᲇᛸᛵᛶ = map2;
        return map2;
    }

    public final double ᲇᛲᛲᛳ(ᛷᛷᲇᛵ r6) {
        double dDoubleValue = ((Number) ((HashMap) ᛸᛲᛵᲁ()).get(ᲇᛸᛵᛶ())).doubleValue() - ((Number) ((HashMap) ᛸᛲᛵᲁ()).get((ᛷᛷᲇᛵ) ((ArrayList) ᲈᛵᲇᛶ()).get(0))).doubleValue();
        double dDoubleValue2 = ((Number) ((HashMap) ᛸᛲᛵᲁ()).get(r6)).doubleValue() - ((Number) ((HashMap) ᛸᛲᛵᲁ()).get((ᛷᛷᲇᛵ) ((ArrayList) ᲈᛵᲇᛶ()).get(0))).doubleValue();
        if (dDoubleValue == 0.0d) {
            return 0.5d;
        }
        return dDoubleValue2 / dDoubleValue;
    }

    public final ᛷᛷᲇᛵ ᲇᛸᛵᛶ() {
        return (ᛷᛷᲇᛵ) ((ArrayList) ᲈᛵᲇᛶ()).get(((ArrayList) ᲈᛵᲇᛶ()).size() - 1);
    }

    public final List ᲈᛵᲇᛶ() {
        ArrayList arrayList = this.ᲇᛲᛲᛳ;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(ᛶᛴᛵᲁ());
        arrayList2.add(this.ᛶᛴᛵᲁ);
        ᲁᛷᛲᛴ.ᛴᛸᲁᛷ(arrayList2, new ᛵᛷᛶ(this, (byte) 12));
        this.ᲇᛲᛲᛳ = arrayList2;
        return arrayList2;
    }
}
