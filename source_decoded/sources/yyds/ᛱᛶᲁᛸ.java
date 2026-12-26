package yyds;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛱᛶᲁᛸ implements ᛴᛴᲀᛳ, ᛳᛵᲇᛳ, ᲀᛴᲁᛴ, ᛲᛸᛸᛸ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛱᛶᲁᛸ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    public static /* synthetic */ void ᛲᛲᛸᲈ(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void ᛴᛱᛲᛵ(long j, String str) {
        throw new IllegalArgumentException((str + j).toString());
    }

    public static /* synthetic */ void ᛶᛲᲁᲀ(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void ᛷᲈᛸᲀ(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void ᛸᛲᛵᲁ() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void ᛸᛳᛱᛷ(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void ᲀᛵᛵᲁ(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void ᲁᲈᛳᛸ(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void ᲁᲈᲁᛶ(Object obj, String str) {
        throw new ᲁᛸᲇᛶ(str + obj);
    }

    public static /* synthetic */ void ᲇᛸᛵᛶ(int i, String str) {
        throw new IllegalArgumentException((str + i + '.').toString());
    }

    @Override // yyds.ᛴᛴᲀᛳ
    public final void cancel() {
    }

    @Override // yyds.ᛳᛵᲇᛳ
    public final double ᛶᛴᛵᲁ(double d) {
        switch (this.ᛴᛱᛲᛵ) {
            case 8:
                double d2 = d < 0.0d ? -d : d;
                return Math.copySign(d2 >= 0.0031308049535603718d ? (Math.pow(d2, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d2 / 0.07739938080495357d, d);
            case 9:
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
            case 10:
                float[] fArr = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                return ᲇᛲᲀᲇ.ᲈᛵᲇᛶ(ᲇᛲᲀᲇ.ᲇᛲᛲᛳ, d);
            case 11:
                float[] fArr2 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                return ᲇᛲᲀᲇ.ᛶᛴᛵᲁ(ᲇᛲᲀᲇ.ᲇᛲᛲᛳ, d);
            case 12:
                float[] fArr3 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                return ᲇᛲᲀᲇ.ᛸᛲᛵᲁ(ᲇᛲᲀᲇ.ᛸᛲᛵᲁ, d);
            default:
                float[] fArr4 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                return ᲇᛲᲀᲇ.ᲇᛲᛲᛳ(ᲇᛲᲀᲇ.ᛸᛲᛵᲁ, d);
        }
    }

    @Override // yyds.ᛲᛸᛸᛸ
    public final float ᲇᛲᛲᛳ(float f) {
        return f;
    }

    @Override // yyds.ᲀᛴᲁᛴ
    public final Object ᲈᛵᲇᛶ() {
        switch (this.ᛴᛱᛲᛵ) {
            case 14:
                return new ArrayList();
            case 15:
                return new ConcurrentHashMap();
            case 16:
                return new ConcurrentSkipListMap();
            case 17:
                return new LinkedHashSet();
            case 18:
                return new TreeSet();
            case 19:
                return new ArrayDeque();
            case 20:
                return new ᛱᛳᛱᛶ(true);
            case 21:
                return new LinkedHashMap();
            default:
                return new TreeMap();
        }
    }
}
