package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲁᛲᛶ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲁᛲᛶ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        ᛷᲁᛵᛲ r3;
        Object obj3;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲀᲁᛷᛳ r0 = (ᲀᲁᛷᛳ) obj;
                ᲀᛴᛱᲈ r1 = (ᲀᛴᛱᲈ) obj2;
                ᛲᛲᛳᛸ r4 = new ᛲᛲᛳᛸ(r1.ᛶᛴᛵᲁ);
                ᛷᛷᛴ r2 = ᛵᛴᲈᛴ.ᛸᛴᲈᛳ;
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r4, r2, r0), ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᛲᛲᛳᛸ(r1.ᲈᛵᲇᛶ), r2, r0));
            case 1:
                return Integer.valueOf(((ᛷᛲᲀᛸ) obj2).ᛴᛱᛲᛵ);
            case 2:
                ᲇᛷᲈᛸ r5 = (ᲇᛷᲈᛸ) obj2;
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(r5.ᛶᛴᛵᲁ, ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r5.ᲈᛵᲇᛶ, ᛵᛴᲈᛴ.ᛸᛳᛱᛷ, (ᲀᲁᛷᛳ) obj));
            case 3:
                return Float.valueOf(((ᛱᲇᲇᲁ) obj2).ᛶᛴᛵᲁ);
            case 4:
                ᲀᲁᛷᛳ r6 = (ᲀᲁᛷᛳ) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(ᛵᛴᲈᛴ.ᛶᛴᛵᲁ((ᛵᛸᛳᛵ) list.get(i), ᛵᛴᲈᛴ.ᲈᛵᲇᛶ, r6));
                }
                return arrayList;
            case 5:
                ᛴᲁᲇ r7 = (ᛴᲁᲇ) obj2;
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(Integer.valueOf((int) (r7.ᛶᛴᛵᲁ >> 32)), Integer.valueOf((int) (r7.ᛶᛴᛵᲁ & 4294967295L)));
            case 6:
                ᲀᲁᛷᛳ r8 = (ᲀᲁᛷᛳ) obj;
                ᲈᲁᛴᛱ r9 = (ᲈᲁᛴᛱ) obj2;
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᲀᛷᛳᲇ(r9.ᛶᛴᛵᲁ), ᛵᛴᲈᛴ.ᲇᲈᛱᛵ, r8), ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᛳᛵᛸᛲ(r9.ᲈᛵᲇᛶ), ᛵᛴᲈᛴ.ᛶᛱᛳᛸ, r8), Float.valueOf(r9.ᲇᛲᛲᛳ));
            case 7:
                return Integer.valueOf(((ᛳᛱᛸᛷ) obj2).ᛶᛴᛵᲁ);
            case 8:
                return Integer.valueOf(((ᛴᛸᛸᛷ) obj2).ᛶᛴᛵᲁ);
            case 9:
                return Integer.valueOf(((ᛸᛶᛴᛳ) obj2).ᛶᛴᛵᲁ);
            case 10:
                return Integer.valueOf(((ᲇᛶᛶᛳ) obj2).ᛶᛴᛵᲁ);
            case 11:
                return Integer.valueOf(((ᛸᛷᛱᛲ) obj2).ᛶᛴᛵᲁ);
            case 12:
                ᛲᛲᛳᛸ r10 = (ᛲᛲᛳᛸ) obj2;
                return r10 != null ? ᛲᛲᛳᛸ.ᛶᛴᛵᲁ(r10.ᛶᛴᛵᲁ, ᛲᛲᛳᛸ.ᲇᛲᛲᛳ) : false ? Boolean.FALSE : ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(Float.valueOf(ᛲᛲᛳᛸ.ᲇᛲᛲᛳ(r10.ᛶᛴᛵᲁ)), ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᛲᛴᲈᛶ(ᛲᛲᛳᛸ.ᲈᛵᲇᛶ(r10.ᛶᛴᛵᲁ)), ᛵᛴᲈᛴ.ᲈᛴᛱᲇ, (ᲀᲁᛷᛳ) obj));
            case 13:
                ᛸᛲᲈ r11 = (ᛸᛲᲈ) obj2;
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(r11.ᛶᛴᛵᲁ, ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r11.ᲈᛵᲇᛶ, ᛵᛴᲈᛴ.ᛸᛳᛱᛷ, (ᲀᲁᛷᛳ) obj));
            case 14:
                long j = ((ᛲᛴᲈᛶ) obj2).ᛶᛴᛵᲁ;
                if (ᛲᛴᲈᛶ.ᛶᛴᛵᲁ(j, 8589934592L)) {
                    return 0;
                }
                if (ᛲᛴᲈᛶ.ᛶᛴᛵᲁ(j, 4294967296L)) {
                    return 1;
                }
                return Boolean.FALSE;
            case 15:
                ᛳᛵᛸᛲ r12 = (ᛳᛵᛸᛲ) obj2;
                return r12 != null ? ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(r12.ᛶᛴᛵᲁ, 9205357640488583168L) : false ? Boolean.FALSE : ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(Float.valueOf(Float.intBitsToFloat((int) (r12.ᛶᛴᛵᲁ >> 32))), Float.valueOf(Float.intBitsToFloat((int) (r12.ᛶᛴᛵᲁ & 4294967295L))));
            case 16:
                ᲀᲁᛷᛳ r13 = (ᲀᲁᛷᛳ) obj;
                ᛵᛸᛳᛵ r14 = (ᛵᛸᛳᛵ) obj2;
                Object obj4 = r14.ᛶᛴᛵᲁ;
                if (obj4 instanceof ᛸᛱᛲᛴ) {
                    r3 = ᛷᲁᛵᛲ.ᛴᛱᛲᛵ;
                } else if (obj4 instanceof ᛳᛸᛶᛶ) {
                    r3 = ᛷᲁᛵᛲ.ᛲᛲᛸᲈ;
                } else if (obj4 instanceof ᲀᛳᛲᛱ) {
                    r3 = ᛷᲁᛵᛲ.ᲁᲈᲁᛶ;
                } else if (obj4 instanceof ᛵᲈᛱ) {
                    r3 = ᛷᲁᛵᛲ.ᛸᛳᛱᛷ;
                } else if (obj4 instanceof ᲇᛷᲈᛸ) {
                    r3 = ᛷᲁᛵᛲ.ᲀᛵᛵᲁ;
                } else if (obj4 instanceof ᛸᛲᲈ) {
                    r3 = ᛷᲁᛵᛲ.ᛷᲈᛸᲀ;
                } else {
                    if (!(obj4 instanceof ᛵᛷᛴᲇ)) {
                        throw new UnsupportedOperationException();
                    }
                    r3 = ᛷᲁᛵᛲ.ᲁᲈᛳᛸ;
                }
                switch (r3.ordinal()) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        obj3 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ((ᛸᛱᛲᛴ) obj4, ᛵᛴᲈᛴ.ᛲᛲᛸᲈ, r13);
                        break;
                    case 1:
                        obj3 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ((ᛳᛸᛶᛶ) obj4, ᛵᛴᲈᛴ.ᲁᲈᲁᛶ, r13);
                        break;
                    case 2:
                        obj3 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ((ᲀᛳᛲᛱ) obj4, ᛵᛴᲈᛴ.ᲇᛲᛲᛳ, r13);
                        break;
                    case 3:
                        obj3 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ((ᛵᲈᛱ) obj4, ᛵᛴᲈᛴ.ᛸᛲᛵᲁ, r13);
                        break;
                    case 4:
                        obj3 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ((ᲇᛷᲈᛸ) obj4, ᛵᛴᲈᛴ.ᲇᛸᛵᛶ, r13);
                        break;
                    case 5:
                        obj3 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ((ᛸᛲᲈ) obj4, ᛵᛴᲈᛴ.ᛴᛱᛲᛵ, r13);
                        break;
                    case 6:
                        obj3 = ((ᛵᛷᛴᲇ) obj4).ᛶᛴᛵᲁ;
                        break;
                    default:
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return null;
                }
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(r3, obj3, Integer.valueOf(r14.ᲈᛵᲇᛶ), Integer.valueOf(r14.ᲇᛲᛲᛳ), r14.ᛸᛲᛵᲁ);
            case 17:
                ᲀᲁᛷᛳ r15 = (ᲀᲁᛷᛳ) obj;
                List list2 = ((ᲁᛵᛵᲇ) obj2).ᛴᛱᛲᛵ;
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    arrayList2.add(ᛵᛴᲈᛴ.ᛶᛴᛵᲁ((ᛸᛸᛵᛴ) list2.get(i2), ᛵᛴᲈᛴ.ᛳᲈᲁᛲ, r15));
                }
                return arrayList2;
            case 18:
                return ((ᛸᛸᛵᛴ) obj2).ᛶᛴᛵᲁ.toLanguageTag();
            case 19:
                ᲀᲁᛷᛳ r16 = (ᲀᲁᛷᛳ) obj;
                ᛷᛵᛱᲀ r17 = (ᛷᛵᛱᲀ) obj2;
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᛷᲁ(r17.ᛶᛴᛵᲁ), ᛵᛴᲈᛴ.ᲁᛵᛵᛶ, r16), ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᛷᛷᲁᛵ(r17.ᲈᛵᲇᛶ), ᛵᛴᲈᛴ.ᲇᲀᛴᛸ, r16), ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᲈᲇᛱ(r17.ᲇᛲᛲᛳ), ᛵᛴᲈᛴ.ᛱᛸᛷᛸ, r16));
            case 20:
                return Float.valueOf(((ᛷᲁ) obj2).ᛶᛴᛵᲁ);
            case 21:
                return Integer.valueOf(((ᛷᛷᲁᛵ) obj2).ᛶᛴᛵᲁ);
            case 22:
                return Integer.valueOf(((ᲈᲇᛱ) obj2).ᛶᛴᛵᲁ);
            case 23:
                return ((ᲀᛳᛲᛱ) obj2).ᛶᛴᛵᲁ;
            case 24:
                ᲀᲁᛷᛳ r18 = (ᲀᲁᛷᛳ) obj;
                ᛸᛱᛲᛴ r19 = (ᛸᛱᛲᛴ) obj2;
                Object obj5 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᛳᛱᛸᛷ(r19.ᛶᛴᛵᲁ), ᛵᛴᲈᛴ.ᛵᛷᛶ, r18);
                Object obj6 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᛴᛸᛸᛷ(r19.ᲈᛵᲇᛶ), ᛵᛴᲈᛴ.ᛸᛳᛶᲁ, r18);
                Object obj7 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᛲᛲᛳᛸ(r19.ᲇᛲᛲᛳ), ᛵᛴᲈᛴ.ᛸᛴᲈᛳ, r18);
                ᲀᛴᛱᲈ r20 = r19.ᛸᛲᛵᲁ;
                ᲀᛴᛱᲈ r21 = ᲀᛴᛱᲈ.ᲇᛲᛲᛳ;
                Object obj8 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r20, ᛵᛴᲈᛴ.ᲁᲈᛳᛸ, r18);
                Object obj9 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r19.ᲇᛸᛵᛶ, ᛵᛳᲁᲈ.ᛶᛲᲁᲀ, r18);
                ᛷᛵᛱᲀ r22 = r19.ᛴᛱᛲᛵ;
                ᛷᛵᛱᲀ r23 = ᛷᛵᛱᲀ.ᛸᛲᛵᲁ;
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(obj5, obj6, obj7, obj8, obj9, ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r22, ᛵᛴᲈᛴ.ᛲᲀᛳᛶ, r18), ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᲀᲀᛸᛶ(r19.ᛲᛲᛸᲈ), ᛵᛳᲁᲈ.ᛲᛴᲁᛷ, r18), ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᛸᛶᛴᛳ(r19.ᲁᲈᲁᛶ), ᛵᛴᲈᛴ.ᲁᛵᲀᛵ, r18), ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r19.ᛸᛳᛱᛷ, ᛵᛳᲁᲈ.ᲇᲈᛱᛵ, r18));
            case 25:
                return ((ᛵᲈᛱ) obj2).ᛶᛴᛵᲁ;
            case 26:
                ᲀᲁᛷᛳ r24 = (ᲀᲁᛷᛳ) obj;
                ᛳᛸᛶᛶ r25 = (ᛳᛸᛶᛶ) obj2;
                ᲀᛷᛳᲇ r26 = new ᲀᛷᛳᲇ(r25.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ());
                ᛷᛷᛴ r27 = ᛵᛴᲈᛴ.ᲇᲈᛱᛵ;
                Object obj10 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r26, r27, r24);
                ᛲᛲᛳᛸ r28 = new ᛲᛲᛳᛸ(r25.ᲈᛵᲇᛶ);
                ᛷᛷᛴ r29 = ᛵᛴᲈᛴ.ᛸᛴᲈᛳ;
                Object obj11 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r28, r29, r24);
                ᛷᛲᲀᛸ r30 = r25.ᲇᛲᛲᛳ;
                ᛷᛲᲀᛸ r31 = ᛷᛲᲀᛸ.ᛲᛲᛸᲈ;
                Object obj12 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r30, ᛵᛴᲈᛴ.ᛶᛲᲁᲀ, r24);
                Object obj13 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r25.ᛸᛲᛵᲁ, ᛵᛴᲈᛴ.ᲈᛶᛱᛳ, r24);
                Object obj14 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r25.ᲇᛸᛵᛶ, ᛵᛴᲈᛴ.ᛵᲇᛴᲇ, r24);
                String str = r25.ᛲᛲᛸᲈ;
                Object obj15 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᛲᛲᛳᛸ(r25.ᲁᲈᲁᛶ), r29, r24);
                Object obj16 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r25.ᛸᛳᛱᛷ, ᛵᛴᲈᛴ.ᲁᛱᲇᛳ, r24);
                Object obj17 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r25.ᲀᛵᛵᲁ, ᛵᛴᲈᛴ.ᛷᲈᛸᲀ, r24);
                ᲁᛵᛵᲇ r32 = r25.ᛷᲈᛸᲀ;
                ᲁᛵᛵᲇ r33 = ᲁᛵᛵᲇ.ᲁᲈᲁᛶ;
                Object obj18 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r32, ᛵᛴᲈᛴ.ᲇᲈᛷᲈ, r24);
                Object obj19 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᲀᛷᛳᲇ(r25.ᲁᲈᛳᛸ), r27, r24);
                Object obj20 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r25.ᛶᛲᲁᲀ, ᛵᛴᲈᛴ.ᲀᛵᛵᲁ, r24);
                ᲈᲁᛴᛱ r34 = r25.ᲁᛱᲇᛳ;
                ᲈᲁᛴᛱ r35 = ᲈᲁᛴᛱ.ᛸᛲᛵᲁ;
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(obj10, obj11, obj12, obj13, obj14, -1, str, obj15, obj16, obj17, obj18, obj19, obj20, ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r34, ᛵᛴᲈᛴ.ᛲᛴᲁᛷ, r24));
            case 27:
                ᲀᲁᛷᛳ r36 = (ᲀᲁᛷᛳ) obj;
                ᲈᲇᛱᛷ r37 = (ᲈᲇᛱᛷ) obj2;
                ᛳᛸᛶᛶ r38 = r37.ᛶᛴᛵᲁ;
                ᲇᛱᛳᛶ r39 = ᛵᛴᲈᛴ.ᲁᲈᲁᛶ;
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r38, r39, r36), ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r37.ᲈᛵᲇᛶ, r39, r36), ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r37.ᲇᛲᛲᛳ, r39, r36), ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r37.ᛸᛲᛵᲁ, r39, r36));
            case 28:
                ᛱᛴᛲᛷ r40 = (ᛱᛴᛲᛷ) obj2;
                Boolean boolValueOf = Boolean.valueOf(r40.ᛶᛴᛵᲁ);
                ᲇᛱᛳᛶ r41 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ;
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(boolValueOf, ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᛲᛴᛲᲇ(r40.ᲈᛵᲇᛶ), ᛵᛳᲁᲈ.ᲁᛱᲇᛳ, (ᲀᲁᛷᛳ) obj));
            default:
                return Integer.valueOf(((ᛲᛴᛲᲇ) obj2).ᛶᛴᛵᲁ);
        }
    }
}
