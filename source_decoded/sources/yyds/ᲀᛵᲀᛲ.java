package yyds;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲀᛵᲀᛲ {
    public static boolean ᛶᛲᲁᲀ(ᲇᲇᛵᲁ r1) {
        int i = r1.ᲈᛵᲇᛶ;
        return i == 6 || i == 7;
    }

    public ᛴᛵᲈ ᛲᛲᛸᲈ(int i, ᛷᛷᲇᛵ r12, boolean z) {
        double d = r12.ᲇᛲᛲᛳ;
        double d2 = r12.ᲈᛵᲇᛶ;
        switch (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i)) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d2, 0.0d);
            case 1:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d2, 2.0d);
            case 2:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d2, 8.0d);
            case 3:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d2, 12.0d);
            case 4:
                double d3 = (d2 + 15.0d) % 360.0d;
                if (d3 < 0.0d) {
                    d3 += 360.0d;
                }
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d3, 12.0d);
            case 5:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d2, (d / 8.0d) + 4.0d);
            case 6:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d2, (d / 8.0d) + 4.0d);
            case 7:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d2, 0.0d);
            case 8:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d2, 16.0d);
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return null;
        }
    }

    public ᛵᛶᛲᛵ ᛲᛴᲁᛷ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "primary_container";
        r0.ᲇᛲᛲᛳ = new ᛴᲁᛳᲇ((byte) 5);
        r0.ᛸᛲᛵᲁ = new ᛴᲁᛳᲇ(this, (byte) 15);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛶᛲᲈᲈ(1, this, ᲀᛵᲀᛲ.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 18);
        r0.ᲁᲈᲁᛶ = new ᛴᲁᛳᲇ((byte) 25);
        r0.ᛸᛳᛱᛷ = new ᛴᛲᛸᛴ(this, (byte) 7);
        return r0.ᛶᛴᛵᲁ();
    }

    public ᛴᛵᲈ ᛴᛱᛲᛵ(int i, ᛷᛷᲇᛵ r10, boolean z) {
        double d = r10.ᲈᛵᲇᛶ;
        switch (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i)) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 0.0d);
            case 1:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 2.0d);
            case 2:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 6.0d);
            case 3:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 10.0d);
            case 4:
                double d2 = (d + 15.0d) % 360.0d;
                if (d2 < 0.0d) {
                    d2 += 360.0d;
                }
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d2, 8.0d);
            case 5:
            case 6:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, r10.ᲇᛲᛲᛳ / 8.0d);
            case 7:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 0.0d);
            case 8:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 10.0d);
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return null;
        }
    }

    public ᛵᛶᛲᛵ ᛵᛷᛶ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "primary_fixed_dim";
        r0.ᲇᛲᛲᛳ = new ᛳᲈᲈᛲ((byte) 23);
        r0.ᛸᛲᛵᲁ = new ᲈᲁᛲᛵ((byte) 21);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛶᛲᲈᲈ(1, this, ᲀᛵᲀᛲ.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 20);
        r0.ᲁᲈᲁᛶ = new ᲈᲁᛲᛵ((byte) 22);
        r0.ᛸᛳᛱᛷ = new ᛴᛲᛸᛴ(this, (byte) 0);
        return r0.ᛶᛴᛵᲁ();
    }

    public ᛵᛶᛲᛵ ᛵᲇᛴᲇ() {
        ᛸᲀᲁᛳ r2 = new ᛸᲀᲁᛳ();
        r2.ᲈᛵᲇᛶ = "surface_dim";
        r2.ᲇᛲᛲᛳ = new ᛳᲈᲈᛲ((byte) 18);
        r2.ᛸᛲᛵᲁ = new ᛳᲈᲈᛲ((byte) 19);
        r2.ᛶᛴᛵᲁ = true;
        return r2.ᛶᛴᛵᲁ();
    }

    public ᛵᛶᛲᛵ ᛶᛴᛵᲁ() {
        ᛸᲀᲁᛳ r2 = new ᛸᲀᲁᛳ();
        r2.ᲈᛵᲇᛶ = "background";
        r2.ᲇᛲᛲᛳ = new ᲈᲁᛲᛵ((byte) 20);
        r2.ᛸᛲᛵᲁ = new ᲇᛳᛵᛳ((byte) 3);
        r2.ᛶᛴᛵᲁ = true;
        return r2.ᛶᛴᛵᲁ();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    public double ᛷᲈᛸᲀ(ᲇᲇᛵᲁ r32, ᛵᛶᛲᛵ r33) {
        ᛵᛶᛲᛵ r1;
        boolean z;
        boolean z2;
        boolean z3 = r32.ᲇᛲᛲᛳ;
        ᲀᛸᲁᛱ r3 = r33.ᲁᲈᲁᛶ;
        ᲀᛸᲁᛱ r4 = r33.ᛴᛱᛲᛵ;
        ᲀᛸᲁᛱ r5 = r33.ᛸᛳᛱᛷ;
        Double dValueOf = null;
        ᛲᛷᲈᛴ r6 = r5 == null ? null : (ᛲᛷᲈᛴ) r5.ᲁᲈᲁᛶ(r32);
        if (r6 == null) {
            double dDoubleValue = ((Number) r33.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(r32)).doubleValue();
            if (r4 == null || r3 == null) {
                return dDoubleValue;
            }
            ᛵᛶᛲᛵ r2 = (ᛵᛶᛲᛵ) r4.ᲁᲈᲁᛶ(r32);
            double d = r2 != null ? r2.ᛶᛴᛵᲁ(r32) : 0.0d;
            ᛵᲈᲁᛵ r7 = (ᛵᲈᲁᛵ) r3.ᲁᲈᲁᛶ(r32);
            double d2 = r7 != null ? r7.ᛶᛴᛵᲁ() : 0.0d;
            if (ᛵᛳᲁᲈ.ᲈᛴᛱᲇ(d, dDoubleValue) < d2) {
                dDoubleValue = ᛳᛲᛵᲁ.ᲁᲈᲁᛶ(d, d2);
            }
            if (r33.ᛸᛲᛵᲁ && 50.0d <= dDoubleValue && dDoubleValue < 60.0d) {
                dDoubleValue = ᛵᛳᲁᲈ.ᲈᛴᛱᲇ(49.0d, d) >= d2 ? 49.0d : 60.0d;
            }
            ᲀᛸᲁᛱ r8 = r33.ᛲᛲᛸᲈ;
            if (r8 != null && (r1 = (ᛵᛶᛲᛵ) r8.ᲁᲈᲁᛶ(r32)) != null) {
                dValueOf = Double.valueOf(r1.ᛶᛴᛵᲁ(r32));
            }
            if (dValueOf != null) {
                ᛵᛶᛲᛵ r9 = (ᛵᛶᛲᛵ) r4.ᲁᲈᲁᛶ(r32);
                double d3 = r9 != null ? r9.ᛶᛴᛵᲁ(r32) : 0.0d;
                double dMax = Math.max(d3, dValueOf.doubleValue());
                double dMin = Math.min(d3, dValueOf.doubleValue());
                if (ᛵᛳᲁᲈ.ᲈᛴᛱᲇ(dMax, dDoubleValue) < d2 || ᛵᛳᲁᲈ.ᲈᛴᛱᲇ(dMin, dDoubleValue) < d2) {
                    double d4 = ᛵᛳᲁᲈ.ᛵᛷᛶ(dMax, d2);
                    double d5 = ᛵᛳᲁᲈ.ᛸᛳᛱᛷ(dMin, d2);
                    ArrayList arrayList = new ArrayList();
                    if (d4 != -1.0d) {
                        arrayList.add(Double.valueOf(d4));
                    }
                    if (d5 != -1.0d) {
                        arrayList.add(Double.valueOf(d5));
                    }
                    if (Math.rint(d3) < 60.0d || Math.rint(dValueOf.doubleValue()) < 60.0d) {
                        if (d4 == -1.0d) {
                            return 100.0d;
                        }
                        return d4;
                    }
                    if (arrayList.size() == 1) {
                        return ((Number) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(arrayList)).doubleValue();
                    }
                    if (d5 == -1.0d) {
                        return 0.0d;
                    }
                    return d5;
                }
            }
            return dDoubleValue;
        }
        ᛵᛶᛲᛵ r10 = r6.ᛶᛴᛵᲁ;
        ᛵᛶᛲᛵ r11 = r6.ᲈᛵᲇᛶ;
        double d6 = r6.ᲇᛲᛲᛳ;
        int i = r6.ᛸᛲᛵᲁ;
        boolean z4 = r6.ᲇᛸᛵᛶ;
        if (i == 5 || ((i == 2 && !z3) || (i == 1 && !z3))) {
            r11 = r10;
            r10 = r11;
        }
        String str = r33.ᛶᛴᛵᲁ;
        String str2 = r11.ᛶᛴᛵᲁ;
        ᲀᛸᲁᛱ r13 = r11.ᲁᲈᲁᛶ;
        boolean z5 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, str2);
        double d7 = z3 ? 1 : -1;
        double dDoubleValue2 = ((Number) r11.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(r32)).doubleValue();
        ᲀᛸᲁᛱ r12 = r10.ᲇᛲᛲᛳ;
        ᲀᛸᲁᛱ r14 = r10.ᲁᲈᲁᛶ;
        double dDoubleValue3 = ((Number) r12.ᲁᲈᲁᛶ(r32)).doubleValue();
        if (r4 == null || r13 == null || r14 == null) {
            z = z5;
            z2 = z4;
        } else {
            ᛵᛶᛲᛵ r15 = (ᛵᛶᛲᛵ) r4.ᲁᲈᲁᛶ(r32);
            ᛵᲈᲁᛵ r16 = (ᛵᲈᲁᛵ) r13.ᲁᲈᲁᛶ(r32);
            ᛵᲈᲁᛵ r17 = (ᛵᲈᲁᛵ) r14.ᲁᲈᲁᛶ(r32);
            if (r15 == null || r16 == null || r17 == null) {
                z = z5;
                z2 = z4;
            } else {
                double d8 = r16.ᛶᛴᛵᲁ();
                z2 = z4;
                double d9 = r17.ᛶᛴᛵᲁ();
                z = z5;
                double d10 = r15.ᛶᛴᛵᲁ(r32);
                if (ᛵᛳᲁᲈ.ᲈᛴᛱᲇ(d10, dDoubleValue2) < d8) {
                    dDoubleValue2 = ᛳᛲᛵᲁ.ᲁᲈᲁᛶ(d10, d8);
                }
                if (ᛵᛳᲁᲈ.ᲈᛴᛱᲇ(d10, dDoubleValue3) < d9) {
                    dDoubleValue3 = ᛳᛲᛵᲁ.ᲁᲈᲁᛶ(d10, d9);
                }
            }
        }
        if ((dDoubleValue3 - dDoubleValue2) * d7 < d6) {
            double d11 = d6 * d7;
            dDoubleValue3 = ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(dDoubleValue2 + d11, 0.0d, 100.0d);
            if ((dDoubleValue3 - dDoubleValue2) * d7 < d6) {
                dDoubleValue2 = ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(dDoubleValue3 - d11, 0.0d, 100.0d);
            }
        }
        if (50.0d <= dDoubleValue2 && dDoubleValue2 < 60.0d) {
            double d12 = d6 * d7;
            if (d7 > 0.0d) {
                dDoubleValue3 = Math.max(dDoubleValue3, d12 + 60.0d);
                dDoubleValue2 = 60.0d;
            } else {
                dDoubleValue3 = Math.min(dDoubleValue3, d12 + 49.0d);
                dDoubleValue2 = 49.0d;
            }
        } else if (50.0d <= dDoubleValue3 && dDoubleValue3 < 60.0d) {
            if (z2) {
                double d13 = d6 * d7;
                if (d7 > 0.0d) {
                    dDoubleValue3 = Math.max(dDoubleValue3, d13 + 60.0d);
                    dDoubleValue2 = 60.0d;
                } else {
                    dDoubleValue3 = Math.min(dDoubleValue3, d13 + 49.0d);
                    dDoubleValue2 = 49.0d;
                }
            } else {
                dDoubleValue3 = d7 > 0.0d ? 60.0d : 49.0d;
            }
        }
        return z ? dDoubleValue2 : dDoubleValue3;
    }

    public ᛴᛵᲈ ᛸᛲᛵᲁ(int i, ᛷᛷᲇᛵ r2, boolean z) {
        switch (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i)) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                break;
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                break;
        }
        return null;
    }

    public ᛴᛵᲈ ᛸᛳᛱᛷ(int i, ᛷᛷᲇᛵ r10, boolean z) {
        double d = r10.ᲈᛵᲇᛶ;
        switch (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i)) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 0.0d);
            case 1:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 8.0d);
            case 2:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 16.0d);
            case 3:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(ᲀᛷᛷᛱ.ᛶᛱᛳᛸ(r10, new double[]{0.0d, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d}, new double[]{18.0d, 15.0d, 10.0d, 12.0d, 15.0d, 18.0d, 15.0d, 12.0d, 12.0d}), 24.0d);
            case 4:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(ᲀᛷᛷᛱ.ᛶᛱᛳᛸ(r10, new double[]{0.0d, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d}, new double[]{45.0d, 95.0d, 45.0d, 20.0d, 45.0d, 90.0d, 45.0d, 45.0d, 45.0d}), 24.0d);
            case 5:
            case 6:
                double d2 = r10.ᲇᛲᛲᛳ;
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, Math.max(d2 - 32.0d, d2 * 0.5d));
            case 7:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 16.0d);
            case 8:
                double d3 = (d - 50.0d) % 360.0d;
                if (d3 < 0.0d) {
                    d3 += 360.0d;
                }
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d3, 36.0d);
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return null;
        }
    }

    public ᛵᛶᛲᛵ ᛸᛳᛶᲁ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "secondary";
        r0.ᲇᛲᛲᛳ = new ᛳᲈᲈᛲ((byte) 15);
        r0.ᛸᛲᛵᲁ = new ᛳᲈᲈᛲ((byte) 24);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛶᛲᲈᲈ(1, this, ᲀᛵᲀᛲ.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 21);
        r0.ᲁᲈᲁᛶ = new ᲈᲁᛲᛵ((byte) 25);
        r0.ᛸᛳᛱᛷ = new ᛴᛲᛸᛴ(this, (byte) 1);
        return r0.ᛶᛴᛵᲁ();
    }

    public ᛵᛶᛲᛵ ᛸᛴᲈᛳ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "tertiary";
        r0.ᲇᛲᛲᛳ = new ᛳᲈᲈᛲ((byte) 20);
        r0.ᛸᛲᛵᲁ = new ᛳᲈᲈᛲ((byte) 21);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛶᛲᲈᲈ(1, this, ᲀᛵᲀᛲ.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 23);
        r0.ᲁᲈᲁᛶ = new ᛳᲈᲈᛲ((byte) 22);
        r0.ᛸᛳᛱᛷ = new ᛴᛲᛸᛴ(this, (byte) 9);
        return r0.ᛶᛴᛵᲁ();
    }

    /* JADX WARN: Code duplicated, block: B:89:0x021d  */
    public ᛴᛵᲈ ᲀᛵᛵᲁ(int i, ᛷᛷᲇᛵ r30, boolean z) {
        ᛷᛷᲇᛵ r2;
        double dAbs;
        int i2;
        double d = r30.ᲈᛵᲇᛶ;
        double d2 = 360.0d;
        double d3 = 0.0d;
        switch (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i)) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 0.0d);
            case 1:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 16.0d);
            case 2:
            case 7:
                double d4 = (d + 60.0d) % 360.0d;
                if (d4 < 0.0d) {
                    d4 += 360.0d;
                }
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d4, 24.0d);
            case 3:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(ᲀᛷᛷᛱ.ᛶᛱᛳᛸ(r30, new double[]{0.0d, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d}, new double[]{35.0d, 30.0d, 20.0d, 25.0d, 30.0d, 35.0d, 30.0d, 25.0d, 25.0d}), 32.0d);
            case 4:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(ᲀᛷᛷᛱ.ᛶᛱᛳᛸ(r30, new double[]{0.0d, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d}, new double[]{120.0d, 120.0d, 20.0d, 45.0d, 20.0d, 15.0d, 20.0d, 120.0d, 120.0d}), 32.0d);
            case 5:
                ᛷᛷᛵᛵ r3 = new ᛷᛷᛵᛵ(r30);
                ᛷᛷᲇᛵ r4 = r3.ᲈᛵᲇᛶ;
                if (r4 == null) {
                    double d5 = ((ᛷᛷᲇᛵ) ((ArrayList) r3.ᲈᛵᲇᛶ()).get(0)).ᲈᛵᲇᛶ;
                    double dDoubleValue = ((Number) ((HashMap) r3.ᛸᛲᛵᲁ()).get((ᛷᛷᲇᛵ) ((ArrayList) r3.ᲈᛵᲇᛶ()).get(0))).doubleValue();
                    double d6 = r3.ᲇᛸᛵᛶ().ᲈᛵᲇᛶ;
                    double dDoubleValue2 = ((Number) ((HashMap) r3.ᛸᛲᛵᲁ()).get(r3.ᲇᛸᛵᛶ())).doubleValue() - dDoubleValue;
                    if (d5 >= d6 ? !(d5 <= d || d <= d6) : !(d5 <= d && d <= d6)) {
                        d6 = d5;
                        d5 = d6;
                    }
                    ᛷᛷᲇᛵ r1 = (ᛷᛷᲇᛵ) ((ArrayList) r3.ᛶᛴᛵᲁ()).get((int) Math.rint(d));
                    double d7 = 1.0d - r3.ᲇᛲᛲᛳ(r30);
                    double d8 = 1000.0d;
                    r4 = r1;
                    double d9 = 0.0d;
                    while (d9 <= d2) {
                        double d10 = ((1.0d * d9) + d6) % d2;
                        if (d10 < 0.0d) {
                            d10 += d2;
                        }
                        if (d6 < d5) {
                            if (d6 > d10 || d10 > d5) {
                                d9 += 1.0d;
                            } else {
                                double d11 = d2;
                                r2 = (ᛷᛷᲇᛵ) ((ArrayList) r3.ᛶᛴᛵᲁ()).get((int) Math.rint(d10));
                                dAbs = Math.abs(d7 - ((((Number) ((HashMap) r3.ᛸᛲᛵᲁ()).get(r2)).doubleValue() - dDoubleValue) / dDoubleValue2));
                                if (dAbs < d8) {
                                    r4 = r2;
                                    d8 = dAbs;
                                }
                                d9 += 1.0d;
                                d2 = d11;
                            }
                        } else if (d6 <= d10 || d10 <= d5) {
                            double d12 = d2;
                            r2 = (ᛷᛷᲇᛵ) ((ArrayList) r3.ᛶᛴᛵᲁ()).get((int) Math.rint(d10));
                            dAbs = Math.abs(d7 - ((((Number) ((HashMap) r3.ᛸᛲᛵᲁ()).get(r2)).doubleValue() - dDoubleValue) / dDoubleValue2));
                            if (dAbs < d8) {
                                r4 = r2;
                                d8 = dAbs;
                            }
                            d9 += 1.0d;
                            d2 = d12;
                        } else {
                            d9 += 1.0d;
                        }
                    }
                    r3.ᲈᛵᲇᛶ = r4;
                }
                ᛷᛷᲇᛵ r10 = ᛶᛵᲈ.ᲁᲈᛳᛸ(r4);
                return new ᛴᛵᲈ(r10.ᲈᛵᲇᛶ, r10.ᲇᛲᛲᛳ, r10);
            case 6:
                ᛷᛷᛵᛵ r5 = new ᛷᛷᛵᛵ(r30);
                int iRint = (int) Math.rint(d);
                ᛷᛷᲇᛵ r6 = (ᛷᛷᲇᛵ) ((ArrayList) r5.ᛶᛴᛵᲁ()).get(iRint);
                double d13 = r5.ᲇᛲᛲᛳ(r6);
                ArrayList arrayList = new ArrayList();
                arrayList.add(r6);
                double dAbs2 = 0.0d;
                int i3 = 0;
                while (i3 < 360) {
                    int i4 = (iRint + i3) % 360;
                    if (i4 < 0) {
                        i4 += 360;
                    }
                    double d14 = r5.ᲇᛲᛲᛳ((ᛷᛷᲇᛵ) ((ArrayList) r5.ᛶᛴᛵᲁ()).get(i4));
                    dAbs2 += Math.abs(d14 - d13);
                    i3++;
                    d13 = d14;
                }
                double d15 = dAbs2 / 6.0d;
                double d16 = r5.ᲇᛲᛲᛳ(r6);
                int i5 = 1;
                while (true) {
                    if (arrayList.size() < 6) {
                        int i6 = (iRint + i5) % 360;
                        if (i6 < 0) {
                            i6 += 360;
                        }
                        i2 = 1;
                        ᛷᛷᲇᛵ r7 = (ᛷᛷᲇᛵ) ((ArrayList) r5.ᛶᛴᛵᲁ()).get(i6);
                        double d17 = r5.ᲇᛲᛲᛳ(r7);
                        double dAbs3 = d3 + Math.abs(d17 - d16);
                        boolean z2 = dAbs3 >= ((double) arrayList.size()) * d15;
                        int i7 = 1;
                        while (z2 && arrayList.size() < 6) {
                            arrayList.add(r7);
                            double d18 = dAbs3;
                            z2 = d18 >= ((double) (arrayList.size() + i7)) * d15;
                            i7++;
                            dAbs3 = d18;
                        }
                        double d19 = dAbs3;
                        i5++;
                        if (i5 > 360) {
                            while (arrayList.size() < 6) {
                                arrayList.add(r7);
                            }
                        } else {
                            d16 = d17;
                            d3 = d19;
                        }
                    } else {
                        i2 = 1;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(r30);
                int size = 0 - i2;
                while (size < 0) {
                    size += arrayList.size();
                }
                if (size >= arrayList.size()) {
                    size %= arrayList.size();
                }
                arrayList2.add(0, arrayList.get(size));
                int size2 = i2;
                while (size2 < 0) {
                    size2 += arrayList.size();
                }
                if (size2 >= arrayList.size()) {
                    size2 %= arrayList.size();
                }
                arrayList2.add(arrayList.get(size2));
                ᛷᛷᲇᛵ r8 = ᛶᛵᲈ.ᲁᲈᛳᛸ((ᛷᛷᲇᛵ) arrayList2.get(2));
                return new ᛴᛵᲈ(r8.ᲈᛵᲇᛶ, r8.ᲇᛲᛲᛳ, r8);
            case 8:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 36.0d);
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return null;
        }
    }

    public ᛵᛶᛲᛵ ᲁᛱᲇᛳ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "primary";
        r0.ᲇᛲᛲᛳ = new ᛴᲁᛳᲇ((byte) 19);
        r0.ᛸᛲᛵᲁ = new ᛴᲁᛳᲇ((byte) 20);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛶᛲᲈᲈ(1, this, ᲀᛵᲀᛲ.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 17);
        r0.ᲁᲈᲁᛶ = new ᛴᲁᛳᲇ((byte) 21);
        r0.ᛸᛳᛱᛷ = new ᛴᛲᛸᛴ(this, (byte) 5);
        return r0.ᛶᛴᛵᲁ();
    }

    public ᛵᛶᛲᛵ ᲁᛵᲀᛵ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "secondary_container";
        r0.ᲇᛲᛲᛳ = new ᛴᲁᛳᲇ((byte) 12);
        r0.ᛸᛲᛵᲁ = new ᛴᲁᛳᲇ(this, (byte) 13);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛶᛲᲈᲈ(1, this, ᲀᛵᲀᛲ.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 22);
        r0.ᲁᲈᲁᛶ = new ᛴᲁᛳᲇ((byte) 14);
        r0.ᛸᛳᛱᛷ = new ᛴᛲᛸᛴ(this, (byte) 4);
        return r0.ᛶᛴᛵᲁ();
    }

    public final ᛵᛶᛲᛵ ᲁᲈᛳᛸ(ᲇᲇᛵᲁ r1) {
        return r1.ᲇᛲᛲᛳ ? ᲈᛶᛱᛳ() : ᛵᲇᛴᲇ();
    }

    public ᛴᛵᲈ ᲁᲈᲁᛶ(int i, ᛷᛷᲇᛵ r10, boolean z) {
        double d = r10.ᲈᛵᲇᛶ;
        switch (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i)) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 0.0d);
            case 1:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 12.0d);
            case 2:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 36.0d);
            case 3:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 200.0d);
            case 4:
                double d2 = (d + 240.0d) % 360.0d;
                if (d2 < 0.0d) {
                    d2 += 360.0d;
                }
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d2, 40.0d);
            case 5:
            case 6:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, r10.ᲇᛲᛲᛳ);
            case 7:
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 48.0d);
            case 8:
                double d3 = (d - 50.0d) % 360.0d;
                if (d3 < 0.0d) {
                    d3 += 360.0d;
                }
                return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d3, 48.0d);
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return null;
        }
    }

    public ᛵᛶᛲᛵ ᲇᛲᛲᛳ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "error_container";
        r0.ᲇᛲᛲᛳ = new ᲇᛳᛵᛳ((byte) 7);
        r0.ᛸᛲᛵᲁ = new ᲇᛳᛵᛳ((byte) 8);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛶᛲᲈᲈ(1, this, ᲀᛵᲀᛲ.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 12);
        r0.ᲁᲈᲁᛶ = new ᲇᛳᛵᛳ((byte) 9);
        r0.ᛸᛳᛱᛷ = new ᛴᛲᛸᛴ(this, (byte) 3);
        return r0.ᛶᛴᛵᲁ();
    }

    public ᛷᛷᲇᛵ ᲇᛸᛵᛶ(ᲇᲇᛵᲁ r7, ᛵᛶᛲᛵ r8) {
        double d = ᛷᲈᛸᲀ(r7, r8);
        ᛴᛵᲈ r6 = (ᛴᛵᲈ) r8.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ(r7);
        return ᛳᲁᛲᲁ.ᲁᲈᛳᛸ(r6.ᛶᛴᛵᲁ, r6.ᲈᛵᲇᛶ, d);
    }

    public ᛵᛶᛲᛵ ᲇᲈᛱᛵ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "primary_fixed";
        r0.ᲇᛲᛲᛳ = new ᛴᲁᛳᲇ((byte) 24);
        r0.ᛸᛲᛵᲁ = new ᛴᲁᛳᲇ((byte) 26);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛶᛲᲈᲈ(1, this, ᲀᛵᲀᛲ.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 19);
        r0.ᲁᲈᲁᛶ = new ᛴᲁᛳᲇ((byte) 27);
        r0.ᛸᛳᛱᛷ = new ᛴᛲᛸᛴ(this, (byte) 6);
        return r0.ᛶᛴᛵᲁ();
    }

    public ᛵᛶᛲᛵ ᲈᛴᛱᲇ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "tertiary_container";
        r0.ᲇᛲᛲᛳ = new ᛳᲈᲈᛲ((byte) 14);
        r0.ᛸᛲᛵᲁ = new ᛳᲈᲈᛲ(this);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛶᛲᲈᲈ(1, this, ᲀᛵᲀᛲ.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 24);
        r0.ᲁᲈᲁᛶ = new ᛳᲈᲈᛲ((byte) 17);
        r0.ᛸᛳᛱᛷ = new ᛴᛲᛸᛴ(this, (byte) 8);
        return r0.ᛶᛴᛵᲁ();
    }

    public ᛵᛶᛲᛵ ᲈᛵᲇᛶ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "error";
        r0.ᲇᛲᛲᛳ = new ᲈᲁᛲᛵ((byte) 29);
        r0.ᛸᛲᛵᲁ = new ᲇᛳᛵᛳ((byte) 0);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛶᛲᲈᲈ(1, this, ᲀᛵᲀᛲ.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 11);
        r0.ᲁᲈᲁᛶ = new ᲇᛳᛵᛳ((byte) 1);
        r0.ᛸᛳᛱᛷ = new ᛴᛲᛸᛴ(this, (byte) 2);
        return r0.ᛶᛴᛵᲁ();
    }

    public ᛵᛶᛲᛵ ᲈᛶᛱᛳ() {
        ᛸᲀᲁᛳ r2 = new ᛸᲀᲁᛳ();
        r2.ᲈᛵᲇᛶ = "surface_bright";
        r2.ᲇᛲᛲᛳ = new ᲈᲁᛲᛵ((byte) 23);
        r2.ᛸᛲᛵᲁ = new ᲈᲁᛲᛵ((byte) 24);
        r2.ᛶᛴᛵᲁ = true;
        return r2.ᛶᛴᛵᲁ();
    }
}
