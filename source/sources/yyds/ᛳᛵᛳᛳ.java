package yyds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛳᛵᛳᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ LinkedHashSet ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ String ᲁᲈᲁᛶ;

    public /* synthetic */ ᛳᛵᛳᛳ(LinkedHashSet linkedHashSet, String str, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = linkedHashSet;
        this.ᲁᲈᲁᛶ = str;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0265  */
    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        String str;
        Object obj2;
        int i = 0;
        byte b = 2;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                LinkedHashSet linkedHashSet = this.ᛲᛲᛸᲈ;
                String str2 = this.ᲁᲈᲁᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853590935080960L);
                ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                String str3 = ᛵᛸᛶᛳ.ᲈᛴᛱᲇ(obj);
                if (str3 == null) {
                    str = null;
                } else {
                    Object obj3 = ᛵᛸᛶᛳ.ᲇᛵᲀᛷ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838206362226688L));
                    String string = obj3 != null ? obj3.toString() : null;
                    if (string == null) {
                        string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838223542095872L);
                    }
                    String str4 = ᛵᛸᛶᛳ.ᛶᛱᛳᛸ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838227837063168L));
                    if (str4 == null) {
                        str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838270786736128L);
                    }
                    String str5 = ᛵᛸᛶᛳ.ᛶᛱᛳᛸ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838275081703424L));
                    if (str5 == null) {
                        str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838322326343680L);
                    }
                    str = str3 + '|' + string + '|' + str4 + '|' + str5;
                }
                if (str != null) {
                    linkedHashSet.add(str);
                    LinkedHashMap linkedHashMap = ᛵᛸᛶᛳ.ᲇᛲᛲᛳ;
                    ᛳᛵᛳ r4 = (ᛳᛵᛳ) linkedHashMap.get(str);
                    if (r4 != null) {
                        return r4;
                    }
                    ᛳᛵᛳ r0 = ᛵᛸᛶᛳ.ᛸᛲᛵᲁ(obj, str2);
                    if (r0 != null) {
                        linkedHashMap.put(str, r0);
                        return r0;
                    }
                }
                return null;
            case 1:
                ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                LinkedHashSet linkedHashSet2 = this.ᛲᛲᛸᲈ;
                String str6 = this.ᲁᲈᲁᛶ;
                ᲀᛶᲀᛶ r1 = (ᲀᛶᲀᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1044562360930304L);
                Object obj4 = r1.ᲇᛲᛲᛳ;
                List list = obj4 instanceof List ? (List) obj4 : null;
                if (list != null) {
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    List list2 = ᛷᛶᲈᛳ.ᛵᛵᛴ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1044631080407040L)}, 6);
                    ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1044639670341632L);
                        String string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(lowerCase).toString();
                        if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(string2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1044712684785664L), false)) {
                            string2 = (String) ᛷᛶᲈᛳ.ᛵᛵᛴ(string2, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1044721274720256L)}, 6).get(1);
                        }
                        arrayList.add(string2);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : arrayList) {
                        String str7 = (String) obj5;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str7, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1044729864654848L)) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str7, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1044764224393216L)) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str7, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1044785699229696L))) {
                            arrayList2.add(obj5);
                        }
                    }
                    if (!arrayList2.isEmpty() && !list.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj6 : list) {
                            ᛴᛴᲁᛷ r8 = ᛴᛴᲁᛷ.ᛲᛲᛸᲈ;
                            String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1044820058968064L);
                            r8.getClass();
                            Object obj7 = ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj6, str8);
                            if (obj7 != null) {
                                int i2 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛱᛱᛷᛲ r10 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj7).ᛳᲈᲁᛲ();
                                r10.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1045090641907712L);
                                ᛴᛳᲁᛳ r11 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r10.ᛶᛴᛵᲁ());
                                Object obj8 = r11 != null ? r11.ᛵᛸᛵᛴ(new Object[0]) : null;
                                String lowerCase2 = String.valueOf(obj8).toLowerCase(Locale.ROOT);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1045103526809600L);
                                if (!arrayList2.contains(lowerCase2)) {
                                    arrayList3.add(obj6);
                                }
                                String strValueOf = String.valueOf(obj8);
                                ᛴᲁᲀᛱ r12 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                                String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1045176541253632L);
                                r12.getClass();
                                String str10 = ᛴᲁᲀᛱ.ᛸᛳᛶᲁ(obj8, str9);
                                if (str10 == null) {
                                    str10 = strValueOf;
                                }
                                ᲈᛵᛵᲇ.ᛳᛶᲇᛵ.add(new ᛵᲈᛲᲀ(strValueOf, str10));
                                String name = obj7.getClass().getName();
                                if (!linkedHashSet2.contains(name)) {
                                    String strIntern = name.intern();
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1045206606024704L);
                                    synchronized (strIntern) {
                                        if (!linkedHashSet2.contains(name)) {
                                            if (!ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1045258145632256L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1045563088310272L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1045880915890176L)).contains(name)) {
                                                ᛱᛱᛷᛲ r9 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj7).ᛳᲈᲁᛲ();
                                                r9.ᲈᛵᲇᛶ = str6;
                                                r9.ᛸᛲᛵᲁ();
                                                r8.ᛸᛳᛶᲁ((ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r9.ᛶᛴᛵᲁ()), new ᛳᲁᛷᲁ(strValueOf, str10, (byte) 2));
                                            }
                                            linkedHashSet2.add(name);
                                        }
                                    }
                                }
                            }
                        }
                        r1.ᲇᛲᛲᛳ = arrayList3;
                    }
                }
                return r2;
            case 2:
                ᛲᛱᛴᲀ r3 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                LinkedHashSet linkedHashSet3 = this.ᛲᛲᛸᲈ;
                String str11 = this.ᲁᲈᲁᛶ;
                ᲀᛶᲀᛶ r5 = (ᲀᛶᲀᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1046267462946816L);
                Object obj9 = r5.ᲇᛲᛲᛳ;
                if (obj9 != null && (obj9 instanceof Set)) {
                    ᲈᛵᛵᲇ.ᛳᛶᲇᛵ.clear();
                    Object obj10 = r5.ᲇᛲᛲᛳ;
                    Set set = obj10 instanceof Set ? (Set) obj10 : null;
                    if (set != null) {
                        Set set2 = set;
                        for (Object obj11 : set2) {
                            int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛱᛱᛷᛲ r14 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj11).ᛳᲈᲁᛲ();
                            r14.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1046319002554368L);
                            ᛴᛳᲁᛳ r15 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r14.ᛶᛴᛵᲁ());
                            Object obj12 = r15 != null ? r15.ᛵᛸᛵᛴ(new Object[i]) : null;
                            String strValueOf2 = String.valueOf(obj12);
                            ᛴᲁᲀᛱ r16 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                            String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1046331887456256L);
                            r16.getClass();
                            String str13 = ᛴᲁᲀᛱ.ᛸᛳᛶᲁ(obj12, str12);
                            if (str13 == null) {
                                str13 = strValueOf2;
                            }
                            ᲈᛵᛵᲇ.ᛳᛶᲇᛵ.add(new ᛵᲈᛲᲀ(strValueOf2, str13));
                            String name2 = obj11.getClass().getName();
                            if (!linkedHashSet3.contains(name2)) {
                                String strIntern2 = name2.intern();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1046361952227328L);
                                synchronized (strIntern2) {
                                    if (!linkedHashSet3.contains(name2)) {
                                        if (!ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1046413491834880L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1046718434512896L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1047036262092800L)).contains(name2)) {
                                            ᛴᛴᲁᛷ r6 = ᛴᛴᲁᛷ.ᛲᛲᛸᲈ;
                                            ᛱᛱᛷᛲ r7 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj11).ᛳᲈᲁᛲ();
                                            r7.ᲈᛵᲇᛶ = str11;
                                            r7.ᛸᛲᛵᲁ();
                                            r6.ᛸᛳᛶᲁ((ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r7.ᛶᛴᛵᲁ()), new ᛳᲁᛷᲁ(strValueOf2, str13, (byte) 3));
                                        }
                                        linkedHashSet3.add(name2);
                                    }
                                }
                            }
                            i = 0;
                        }
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        List list3 = ᛷᛶᲈᛳ.ᛵᛵᛴ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1047354089672704L)}, 6);
                        ArrayList arrayList4 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list3, 10));
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            String lowerCase3 = ((String) it2.next()).toLowerCase(Locale.ROOT);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1047362679607296L);
                            String string3 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(lowerCase3).toString();
                            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(string3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1047435694051328L), false)) {
                                string3 = (String) ᛷᛶᲈᛳ.ᛵᛵᛴ(string3, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1047444283985920L)}, 6).get(1);
                            }
                            arrayList4.add(string3);
                        }
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj13 : arrayList4) {
                            String str14 = (String) obj13;
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1047452873920512L)) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1047487233658880L)) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1047508708495360L))) {
                                arrayList5.add(obj13);
                            }
                        }
                        if (!arrayList5.isEmpty() && !set.isEmpty()) {
                            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                            for (Object obj14 : set2) {
                                String str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1047543068233728L);
                                Object[] objArr = new Object[0];
                                if (obj14 != null) {
                                    try {
                                        int i4 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r13 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj14);
                                        ((ᛷᛵᲁᛶ) r13.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r17 = r13.ᛳᲈᲁᛲ();
                                        r17.ᛸᛲᛵᲁ();
                                        r17.ᲈᛵᲇᛶ = str15;
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                                        ᛴᛳᲁᛳ r18 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r17.ᛶᛴᛵᲁ());
                                        if (r18 != null) {
                                            obj2 = r18.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                                        } else {
                                            obj2 = null;
                                        }
                                    } catch (Exception e) {
                                        String str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1047555953135616L);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str16, e);
                                    }
                                } else {
                                    obj2 = null;
                                }
                                if (obj2 == null) {
                                    obj2 = null;
                                }
                                String lowerCase4 = String.valueOf(obj2).toLowerCase(Locale.ROOT);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1047628967579648L);
                                if (!arrayList5.contains(lowerCase4)) {
                                    linkedHashSet4.add(obj14);
                                }
                                break;
                            }
                            r5.ᲇᛲᛲᛳ = linkedHashSet4;
                        }
                    }
                }
                return r3;
            default:
                LinkedHashSet linkedHashSet5 = this.ᛲᛲᛸᲈ;
                String str17 = this.ᲁᲈᲁᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1047701982023680L);
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᛳᛵᛳᛳ(linkedHashSet5, str17, b));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }
}
