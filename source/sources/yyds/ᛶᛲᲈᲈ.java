package yyds;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛶᛲᲈᲈ extends ᛵᛴᲇ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛶᛲᲁᲀ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛶᛲᲈᲈ(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.ᛶᛲᲁᲀ = b;
    }

    /* JADX WARN: Code duplicated, block: B:147:0x02a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x02aa A[LOOP:1: B:136:0x0261->B:148:0x02aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:163:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x016e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        Object obj2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b = 0;
        switch (this.ᛶᛲᲁᲀ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ᛳᛲᛸᲁ r0 = (ᛳᛲᛸᲁ) this.ᛲᛲᛸᲈ;
                ᛸᲀᛶᛷ r2 = r0.ᲇᛵᲀᛷ;
                if (zBooleanValue) {
                    r0.ᲈᛸᲇᛴ();
                } else {
                    if (r0.ᛸᛴᲈᛳ != null) {
                        Object[] objArr3 = r2.ᲇᛲᛲᛳ;
                        long[] jArr = r2.ᛶᛴᛵᲁ;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i2 = 8;
                                    int i3 = 8 - ((~(i - length)) >>> 31);
                                    int i4 = 0;
                                    while (i4 < i3) {
                                        if ((255 & j) < 128) {
                                            ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r0.ᛸᛲᛱᲀ(), new ᛳᲁᲇ(r0, (ᛸᛳᛶᛱ) objArr3[(i << 3) + i4], objArr2 == true ? 1 : 0, b));
                                        }
                                        j >>= i2;
                                        i4++;
                                        i2 = i2;
                                    }
                                    if (i3 == i2) {
                                        if (i != length) {
                                            i++;
                                        }
                                    }
                                } else if (i != length) {
                                    i++;
                                }
                            }
                        }
                        ᛸᛳᛶᛱ r1 = r0.ᲀᲈᛳᲁ;
                        if (r1 != null) {
                            ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r0.ᛸᛲᛱᲀ(), new ᛳᲁᲇ(r0, r1, objArr == true ? 1 : 0, (byte) 1));
                        }
                    }
                    r2.ᛶᛴᛵᲁ();
                    r0.ᲀᲈᛳᲁ = null;
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 1:
                int iIntValue = ((Number) obj).intValue();
                ((ᲇᲇᛶ) this.ᛲᛲᛸᲈ).getClass();
                ᲈᛱᛱᛱ r3 = ᲈᛱᛱᛱ.ᛶᛴᛵᲁ;
                return Boolean.valueOf(iIntValue == 14287 || iIntValue == ᲇᲈᲁᲈ.ᛲᛴᲁᛷ.ᛲᛲᛸᲈ);
            case 2:
                int iIntValue2 = ((Number) obj).intValue();
                ᛲᲈᲈᛱ r4 = ᛲᲈᲈᛱ.ᛶᛴᛵᲁ;
                ᛲᛱᲈᲁ r5 = ᛲᛱᲈᲁ.ᛶᛴᛵᲁ;
                return Boolean.valueOf(iIntValue2 == 6613);
            case 3:
                if (((Number) obj).intValue() == 6607) {
                    if (ᲈᲇᛸᛸ.ᲇᛲᛲᛳ != null) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                ᲈᲇᛸᛸ r6 = ᲈᲇᛸᛸ.ᛶᛴᛵᲁ;
                z = false;
                return Boolean.valueOf(z);
            case 4:
                ((Number) obj).intValue();
                ((ᛸᲇᲀᲈ) this.ᛲᛲᛸᲈ).getClass();
                return Boolean.FALSE;
            case 5:
                int iIntValue3 = ((Number) obj).intValue();
                ((ᛳᛷᲁᲈ) this.ᛲᛲᛸᲈ).getClass();
                return Boolean.valueOf(iIntValue3 == 6614);
            case 6:
                int iIntValue4 = ((Number) obj).intValue();
                ((ᛲᲁᛴᛸ) this.ᛲᛲᛸᲈ).getClass();
                synchronized (ᛶᛱᛴᛶ.ᛴᛱᛲᛵ) {
                    ᲀᲁᛸ r7 = ᛶᛱᛴᛶ.ᛲᛲᛸᲈ;
                    z2 = r7 != null && r7.ᛴᛱᛲᛵ == iIntValue4;
                }
                return Boolean.valueOf(z2);
            case 7:
                return Boolean.valueOf(((Number) obj).intValue() == 6608 && ᛲᲈᛴᛵ.ᲇᛸᛵᛶ != null);
            case 8:
                return Boolean.valueOf(((Number) obj).intValue() == 6609 && ᛶᲀᲇᛶ.ᲁᲈᲁᛶ != null);
            case 9:
                int iIntValue5 = ((Number) obj).intValue();
                ᛷᛷᛵᛶ r8 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                ᲇᲈᲁᲈ.ᲁᲈᲁᛶ.getClass();
                ᛴᛱᛳᲁ r9 = ᲇᲈᲁᲈ.ᛵᛷᛶ;
                r9.getClass();
                ᲈᛴᛸᲀ r10 = new ᲈᛴᛸᲀ(r9, b);
                while (r10.hasNext()) {
                    Object next = r10.next();
                    if (((ᲇᲈᲁᲈ) next).ᛲᛲᛸᲈ == iIntValue5) {
                        obj2 = next;
                        if (((ᲇᲈᲁᲈ) obj2) != null || iIntValue5 == ᲇᲈᲁᲈ.ᛲᛴᲁᛷ.ᛲᛲᛸᲈ) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    }
                }
                if (((ᲇᲈᲁᲈ) obj2) != null) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 10:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-74741565624320L);
                return Long.valueOf(((ᲁᛸᛲᛶ) this.ᛲᛲᛸᲈ).ᛸᛳᛱᛷ((File) obj));
            case 11:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 12:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 13:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 14:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 15:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 16:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 17:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 18:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 19:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 20:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 21:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 22:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 23:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 24:
                return ((ᲀᛵᲀᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ((ᲇᲇᛵᲁ) obj);
            case 25:
                ((ᛴᛲᲁᛳ) this.ᛲᛲᛸᲈ).getClass();
                return ᛴᛲᲁᛳ.ᛷᲈᛸᲀ((String) obj);
            case 26:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-746719263854592L);
                ((ᛵᛸᛶᛳ) this.ᛲᛲᛸᲈ).getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841303033647104L);
                return ᛵᛸᛶᛳ.ᛸᛲᛵᲁ(obj, ᛵᛸᛶᛳ.ᲁᛱᲇᛳ());
            case 27:
                ᛷᛲᛲᛵ r11 = (ᛷᛲᛲᛵ) this.ᛲᛲᛸᲈ;
                ReentrantLock reentrantLock = r11.ᛸᛲᛵᲁ;
                reentrantLock.lock();
                try {
                    List list = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(r11.ᲇᛲᛲᛳ.values());
                    reentrantLock.unlock();
                    Iterator it = list.iterator();
                    if (!it.hasNext()) {
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                    ((ᛸᛱᛸᛷ) it.next()).getClass();
                    throw null;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            case 28:
                ((ᲈᛶᛱᲁ) this.ᛲᛲᛸᲈ).ᛶᛲᲁᲀ((Throwable) obj);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                ((ᲁᛵᛵᲈ) this.ᛲᛲᛸᲈ).getClass();
                return ᲁᛵᛵᲈ.ᛷᲀᛴᛱ(obj);
        }
    }
}
