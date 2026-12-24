package yyds;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛴᲈᲈᛸ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛴᲈᲈᛸ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        ᛵᛸᛳᛵ r0;
        ᛲᛴᛲᲇVar = null;
        ᛲᛴᛲᲇ r10 = null;
        ᲈᲁᛴᛱVar = null;
        ᲈᲁᛴᛱ r11 = null;
        ᲁᛴᲀᛲVar = null;
        ᲁᛴᲀᛲ r12 = null;
        ᛸᛲᲈVar = null;
        ᛸᛲᲈ r13 = null;
        ᲇᛷᲈᛸVar = null;
        ᲇᛷᲈᛸ r14 = null;
        ᛵᲈᛱVar = null;
        ᛵᲈᛱ r15 = null;
        ᲀᛳᛲᛱVar = null;
        ᲀᛳᛲᛱ r16 = null;
        ᛳᛸᛶᛶ = null;
        ᛳᛸᛶᛶ r17 = null;
        ᛸᛱᛲᛴ = null;
        ᛸᛱᛲᛴ r18 = null;
        ᲈᲇᛱᛷVar = null;
        ᲈᲇᛱᛷ r19 = null;
        ᲈᲇᛱᛷVar = null;
        ᲈᲇᛱᛷ r110 = null;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                List list = (List) obj;
                Object obj2 = list.get(0);
                int iIntValue = (obj2 != null ? (Integer) obj2 : null).intValue();
                Object obj3 = list.get(1);
                return new ᛴᲁᲇ(ᛶᛱᛱᛸ.ᲇᛲᛲᛳ(iIntValue, (obj3 != null ? (Integer) obj3 : null).intValue()));
            case 1:
                List list2 = (List) obj;
                Object obj4 = list2.get(0);
                int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
                Boolean bool = Boolean.FALSE;
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj4, bool);
                long j = (obj4 != null ? ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj4, Boolean.FALSE) ? new ᲀᛷᛳᲇ(ᲀᛷᛳᲇ.ᲁᲈᲁᛶ) : new ᲀᛷᛳᲇ(ᛴᛸᛳᛶ.ᲈᛵᲇᛶ(((Integer) obj4).intValue())) : null).ᛶᛴᛵᲁ;
                Object obj5 = list2.get(1);
                ᛷᛷᛴ r6 = ᛵᛴᲈᛴ.ᛶᛱᛳᛸ;
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj5, bool);
                long j2 = (obj5 != null ? (ᛳᛵᛸᛲ) r6.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(obj5) : null).ᛶᛴᛵᲁ;
                Object obj6 = list2.get(2);
                return new ᲈᲁᛴᛱ(j, j2, (obj6 != null ? (Float) obj6 : null).floatValue());
            case 2:
                return new ᛳᛱᛸᛷ(((Integer) obj).intValue());
            case 3:
                List list3 = (List) obj;
                Object obj7 = list3.get(0);
                String str = obj7 != null ? (String) obj7 : null;
                Object obj8 = list3.get(1);
                ᲇᛱᛳᛶ r2 = ᛵᛴᲈᛴ.ᛸᛳᛱᛷ;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj8, Boolean.FALSE) && obj8 != null) {
                    r110 = (ᲈᲇᛱᛷ) ((ᲀᛸᲁᛱ) r2.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj8);
                }
                return new ᲇᛷᲈᛸ(str, r110);
            case 4:
                return new ᛴᛸᛸᛷ(((Integer) obj).intValue());
            case 5:
                return new ᛸᛶᛴᛳ(((Integer) obj).intValue());
            case 6:
                List list4 = (List) obj;
                ArrayList arrayList = new ArrayList(list4.size());
                int size = list4.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj9 = list4.get(i2);
                    arrayList.add((ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj9, Boolean.FALSE) || obj9 == null) ? null : (ᛵᛸᛳᛵ) ((ᲀᛸᲁᛱ) ᛵᛴᲈᛴ.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj9));
                }
                return arrayList;
            case 7:
                return new ᲇᛶᛶᛳ(((Integer) obj).intValue());
            case 8:
                return new ᛸᛷᛱᛲ(((Integer) obj).intValue());
            case 9:
                Boolean bool2 = Boolean.FALSE;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, bool2)) {
                    return new ᛲᛲᛳᛸ(ᛲᛲᛳᛸ.ᲇᛲᛲᛳ);
                }
                List list5 = (List) obj;
                Object obj10 = list5.get(0);
                float fFloatValue = (obj10 != null ? (Float) obj10 : null).floatValue();
                Object obj11 = list5.get(1);
                ᛷᛷᛴ r3 = ᛵᛴᲈᛴ.ᲈᛴᛱᲇ;
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj11, bool2);
                return new ᛲᛲᛳᛸ(ᛴᛸᛳᛶ.ᲁᛵᲀᛵ((obj11 != null ? (ᛲᛴᲈᛶ) r3.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(obj11) : null).ᛶᛴᛵᲁ, fFloatValue));
            case 10:
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, 0)) {
                    return new ᛲᛴᲈᛶ(8589934592L);
                }
                return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, 1) ? new ᛲᛴᲈᛶ(4294967296L) : new ᛲᛴᲈᛶ(0L);
            case 11:
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, Boolean.FALSE)) {
                    return new ᛳᛵᛸᛲ(9205357640488583168L);
                }
                List list6 = (List) obj;
                Object obj12 = list6.get(0);
                float fFloatValue2 = (obj12 != null ? (Float) obj12 : null).floatValue();
                Object obj13 = list6.get(1);
                return new ᛳᛵᛸᛲ((((long) Float.floatToRawIntBits(fFloatValue2)) << 32) | (((long) Float.floatToRawIntBits((obj13 != null ? (Float) obj13 : null).floatValue())) & 4294967295L));
            case 12:
                List list7 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list7.size());
                int size2 = list7.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Object obj14 = list7.get(i3);
                    arrayList2.add((ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj14, Boolean.FALSE) || obj14 == null) ? null : (ᛸᛸᛵᛴ) ((ᲀᛸᲁᛱ) ᛵᛴᲈᛴ.ᛳᲈᲁᛲ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj14));
                }
                return new ᲁᛵᛵᲇ(arrayList2);
            case 13:
                String str2 = (String) obj;
                Locale localeForLanguageTag = Locale.forLanguageTag(str2);
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(localeForLanguageTag.toLanguageTag(), "und")) {
                    System.err.println("The language tag " + str2 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new ᛸᛸᛵᛴ(localeForLanguageTag);
            case 14:
                List list8 = (List) obj;
                Object obj15 = list8.get(0);
                String str3 = obj15 != null ? (String) obj15 : null;
                Object obj16 = list8.get(1);
                ᲇᛱᛳᛶ r4 = ᛵᛴᲈᛴ.ᛸᛳᛱᛷ;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj16, Boolean.FALSE) && obj16 != null) {
                    r19 = (ᲈᲇᛱᛷ) ((ᲀᛸᲁᛱ) r4.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj16);
                }
                return new ᛸᛲᲈ(str3, r19);
            case 15:
                List list9 = (List) obj;
                Object obj17 = list9.get(0);
                float f = ᛷᲁ.ᲈᛵᲇᛶ;
                ᛷᛷᛴ r5 = ᛵᛴᲈᛴ.ᲁᛵᛵᛶ;
                Boolean bool3 = Boolean.FALSE;
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj17, bool3);
                float f2 = (obj17 != null ? (ᛷᲁ) r5.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(obj17) : null).ᛶᛴᛵᲁ;
                Object obj18 = list9.get(1);
                ᛷᛷᛴ r7 = ᛵᛴᲈᛴ.ᲇᲀᛴᛸ;
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj18, bool3);
                int i4 = (obj18 != null ? (ᛷᛷᲁᛵ) r7.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(obj18) : null).ᛶᛴᛵᲁ;
                Object obj19 = list9.get(2);
                ᛷᛷᛴ r8 = ᛵᛴᲈᛴ.ᛱᛸᛷᛸ;
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj19, bool3);
                return new ᛷᛵᛱᲀ(f2, i4, (obj19 != null ? (ᲈᲇᛱ) r8.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(obj19) : null).ᛶᛴᛵᲁ);
            case 16:
                float fFloatValue3 = ((Float) obj).floatValue();
                ᛷᲁ.ᛶᛴᛵᲁ(fFloatValue3);
                return new ᛷᲁ(fFloatValue3);
            case 17:
                return new ᛷᛷᲁᛵ(((Integer) obj).intValue());
            case 18:
                List list10 = (List) obj;
                Object obj20 = list10.get(0);
                ᛷᲁᛵᛲ r1 = obj20 != null ? (ᛷᲁᛵᛲ) obj20 : null;
                Object obj21 = list10.get(2);
                int iIntValue2 = (obj21 != null ? (Integer) obj21 : null).intValue();
                Object obj22 = list10.get(3);
                int iIntValue3 = (obj22 != null ? (Integer) obj22 : null).intValue();
                Object obj23 = list10.get(4);
                String str4 = obj23 != null ? (String) obj23 : null;
                switch (r1.ordinal()) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        Object obj24 = list10.get(1);
                        ᲇᛱᛳᛶ r9 = ᛵᛴᲈᛴ.ᛲᛲᛸᲈ;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj24, Boolean.FALSE) && obj24 != null) {
                            r18 = (ᛸᛱᛲᛴ) ((ᲀᛸᲁᛱ) r9.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj24);
                        }
                        r0 = new ᛵᛸᛳᛵ(r18, iIntValue2, iIntValue3, str4);
                        break;
                    case 1:
                        Object obj25 = list10.get(1);
                        ᲇᛱᛳᛶ r20 = ᛵᛴᲈᛴ.ᲁᲈᲁᛶ;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj25, Boolean.FALSE) && obj25 != null) {
                            r17 = (ᛳᛸᛶᛶ) ((ᲀᛸᲁᛱ) r20.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj25);
                        }
                        r0 = new ᛵᛸᛳᛵ(r17, iIntValue2, iIntValue3, str4);
                        break;
                    case 2:
                        Object obj26 = list10.get(1);
                        ᲇᛱᛳᛶ r21 = ᛵᛴᲈᛴ.ᲇᛲᛲᛳ;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj26, Boolean.FALSE) && obj26 != null) {
                            r16 = (ᲀᛳᛲᛱ) ((ᲀᛸᲁᛱ) r21.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj26);
                        }
                        r0 = new ᛵᛸᛳᛵ(r16, iIntValue2, iIntValue3, str4);
                        break;
                    case 3:
                        Object obj27 = list10.get(1);
                        ᲇᛱᛳᛶ r22 = ᛵᛴᲈᛴ.ᛸᛲᛵᲁ;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj27, Boolean.FALSE) && obj27 != null) {
                            r15 = (ᛵᲈᛱ) ((ᲀᛸᲁᛱ) r22.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj27);
                        }
                        r0 = new ᛵᛸᛳᛵ(r15, iIntValue2, iIntValue3, str4);
                        break;
                    case 4:
                        Object obj28 = list10.get(1);
                        ᲇᛱᛳᛶ r23 = ᛵᛴᲈᛴ.ᲇᛸᛵᛶ;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj28, Boolean.FALSE) && obj28 != null) {
                            r14 = (ᲇᛷᲈᛸ) ((ᲀᛸᲁᛱ) r23.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj28);
                        }
                        r0 = new ᛵᛸᛳᛵ(r14, iIntValue2, iIntValue3, str4);
                        break;
                    case 5:
                        Object obj29 = list10.get(1);
                        ᲇᛱᛳᛶ r24 = ᛵᛴᲈᛴ.ᛴᛱᛲᛵ;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj29, Boolean.FALSE) && obj29 != null) {
                            r13 = (ᛸᛲᲈ) ((ᲀᛸᲁᛱ) r24.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj29);
                        }
                        r0 = new ᛵᛸᛳᛵ(r13, iIntValue2, iIntValue3, str4);
                        break;
                    case 6:
                        Object obj30 = list10.get(1);
                        r0 = new ᛵᛸᛳᛵ(new ᛵᛷᛴᲇ(obj30 != null ? (String) obj30 : null), iIntValue2, iIntValue3, str4);
                        break;
                    default:
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return null;
                }
                return r0;
            case 19:
                return new ᲈᲇᛱ(((Integer) obj).intValue());
            case 20:
                return new ᲀᛳᛲᛱ(obj != null ? (String) obj : null);
            case 21:
                return new ᛵᲈᛱ(obj != null ? (String) obj : null);
            case 22:
                List list11 = (List) obj;
                Object obj31 = list11.get(0);
                ᛷᛷᛴ r25 = ᛵᛴᲈᛴ.ᛵᛷᛶ;
                Boolean bool4 = Boolean.FALSE;
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj31, bool4);
                int i5 = (obj31 != null ? (ᛳᛱᛸᛷ) r25.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(obj31) : null).ᛶᛴᛵᲁ;
                Object obj32 = list11.get(1);
                ᛷᛷᛴ r26 = ᛵᛴᲈᛴ.ᛸᛳᛶᲁ;
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj32, bool4);
                int i6 = (obj32 != null ? (ᛴᛸᛸᛷ) r26.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(obj32) : null).ᛶᛴᛵᲁ;
                Object obj33 = list11.get(2);
                ᛲᛴᲈᛶ[] r27 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ;
                ᛷᛷᛴ r28 = ᛵᛴᲈᛴ.ᛸᛴᲈᛳ;
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj33, bool4);
                long j3 = (obj33 != null ? (ᛲᛲᛳᛸ) r28.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(obj33) : null).ᛶᛴᛵᲁ;
                Object obj34 = list11.get(3);
                ᲀᛴᛱᲈ r29 = ᲀᛴᛱᲈ.ᲇᛲᛲᛳ;
                ᲀᛴᛱᲈ r111 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj34, bool4) || obj34 == null) ? null : (ᲀᛴᛱᲈ) ((ᲀᛸᲁᛱ) ᛵᛴᲈᛴ.ᲁᲈᛳᛸ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj34);
                Object obj35 = list11.get(4);
                ᛱᛴᛲᛷ r112 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj35, bool4) || obj35 == null) ? null : (ᛱᛴᛲᛷ) ((ᲀᛸᲁᛱ) ᛵᛳᲁᲈ.ᛶᛲᲁᲀ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj35);
                Object obj36 = list11.get(5);
                ᛷᛵᛱᲀ r30 = ᛷᛵᛱᲀ.ᛸᛲᛵᲁ;
                ᛷᛵᛱᲀ r113 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj36, bool4) || obj36 == null) ? null : (ᛷᛵᛱᲀ) ((ᲀᛸᲁᛱ) ᛵᛴᲈᛴ.ᛲᲀᛳᛶ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj36);
                Object obj37 = list11.get(6);
                int i7 = ((ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj37, bool4) || obj37 == null) ? null : (ᲀᲀᛸᛶ) ((ᲀᛸᲁᛱ) ᛵᛳᲁᲈ.ᛲᛴᲁᛷ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj37)).ᛶᛴᛵᲁ;
                Object obj38 = list11.get(7);
                ᛷᛷᛴ r31 = ᛵᛴᲈᛴ.ᲁᛵᲀᛵ;
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj38, bool4);
                int i8 = (obj38 != null ? (ᛸᛶᛴᛳ) r31.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(obj38) : null).ᛶᛴᛵᲁ;
                Object obj39 = list11.get(8);
                ᲇᛱᛳᛶ r32 = ᛵᛳᲁᲈ.ᲇᲈᛱᛵ;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj39, bool4) && obj39 != null) {
                    r12 = (ᲁᛴᲀᛲ) ((ᲀᛸᲁᛱ) r32.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj39);
                }
                return new ᛸᛱᛲᛴ(i5, i6, j3, r111, r112, r113, i7, i8, r12);
            case 23:
                List list12 = (List) obj;
                Object obj40 = list12.get(0);
                int i9 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
                Boolean bool5 = Boolean.FALSE;
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj40, bool5);
                long j4 = (obj40 != null ? ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj40, Boolean.FALSE) ? new ᲀᛷᛳᲇ(ᲀᛷᛳᲇ.ᲁᲈᲁᛶ) : new ᲀᛷᛳᲇ(ᛴᛸᛳᛶ.ᲈᛵᲇᛶ(((Integer) obj40).intValue())) : null).ᛶᛴᛵᲁ;
                Object obj41 = list12.get(1);
                ᛲᛴᲈᛶ[] r33 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ;
                ᲀᛸᲁᛱ r34 = ᛵᛴᲈᛴ.ᛸᛴᲈᛳ.ᛲᛲᛸᲈ;
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj41, bool5);
                long j5 = (obj41 != null ? (ᛲᛲᛳᛸ) r34.ᲁᲈᲁᛶ(obj41) : null).ᛶᛴᛵᲁ;
                Object obj42 = list12.get(2);
                ᛷᛲᲀᛸ r35 = ᛷᛲᲀᛸ.ᛲᛲᛸᲈ;
                ᛷᛲᲀᛸ r114 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj42, bool5) || obj42 == null) ? null : (ᛷᛲᲀᛸ) ((ᲀᛸᲁᛱ) ᛵᛴᲈᛴ.ᛶᛲᲁᲀ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj42);
                Object obj43 = list12.get(3);
                ᲇᛶᛶᛳ r115 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj43, bool5) || obj43 == null) ? null : (ᲇᛶᛶᛳ) ((ᲀᛸᲁᛱ) ᛵᛴᲈᛴ.ᲈᛶᛱᛳ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj43);
                Object obj44 = list12.get(4);
                ᛸᛷᛱᛲ r116 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj44, bool5) || obj44 == null) ? null : (ᛸᛷᛱᛲ) ((ᲀᛸᲁᛱ) ᛵᛴᲈᛴ.ᛵᲇᛴᲇ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj44);
                Object obj45 = list12.get(6);
                String str5 = obj45 != null ? (String) obj45 : null;
                Object obj46 = list12.get(7);
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj46, bool5);
                long j6 = (obj46 != null ? (ᛲᛲᛳᛸ) r34.ᲁᲈᲁᛶ(obj46) : null).ᛶᛴᛵᲁ;
                Object obj47 = list12.get(8);
                ᛱᲇᲇᲁ r210 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj47, bool5) || obj47 == null) ? null : (ᛱᲇᲇᲁ) ((ᲀᛸᲁᛱ) ᛵᛴᲈᛴ.ᲁᛱᲇᛳ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj47);
                Object obj48 = list12.get(9);
                ᲁᛳᛱ r211 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj48, bool5) || obj48 == null) ? null : (ᲁᛳᛱ) ((ᲀᛸᲁᛱ) ᛵᛴᲈᛴ.ᛷᲈᛸᲀ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj48);
                Object obj49 = list12.get(10);
                ᲁᛵᛵᲇ r36 = ᲁᛵᛵᲇ.ᲁᲈᲁᛶ;
                ᲁᛵᛵᲇ r212 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj49, bool5) || obj49 == null) ? null : (ᲁᛵᛵᲇ) ((ᲀᛸᲁᛱ) ᛵᛴᲈᛴ.ᲇᲈᛷᲈ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj49);
                Object obj50 = list12.get(11);
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj50, bool5);
                long j7 = (obj50 != null ? ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj50, Boolean.FALSE) ? new ᲀᛷᛳᲇ(ᲀᛷᛳᲇ.ᲁᲈᲁᛶ) : new ᲀᛷᛳᲇ(ᛴᛸᛳᛶ.ᲈᛵᲇᛶ(((Integer) obj50).intValue())) : null).ᛶᛴᛵᲁ;
                Object obj51 = list12.get(12);
                ᛳᛲᛶᲈ r213 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj51, bool5) || obj51 == null) ? null : (ᛳᛲᛶᲈ) ((ᲀᛸᲁᛱ) ᛵᛴᲈᛴ.ᲀᛵᛵᲁ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj51);
                Object obj52 = list12.get(13);
                ᲈᲁᛴᛱ r37 = ᲈᲁᛴᛱ.ᛸᛲᛵᲁ;
                ᲇᛱᛳᛶ r38 = ᛵᛴᲈᛴ.ᛲᛴᲁᛷ;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj52, bool5) && obj52 != null) {
                    r11 = (ᲈᲁᛴᛱ) ((ᲀᛸᲁᛱ) r38.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj52);
                }
                return new ᛳᛸᛶᛶ(j4, j5, r114, r115, r116, (ᛸᛵᛶᛳ) null, str5, j6, r210, r211, r212, j7, r213, r11, 49184);
            case 24:
                List list13 = (List) obj;
                Object obj53 = list13.get(0);
                boolean zBooleanValue = (obj53 != null ? (Boolean) obj53 : null).booleanValue();
                Object obj54 = list13.get(1);
                ᲇᛱᛳᛶ r39 = ᛵᛳᲁᲈ.ᲁᛱᲇᛳ;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj54, Boolean.FALSE) && obj54 != null) {
                    r10 = (ᛲᛴᛲᲇ) ((ᲀᛸᲁᛱ) r39.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj54);
                }
                return new ᛱᛴᛲᛷ(r10.ᛶᛴᛵᲁ, zBooleanValue);
            case 25:
                return new ᛲᛴᛲᲇ(((Integer) obj).intValue());
            case 26:
                return new ᲀᲀᛸᛶ(((Integer) obj).intValue());
            case 27:
                List list14 = (List) obj;
                Object obj55 = list14.get(0);
                int i10 = ((ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj55, Boolean.FALSE) || obj55 == null) ? null : (ᲇᛴᛶᛸ) ((ᲀᛸᲁᛱ) ᛵᛳᲁᲈ.ᛵᛷᛶ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj55)).ᛶᛴᛵᲁ;
                Object obj56 = list14.get(1);
                return new ᲁᛴᲀᛲ(i10, (obj56 != null ? (Boolean) obj56 : null).booleanValue());
            case 28:
                return new ᲇᛴᛶᛸ(((Integer) obj).intValue());
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-688286233792512L);
                return Boolean.valueOf(((WeakReference) obj).get() == null);
        }
    }
}
