package yyds;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛱᛶᛸᛷ implements ᛵᛷᛳᲁ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public /* synthetic */ ᛱᛶᛸᛷ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // yyds.ᛵᛷᛳᲁ
    public final boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r7) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
            case 1:
            case 4:
                break;
            case 2:
                ArrayList arrayList = ((ᛱᲈᲈ) r7).ᛲᲁᛷᛶ;
                if (arrayList == null || arrayList.isEmpty()) {
                    ᛷᛸᛵᛴ r6 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    r6.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15694355238912L);
                    ᛷᛸᛵᛴ.ᲀᛲᛵᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[156], linkedHashSet);
                } else {
                    ᛷᛸᛵᛴ r4 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                    ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((Integer) it.next()).toString());
                    }
                    Set set = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(arrayList2);
                    r4.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15694355238912L);
                    ᛷᛸᛵᛴ.ᲀᛲᛵᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[156], set);
                }
                break;
            case 3:
                ᛷᛸᛵᛴ r8 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                int i = ((ᛱᲈᲈ) r7).ᛷᲇᛲᛷ;
                r8.getClass();
                ᛷᛸᛵᛴ.ᛸᛲᲇᛵ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[155], Integer.valueOf(i));
                break;
            default:
                ArrayList arrayList3 = ((ᛱᲈᲈ) r7).ᛲᲁᛷᛶ;
                if (arrayList3 == null || arrayList3.isEmpty()) {
                    ᛷᛸᛵᛴ r9 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    r9.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15728714977280L);
                    ᛷᛸᛵᛴ.ᛸᛳᛷᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[157], linkedHashSet2);
                } else {
                    ᛷᛸᛵᛴ r5 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                    ArrayList arrayList4 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList3, 10));
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(((Integer) it2.next()).toString());
                    }
                    Set set2 = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(arrayList4);
                    r5.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15728714977280L);
                    ᛷᛸᛵᛴ.ᛸᛳᛷᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[157], set2);
                }
                StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-120783615037440L));
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                sb.append(ᛷᛸᛵᛴ.ᲇᲈᛱᛵ());
                String string = sb.toString();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (string.length() != 0) {
                    int length = string.length();
                    int i2 = 0;
                    while (i2 < length) {
                        int i3 = i2 + 2000;
                        if (i3 > length) {
                            i3 = length;
                        }
                        String strSubstring = string.substring(i2, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i2 = i3;
                    }
                }
                break;
        }
        return false;
    }
}
