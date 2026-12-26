package yyds;

import android.view.ViewGroup;
import java.io.File;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛶᛳᲈ implements Comparator {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public static final ᲁᛶᛳᲈ ᲈᛵᲇᛶ = new ᲁᛶᛳᲈ(0);
    public static final ᲁᛶᛳᲈ ᲇᛲᛲᛳ = new ᲁᛶᛳᲈ(1);
    public static final ᲁᛶᛳᲈ ᛸᛲᛵᲁ = new ᲁᛶᛳᲈ(2);
    public static final ᲁᛶᛳᲈ ᲇᛸᛵᛶ = new ᲁᛶᛳᲈ(3);
    public static final ᲁᛶᛳᲈ ᛴᛱᛲᛵ = new ᲁᛶᛳᲈ(4);

    public /* synthetic */ ᲁᛶᛳᲈ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = 1;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᛵᛳᛷ r8 = (ᛴᛵᛳᛷ) obj;
                ᛴᛵᛳᛷ r9 = (ᛴᛵᛳᛷ) obj2;
                if (ᛷᛴᛱᲀ.ᲈᛴᛱᲇ(r8) && ᛷᛴᛱᲀ.ᲈᛴᛱᲇ(r9)) {
                    ᲀᛷᲈᲁ r7 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r8);
                    ᲀᛷᲈᲁ r10 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r9);
                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7, r10)) {
                        Object[] objArr = new ᲀᛷᲈᲁ[16];
                        int i2 = 0;
                        while (r7 != null) {
                            int i3 = i2 + 1;
                            if (objArr.length < i3) {
                                int length = objArr.length;
                                Object[] objArr2 = new Object[Math.max(i3, length << 1)];
                                System.arraycopy(objArr, 0, objArr2, 0, length);
                                objArr = objArr2;
                            }
                            if (i2 != 0) {
                                System.arraycopy(objArr, 0, objArr, 0 + 1, i2 + 0);
                            }
                            objArr[0] = r7;
                            i2++;
                            r7 = r7.ᛸᛳᛶᲁ();
                        }
                        Object[] objArr3 = new ᲀᛷᲈᲁ[16];
                        int i4 = 0;
                        while (r10 != null) {
                            int i5 = i4 + 1;
                            if (objArr3.length < i5) {
                                int length2 = objArr3.length;
                                Object[] objArr4 = new Object[Math.max(i5, length2 << 1)];
                                System.arraycopy(objArr3, 0, objArr4, 0, length2);
                                objArr3 = objArr4;
                            }
                            if (i4 != 0) {
                                System.arraycopy(objArr3, 0, objArr3, 0 + 1, i4 + 0);
                            }
                            objArr3[0] = r10;
                            i4++;
                            r10 = r10.ᛸᛳᛶᲁ();
                        }
                        int iMin = Math.min(i2 - 1, i4 - 1);
                        if (iMin >= 0) {
                            int i6 = 0;
                            while (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(objArr[i6], objArr3[i6])) {
                                if (i6 != iMin) {
                                    i6++;
                                }
                            }
                            return ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(((ᲀᛷᲈᲁ) objArr[i6]).ᲁᛵᲀᛵ(), ((ᲀᛷᲈᲁ) objArr3[i6]).ᲁᛵᲀᛵ());
                        }
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Could not find a common ancestor between the two FocusModifiers.");
                    }
                } else {
                    if (ᛷᛴᛱᲀ.ᲈᛴᛱᲇ(r8)) {
                        return -1;
                    }
                    if (ᛷᛴᛱᲀ.ᲈᛴᛱᲇ(r9)) {
                        return 1;
                    }
                }
                return 0;
            case 1:
                ᲀᛸᛱᲇ r11 = ((ᛵᛲᛸ) obj).ᲁᲈᲁᛶ();
                ᲀᛸᛱᲇ r12 = ((ᛵᛲᛸ) obj2).ᲁᲈᲁᛶ();
                int iCompare = Float.compare(r11.ᛶᛴᛵᲁ, r12.ᛶᛴᛵᲁ);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(r11.ᲈᛵᲇᛶ, r12.ᲈᛵᲇᛶ);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(r11.ᛸᛲᛵᲁ, r12.ᛸᛲᛵᲁ);
                return iCompare3 == 0 ? Float.compare(r11.ᲇᛲᛲᛳ, r12.ᲇᛲᛲᛳ) : iCompare3;
            case 2:
                ᲀᛷᲈᲁ r13 = (ᲀᛷᲈᲁ) obj;
                ᲀᛷᲈᲁ r14 = (ᲀᛷᲈᲁ) obj2;
                int i7 = ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(r14.ᲈᛶᛱᛳ, r13.ᲈᛶᛱᛳ);
                return i7 == 0 ? ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(r13.hashCode(), r14.hashCode()) : i7;
            case 3:
                ᲀᛸᛱᲇ r15 = ((ᛵᛲᛸ) obj).ᲁᲈᲁᛶ();
                ᲀᛸᛱᲇ r16 = ((ᛵᛲᛸ) obj2).ᲁᲈᲁᛶ();
                int iCompare4 = Float.compare(r16.ᲇᛲᛲᛳ, r15.ᲇᛲᛲᛳ);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(r15.ᲈᛵᲇᛶ, r16.ᲈᛵᲇᛶ);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(r15.ᛸᛲᛵᲁ, r16.ᛸᛲᛵᲁ);
                return iCompare6 == 0 ? Float.compare(r16.ᛶᛴᛵᲁ, r15.ᛶᛴᛵᲁ) : iCompare6;
            case 4:
                ᲇᲀᛶᛲ r17 = (ᲇᲀᛶᛲ) obj;
                ᲇᲀᛶᛲ r18 = (ᲇᲀᛶᛲ) obj2;
                int iCompare7 = Float.compare(((ᲀᛸᛱᲇ) r17.ᛴᛱᛲᛵ).ᲈᛵᲇᛶ, ((ᲀᛸᛱᲇ) r18.ᛴᛱᛲᛵ).ᲈᛵᲇᛶ);
                return iCompare7 == 0 ? Float.compare(((ᲀᛸᛱᲇ) r17.ᛴᛱᛲᛵ).ᛸᛲᛵᲁ, ((ᲀᛸᛱᲇ) r18.ᛴᛱᛲᛵ).ᛸᛲᛵᲁ) : iCompare7;
            case 5:
                ᛸᛲᛵᲁ r19 = ((ᲇᛸᛵᛶ) obj2).ᛴᛱᛲᛵ;
                Boolean boolValueOf = Boolean.valueOf(r19 != null && r19.ᛸᛲᛵᲁ);
                ᛸᛲᛵᲁ r20 = ((ᲇᛸᛵᛶ) obj).ᛴᛱᛲᛵ;
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(boolValueOf, Boolean.valueOf(r20 != null && r20.ᛸᛲᛵᲁ));
            case 6:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(((ᲇᛲᛲᛳ) obj).ᛶᛴᛵᲁ, ((ᲇᛲᛲᛳ) obj2).ᛶᛴᛵᲁ);
            case 7:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(((ᛸᛲᛵᲁ) obj).ᛶᛴᛵᲁ, ((ᛸᛲᛵᲁ) obj2).ᛶᛴᛵᲁ);
            case 8:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Integer.valueOf(((ᛵᛸᛳᛵ) obj).ᲈᛵᲇᛶ), Integer.valueOf(((ᛵᛸᛳᛵ) obj2).ᲈᛵᲇᛶ));
            case 9:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Integer.valueOf(((ᛵᛸᛳᛵ) obj).ᲈᛵᲇᛶ), Integer.valueOf(((ᛵᛸᛳᛵ) obj2).ᲈᛵᲇᛶ));
            case 10:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
            case 11:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
            case 12:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
            case 13:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
            case 14:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Boolean.valueOf(!((ᛵᛶᛷᲁ) obj).ᲈᛵᲇᛶ), Boolean.valueOf(!((ᛵᛶᛷᲁ) obj2).ᲈᛵᲇᛶ));
            case 15:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Long.valueOf(((ᛵᛶᛷᲁ) obj).ᛶᛴᛵᲁ.lastModified()), Long.valueOf(((ᛵᛶᛷᲁ) obj2).ᛶᛴᛵᲁ.lastModified()));
            case 16:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Long.valueOf(((ᛵᛶᛷᲁ) obj2).ᛶᛴᛵᲁ.lastModified()), Long.valueOf(((ᛵᛶᛷᲁ) obj).ᛶᛴᛵᲁ.lastModified()));
            case 17:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Integer.valueOf(((ᛳᛵᲁᛱ) obj).ᲈᛵᲇᛶ), Integer.valueOf(((ᛳᛵᲁᛱ) obj2).ᲈᛵᲇᛶ));
            case 18:
                String str = (String) obj;
                String str2 = (String) obj2;
                int iMin2 = Math.min(str.length(), str2.length());
                for (int i8 = 4; i8 < iMin2; i8++) {
                    char cCharAt = str.charAt(i8);
                    char cCharAt2 = str2.charAt(i8);
                    if (cCharAt != cCharAt2) {
                        if (ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(cCharAt, cCharAt2) < 0) {
                            return -1;
                        }
                        return 1;
                    }
                }
                int length3 = str.length();
                int length4 = str2.length();
                if (length3 == length4) {
                    return 0;
                }
                if (length3 < length4) {
                    return -1;
                }
                return 1;
            case 19:
                return ((String) obj).compareToIgnoreCase((String) obj2);
            case 20:
                ᲀᛷᲈᲁ r21 = (ᲀᛷᲈᲁ) obj;
                ᲀᛷᲈᲁ r22 = (ᲀᛷᲈᲁ) obj2;
                int i9 = ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(r21.ᲈᛶᛱᛳ, r22.ᲈᛶᛱᛳ);
                return i9 == 0 ? ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(r21.hashCode(), r22.hashCode()) : i9;
            case 21:
                return ((ᛲᲈᛸᛷ) obj).ᛶᛴᛵᲁ - ((ᛲᲈᛸᛷ) obj2).ᛶᛴᛵᲁ;
            case 22:
                Set set = ᛶᲇᛲᲀ.ᛶᛴᛵᲁ;
                String str3 = ᛶᲇᛲᲀ.ᲇᛲᛲᛳ((String) ((ᛲᛳᲈᛴ) obj).ᲈᛵᲇᛶ);
                Set set2 = ᛶᲇᛲᲀ.ᛶᛴᛵᲁ;
                Integer numValueOf = Integer.valueOf(set2.contains(str3) ? 0 : ᛶᲇᛲᲀ.ᲈᛵᲇᛶ.contains(str3) ? 1 : 2);
                String str4 = ᛶᲇᛲᲀ.ᲇᛲᛲᛳ((String) ((ᛲᛳᲈᛴ) obj2).ᲈᛵᲇᛶ);
                if (set2.contains(str4)) {
                    i = 0;
                } else if (!ᛶᲇᛲᲀ.ᲈᛵᲇᛶ.contains(str4)) {
                    i = 2;
                }
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(numValueOf, Integer.valueOf(i));
            case 23:
                ᛱᲁᛳᛳ r23 = (ᛱᲁᛳᛳ) obj;
                ᛱᲁᛳᛳ r24 = (ᛱᲁᛳᛳ) obj2;
                ᛶᲇᛸᛵ r25 = r23.ᛸᛲᛵᲁ;
                if ((r25 == null) == (r24.ᛸᛲᛵᲁ == null)) {
                    boolean z = r23.ᛶᛴᛵᲁ;
                    if (z == r24.ᛶᛴᛵᲁ) {
                        int i10 = r24.ᲈᛵᲇᛶ - r23.ᲈᛵᲇᛶ;
                        if (i10 != 0) {
                            return i10;
                        }
                        int i11 = r23.ᲇᛲᛲᛳ - r24.ᲇᛲᛲᛳ;
                        if (i11 == 0) {
                            return 0;
                        }
                        return i11;
                    }
                    if (z) {
                        return -1;
                    }
                } else if (r25 != null) {
                    return -1;
                }
                return 1;
            case 24:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 25:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Integer.valueOf(((ViewGroup) obj).getChildCount()), Integer.valueOf(((ViewGroup) obj2).getChildCount()));
            case 26:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Integer.valueOf(((ViewGroup) obj).getChildCount()), Integer.valueOf(((ViewGroup) obj2).getChildCount()));
            case 27:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Boolean.valueOf(((ᲈᛶᛴᛵ) obj2).ᲁᲈᲁᛶ), Boolean.valueOf(((ᲈᛶᛴᛵ) obj).ᲁᲈᲁᛶ));
            case 28:
                return ((ᛸᲈᛴᲁ) obj).ᛲᛲᛸᲈ - ((ᛸᲈᛴᲁ) obj2).ᛲᛲᛸᲈ;
            default:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
        }
    }
}
