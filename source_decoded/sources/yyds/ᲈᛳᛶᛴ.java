package yyds;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛳᛶᛴ {
    public static final Comparator[] ᛶᛴᛵᲁ;
    public static final ᛷᛴᛸᛳ ᲈᛵᲇᛶ;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i = 0;
        while (i < 2) {
            comparatorArr[i] = new ᛵᛷᛶ(new ᛵᛷᛶ(i == 0 ? ᲁᛶᛳᲈ.ᲇᛸᛵᛶ : ᲁᛶᛳᲈ.ᲇᛲᛲᛳ), (byte) 11);
            i++;
        }
        ᛶᛴᛵᲁ = comparatorArr;
        ᲈᛵᲇᛶ = ᛷᛴᛸᛳ.ᛷᲀᛴᛱ;
    }

    public static final void ᛶᛴᛵᲁ(ᛵᛲᛸ r3, ArrayList arrayList, ᲁᛷᛸᲇ r5, ᲁᛷᛸᲇ r6, ᛱᛲᛱᲀ r7) {
        ᛵᲁᛲᲇ r0 = r3.ᛸᛲᛵᲁ;
        Object obj = r0.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛲᲁᲀ);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if ((zBooleanValue || ((Boolean) r6.ᲁᲈᲁᛶ(r3)).booleanValue()) && ((Boolean) r5.ᲁᲈᲁᛶ(r3)).booleanValue()) {
            arrayList.add(r3);
        }
        if (zBooleanValue) {
            r7.ᛲᛲᛸᲈ(r3.ᛴᛱᛲᛵ, ᲈᛵᲇᛶ(r3, r5, r6, r3.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r3.ᲈᛵᲇᛶ : false, (4 & 2) == 0)));
            return;
        }
        List list = r3.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r3.ᲈᛵᲇᛶ : false, (4 & 2) == 0);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ᛶᛴᛵᲁ((ᛵᛲᛸ) list.get(i), arrayList, r5, r6, r7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d0  */
    public static final ArrayList ᲈᛵᲇᛶ(ᛵᛲᛸ r17, ᲁᛷᛸᲇ r18, ᲁᛷᛸᲇ r19, List list) {
        byte b;
        ᛱᛲᛱᲀ r1 = ᲁᲁᲈᛲ.ᛶᛴᛵᲁ;
        ᛱᛲᛱᲀ r2 = new ᛱᛲᛱᲀ();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ᛶᛴᛵᲁ((ᛵᛲᛸ) list.get(i), arrayList, r18, r19, r2);
        }
        char c = r17.ᲇᛲᛲᛳ.ᲇᲀᛴᛸ == ᲀᲈᲈᲁ.ᛲᛲᛸᲈ ? (char) 1 : (char) 0;
        ArrayList arrayList2 = new ArrayList(arrayList.size() / 2);
        int i2 = ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList);
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                ᛵᛲᛸ r9 = (ᛵᛲᛸ) arrayList.get(i3);
                if (i3 == 0) {
                    b = 1;
                    arrayList2.add(new ᲇᲀᛶᛲ(r9.ᲁᲈᲁᛶ(), ᛸᲁᛴᛵ.ᲇᲈᛷᲈ(r9)));
                    break;
                }
                float f = r9.ᲁᲈᲁᛶ().ᲈᛵᲇᛶ;
                float f2 = r9.ᲁᲈᲁᛶ().ᛸᛲᛵᲁ;
                boolean z = f >= f2;
                int i4 = ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList2);
                if (i4 >= 0) {
                    int i5 = 0;
                    while (true) {
                        ᲀᛸᛱᲇ r15 = (ᲀᛸᛱᲇ) ((ᲇᲀᛶᛲ) arrayList2.get(i5)).ᛴᛱᛲᛵ;
                        float f3 = r15.ᲈᛵᲇᛶ;
                        b = 1;
                        float f4 = r15.ᛸᛲᛵᲁ;
                        boolean z2 = f3 >= f4;
                        if (!z && !z2 && Math.max(f, f3) < Math.min(f2, f4)) {
                            arrayList2.set(i5, new ᲇᲀᛶᛲ(new ᲀᛸᛱᲇ(Math.max(r15.ᛶᛴᛵᲁ, 0.0f), Math.max(r15.ᲈᛵᲇᛶ, f), Math.min(r15.ᲇᛲᛲᛳ, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((ᲇᲀᛶᛲ) arrayList2.get(i5)).ᛲᛲᛸᲈ));
                            ((List) ((ᲇᲀᛶᛲ) arrayList2.get(i5)).ᛲᛲᛸᲈ).add(r9);
                            break;
                        }
                        if (i5 != i4) {
                            i5++;
                        }
                    }
                } else {
                    b = 1;
                }
                arrayList2.add(new ᲇᲀᛶᛲ(r9.ᲁᲈᲁᛶ(), ᛸᲁᛴᛵ.ᲇᲈᛷᲈ(r9)));
                break;
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        } else {
            b = 1;
        }
        ᲁᛷᛲᛴ.ᛴᛸᲁᛷ(arrayList2, ᲁᛶᛳᲈ.ᛴᛱᛲᛵ);
        ArrayList arrayList3 = new ArrayList();
        Comparator comparator = ᛶᛴᛵᲁ[c ^ 1];
        int size2 = arrayList2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            ᲇᲀᛶᛲ r7 = (ᲇᲀᛶᛲ) arrayList2.get(i6);
            ᲁᛷᛲᛴ.ᛴᛸᲁᛷ((List) r7.ᛲᛲᛸᲈ, comparator);
            arrayList3.addAll((Collection) r7.ᛲᛲᛸᲈ);
        }
        ᲁᛷᛲᛴ.ᛴᛸᲁᛷ(arrayList3, new ᛸᲁᛱᛸ(ᲈᛵᲇᛶ, b));
        int size3 = 0;
        while (size3 <= ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList3)) {
            List list2 = (List) r2.ᲈᛵᲇᛶ(((ᛵᛲᛸ) arrayList3.get(size3)).ᛴᛱᛲᛵ);
            if (list2 != null) {
                if (((Boolean) r19.ᲁᲈᲁᛶ(arrayList3.get(size3))).booleanValue()) {
                    size3++;
                } else {
                    arrayList3.remove(size3);
                }
                arrayList3.addAll(size3, list2);
                size3 += list2.size();
            } else {
                size3++;
            }
        }
        return arrayList3;
    }
}
