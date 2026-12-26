package yyds;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᛸᛸ {
    public static final ᛱᛳᛳᛶ ᛶᛴᛵᲁ = ᛱᛳᛳᛶ.ᲇᛸᛵᛶ;
    public static final ᛸᲀᲈᛷ ᲇᛲᛲᛳ;
    public static final ᛸᛴᲇ ᲈᛵᲇᛶ;

    static {
        ᛸᛴᲇ r0 = new ᛸᛴᲇ((byte) 1, false);
        r0.ᛲᛲᛸᲈ = new ConcurrentHashMap();
        r0.ᲁᲈᲁᛶ = new LinkedList();
        r0.ᛵᛱᛲᛴ(new ᲀᛱᲈᛵ((byte) 19), String.class);
        r0.ᛵᛱᛲᛴ(new ᲀᛱᲈᛵ((byte) 2), Double.class);
        r0.ᛵᛱᛲᛴ(new ᲀᛱᲈᛵ((byte) 3), Date.class);
        r0.ᛵᛱᛲᛴ(new ᲀᛱᲈᛵ((byte) 4), Float.class);
        ᲀᛱᲈᛵ r1 = ᛸᛴᲇ.ᲁᛵᲀᛵ;
        r0.ᛵᛱᛲᛴ(r1, Integer.class, Long.class, Byte.class, Short.class, BigInteger.class, BigDecimal.class);
        r0.ᛵᛱᛲᛴ(r1, Boolean.class);
        r0.ᛵᛱᛲᛴ(new ᲀᛱᲈᛵ((byte) 5), int[].class);
        r0.ᛵᛱᛲᛴ(new ᲀᛱᲈᛵ((byte) 6), short[].class);
        r0.ᛵᛱᛲᛴ(new ᲀᛱᲈᛵ((byte) 7), long[].class);
        r0.ᛵᛱᛲᛴ(new ᲀᛱᲈᛵ((byte) 8), float[].class);
        r0.ᛵᛱᛲᛴ(new ᲀᛱᲈᛵ((byte) 9), double[].class);
        r0.ᛵᛱᛲᛴ(new ᲀᛱᲈᛵ((byte) 10), boolean[].class);
        r0.ᛶᛲᲈᲈ(ᛵᛲᛶ.class, ᛸᛴᲇ.ᛷᲈᛸᲀ);
        r0.ᛶᛲᲈᲈ(ᛶᛷᛴᛶ.class, ᛸᛴᲇ.ᲀᛵᛵᲁ);
        r0.ᛶᛲᲈᲈ(ᲈᛵᲈᲀ.class, ᛸᛴᲇ.ᲁᲈᛳᛸ);
        r0.ᛶᛲᲈᲈ(ᲀᲁᛳᛴ.class, ᛸᛴᲇ.ᛶᛲᲁᲀ);
        r0.ᛶᛲᲈᲈ(Map.class, ᛸᛴᲇ.ᲇᲈᛱᛵ);
        r0.ᛶᛲᲈᲈ(Iterable.class, ᛸᛴᲇ.ᲁᛱᲇᛳ);
        r0.ᛶᛲᲈᲈ(Enum.class, ᛸᛴᲇ.ᛲᛴᲁᛷ);
        r0.ᛶᛲᲈᲈ(Number.class, r1);
        ᲈᛵᲇᛶ = r0;
        ᲇᛲᛲᛳ = new ᛸᲀᲈᛷ((byte) 27);
    }

    public static void ᛶᛴᛵᲁ(Object obj, StringBuilder sb, ᛱᛳᛳᛶ r10) {
        if (obj == null) {
            sb.append("null");
            return;
        }
        Class<?> cls = obj.getClass();
        ᛸᛴᲇ r2 = ᲈᛵᲇᛶ;
        ᲀᛱᲈᛵ r3 = (ᲀᛱᲈᛵ) ((ConcurrentHashMap) r2.ᛲᛲᛸᲈ).get(cls);
        if (r3 == null) {
            if (cls.isArray()) {
                r3 = ᛸᛴᲇ.ᛸᛳᛶᲁ;
            } else {
                Class<?> cls2 = obj.getClass();
                Iterator it = ((LinkedList) r2.ᲁᲈᲁᛶ).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        r3 = null;
                        break;
                    }
                    ᛴᲀᛸᲀ r6 = (ᛴᲀᛸᲀ) it.next();
                    if (r6.ᛶᛴᛵᲁ.isAssignableFrom(cls2)) {
                        r3 = r6.ᲈᛵᲇᛶ;
                        break;
                    }
                }
                if (r3 == null) {
                    r3 = ᛸᛴᲇ.ᛵᛷᛶ;
                }
            }
            r2.ᛵᛱᛲᛴ(r3, cls);
        }
        int i = 0;
        boolean z = true;
        switch (r3.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r10.getClass();
                sb.append('[');
                Object[] objArr = (Object[]) obj;
                int length = objArr.length;
                boolean z2 = false;
                while (i < length) {
                    Object obj2 = objArr[i];
                    if (z2) {
                        sb.append(',');
                    } else {
                        z2 = true;
                    }
                    ᛶᛴᛵᲁ(obj2, sb, r10);
                    i++;
                }
                sb.append(']');
                return;
            case 1:
                ᛲᲁᛱᛷ.ᛶᛴᛵᲁ(obj.getClass());
                throw null;
            case 2:
                Double d = (Double) obj;
                if (d.isInfinite()) {
                    sb.append("null");
                    return;
                } else {
                    sb.append((CharSequence) d.toString());
                    return;
                }
            case 3:
                sb.append('\"');
                String string = ((Date) obj).toString();
                if (string != null) {
                    r10.ᛸᛲᛵᲁ.ᲀᛵᛵᲁ(string, sb);
                }
                sb.append('\"');
                return;
            case 4:
                Float f = (Float) obj;
                if (f.isInfinite()) {
                    sb.append("null");
                    return;
                } else {
                    sb.append((CharSequence) f.toString());
                    return;
                }
            case 5:
                int[] iArr = (int[]) obj;
                r10.getClass();
                sb.append('[');
                int length2 = iArr.length;
                boolean z3 = false;
                while (i < length2) {
                    int i2 = iArr[i];
                    if (z3) {
                        sb.append(',');
                    } else {
                        z3 = true;
                    }
                    sb.append((CharSequence) Integer.toString(i2));
                    i++;
                }
                sb.append(']');
                return;
            case 6:
                short[] sArr = (short[]) obj;
                r10.getClass();
                sb.append('[');
                int length3 = sArr.length;
                boolean z4 = false;
                while (i < length3) {
                    short s = sArr[i];
                    if (z4) {
                        sb.append(',');
                    } else {
                        z4 = true;
                    }
                    sb.append((CharSequence) Short.toString(s));
                    i++;
                }
                sb.append(']');
                return;
            case 7:
                long[] jArr = (long[]) obj;
                r10.getClass();
                sb.append('[');
                int length4 = jArr.length;
                boolean z5 = false;
                while (i < length4) {
                    long j = jArr[i];
                    if (z5) {
                        sb.append(',');
                    } else {
                        z5 = true;
                    }
                    sb.append((CharSequence) Long.toString(j));
                    i++;
                }
                sb.append(']');
                return;
            case 8:
                float[] fArr = (float[]) obj;
                r10.getClass();
                sb.append('[');
                int length5 = fArr.length;
                boolean z6 = false;
                while (i < length5) {
                    float f2 = fArr[i];
                    if (z6) {
                        sb.append(',');
                    } else {
                        z6 = true;
                    }
                    sb.append((CharSequence) Float.toString(f2));
                    i++;
                }
                sb.append(']');
                return;
            case 9:
                double[] dArr = (double[]) obj;
                r10.getClass();
                sb.append('[');
                int length6 = dArr.length;
                boolean z7 = false;
                while (i < length6) {
                    double d2 = dArr[i];
                    if (z7) {
                        sb.append(',');
                    } else {
                        z7 = true;
                    }
                    sb.append((CharSequence) Double.toString(d2));
                    i++;
                }
                sb.append(']');
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj;
                r10.getClass();
                sb.append('[');
                int length7 = zArr.length;
                boolean z8 = false;
                while (i < length7) {
                    boolean z9 = zArr[i];
                    if (z8) {
                        sb.append(',');
                    } else {
                        z8 = true;
                    }
                    sb.append((CharSequence) Boolean.toString(z9));
                    i++;
                }
                sb.append(']');
                return;
            case 11:
                ((ᛵᛲᛶ) obj).ᛸᛲᛵᲁ(sb);
                return;
            case 12:
                ((ᛵᛲᛶ) obj).ᲈᛵᲇᛶ(sb, r10);
                return;
            case 13:
                sb.append((CharSequence) ((ᲈᛵᲈᲀ) obj).ᛶᛴᛵᲁ(r10));
                return;
            case 14:
                sb.append((CharSequence) ((ᲀᲁᛳᛴ) obj).ᲇᛲᛲᛳ());
                return;
            case 15:
                r10.getClass();
                sb.append('[');
                for (Object obj3 : (Iterable) obj) {
                    if (z) {
                        z = false;
                    } else {
                        sb.append(',');
                    }
                    if (obj3 == null) {
                        sb.append("null");
                    } else {
                        ᛶᛴᛵᲁ(obj3, sb, r10);
                    }
                }
                sb.append(']');
                return;
            case 16:
                r10.ᛶᛴᛵᲁ(((Enum) obj).name(), sb);
                return;
            case 17:
                r10.getClass();
                sb.append('{');
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object value = entry.getValue();
                    if (value != null || !r10.ᛶᛴᛵᲁ) {
                        if (z) {
                            z = false;
                        } else {
                            sb.append(',');
                        }
                        ᛸᛴᲇ.ᛸᛲᲁᲀ(entry.getKey().toString(), value, sb, r10);
                    }
                }
                sb.append('}');
                return;
            case 18:
                sb.append((CharSequence) obj.toString());
                return;
            default:
                r10.ᛶᛴᛵᲁ((String) obj, sb);
                return;
        }
    }
}
