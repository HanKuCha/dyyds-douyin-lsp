package yyds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᛵᛳᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ LinkedHashSet ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ String ᲁᲈᲁᛶ;

    public /* synthetic */ ᛳᛵᛳᛳ(LinkedHashSet linkedHashSet, String str, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = linkedHashSet;
        this.ᲁᲈᲁᛶ = str;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01fd  */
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
                ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                String str3 = ᛵᛸᛶᛳ.ᲈᛴᛱᲇ(obj);
                if (str3 == null) {
                    str = null;
                } else {
                    Object obj3 = ᛵᛸᛶᛳ.ᲇᛵᲀᛷ(obj, "md5");
                    String string = obj3 != null ? obj3.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    String str4 = ᛵᛸᛶᛳ.ᛶᛱᛳᛸ(obj, "staticUrl");
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = ᛵᛸᛶᛳ.ᛶᛱᛳᛸ(obj, "animateUrl");
                    if (str5 == null) {
                        str5 = "";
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
                Object obj4 = r1.ᲇᛲᛲᛳ;
                List list = obj4 instanceof List ? (List) obj4 : null;
                if (list != null) {
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    List list2 = ᛷᛶᲈᛳ.ᛵᛵᛴ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), new String[]{"|"}, 6);
                    ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        String string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(((String) it.next()).toLowerCase(Locale.ROOT)).toString();
                        if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(string2, ",", false)) {
                            string2 = (String) ᛷᛶᲈᛳ.ᛵᛵᛴ(string2, new String[]{","}, 6).get(1);
                        }
                        arrayList.add(string2);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : arrayList) {
                        String str7 = (String) obj5;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str7, "collect") && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str7, "digg") && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str7, "comment")) {
                            arrayList2.add(obj5);
                        }
                    }
                    if (!arrayList2.isEmpty() && !list.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj6 : list) {
                            ᛴᛴᲁᛷ r8 = ᛴᛴᲁᛷ.ᛲᛲᛸᲈ;
                            r8.getClass();
                            Object obj7 = ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj6, "com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister");
                            if (obj7 != null) {
                                int i2 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛱᛱᛷᛲ r10 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj7).ᛳᲈᲁᛲ();
                                r10.ᲈᛵᲇᛶ = Name.MARK;
                                ᛴᛳᲁᛳ r11 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r10.ᛶᛴᛵᲁ());
                                Object obj8 = r11 != null ? r11.ᛵᛸᛵᛴ(new Object[0]) : null;
                                if (!arrayList2.contains(String.valueOf(obj8).toLowerCase(Locale.ROOT))) {
                                    arrayList3.add(obj6);
                                }
                                String strValueOf = String.valueOf(obj8);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                String str8 = ᛴᲁᲀᛱ.ᛸᛳᛶᲁ(obj8, "cnDesc");
                                if (str8 == null) {
                                    str8 = strValueOf;
                                }
                                ᲈᛵᛵᲇ.ᛳᛶᲇᛵ.add(new ᛵᲈᛲᲀ(strValueOf, str8));
                                String name = obj7.getClass().getName();
                                if (!linkedHashSet2.contains(name)) {
                                    synchronized (name.intern()) {
                                        if (!linkedHashSet2.contains(name)) {
                                            if (!ᛱᛲᛷᲀ.ᲁᛵᛵᛶ("com.ss.android.ugc.aweme.flux.register.right.FeedDiggComponentRegister", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1045563088310272L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1045880915890176L)).contains(name)) {
                                                ᛱᛱᛷᛲ r9 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj7).ᛳᲈᲁᛲ();
                                                r9.ᲈᛵᲇᛶ = str6;
                                                r9.ᛸᛲᛵᲁ();
                                                r8.ᛸᛳᛶᲁ((ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r9.ᛶᛴᛵᲁ()), new ᛳᲁᛷᲁ(strValueOf, str8, (byte) 2));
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
                String str9 = this.ᲁᲈᲁᛶ;
                ᲀᛶᲀᛶ r5 = (ᲀᛶᲀᛶ) obj;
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
                            String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1046331887456256L);
                            r16.getClass();
                            String str11 = ᛴᲁᲀᛱ.ᛸᛳᛶᲁ(obj12, str10);
                            if (str11 == null) {
                                str11 = strValueOf2;
                            }
                            ᲈᛵᛵᲇ.ᛳᛶᲇᛵ.add(new ᛵᲈᛲᲀ(strValueOf2, str11));
                            String name2 = obj11.getClass().getName();
                            if (!linkedHashSet3.contains(name2)) {
                                String strIntern = name2.intern();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1046361952227328L);
                                synchronized (strIntern) {
                                    if (!linkedHashSet3.contains(name2)) {
                                        if (!ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1046413491834880L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1046718434512896L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1047036262092800L)).contains(name2)) {
                                            ᛴᛴᲁᛷ r6 = ᛴᛴᲁᛷ.ᛲᛲᛸᲈ;
                                            ᛱᛱᛷᛲ r7 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj11).ᛳᲈᲁᛲ();
                                            r7.ᲈᛵᲇᛶ = str9;
                                            r7.ᛸᛲᛵᲁ();
                                            r6.ᛸᛳᛶᲁ((ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r7.ᛶᛴᛵᲁ()), new ᛳᲁᛷᲁ(strValueOf2, str11, (byte) 3));
                                        }
                                        linkedHashSet3.add(name2);
                                    }
                                }
                            }
                            i = 0;
                        }
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        List list3 = ᛷᛶᲈᛳ.ᛵᛵᛴ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), new String[]{"|"}, 6);
                        ArrayList arrayList4 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list3, 10));
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            String string3 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(((String) it2.next()).toLowerCase(Locale.ROOT)).toString();
                            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(string3, ",", false)) {
                                string3 = (String) ᛷᛶᲈᛳ.ᛵᛵᛴ(string3, new String[]{","}, 6).get(1);
                            }
                            arrayList4.add(string3);
                        }
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj13 : arrayList4) {
                            String str12 = (String) obj13;
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str12, "collect") && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str12, "digg") && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str12, "comment")) {
                                arrayList5.add(obj13);
                            }
                        }
                        if (!arrayList5.isEmpty() && !set.isEmpty()) {
                            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                            for (Object obj14 : set2) {
                                Object[] objArr = new Object[0];
                                if (obj14 != null) {
                                    try {
                                        int i4 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r12 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj14);
                                        ((ᛷᛵᲁᛶ) r12.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r13 = r12.ᛳᲈᲁᛲ();
                                        r13.ᛸᛲᛵᲁ();
                                        r13.ᲈᛵᲇᛶ = Name.MARK;
                                        ᛴᛳᲁᛳ r17 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r13.ᛶᛴᛵᲁ());
                                        if (r17 != null) {
                                            obj2 = r17.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                                        } else {
                                            obj2 = null;
                                        }
                                    } catch (Exception e) {
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                                    }
                                } else {
                                    obj2 = null;
                                }
                                if (obj2 == null) {
                                    obj2 = null;
                                }
                                if (!arrayList5.contains(String.valueOf(obj2).toLowerCase(Locale.ROOT))) {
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
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᛳᛵᛳᛳ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, b));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }
}
