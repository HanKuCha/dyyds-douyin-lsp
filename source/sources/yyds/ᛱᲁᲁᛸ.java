package yyds;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛱᲁᲁᛸ implements ᛵᛷᛳᲁ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ String[] ᲈᛵᲇᛶ;

    public /* synthetic */ ᛱᲁᲁᛸ(String[] strArr, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = strArr;
    }

    @Override // yyds.ᛵᛷᛳᲁ
    public final boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r21) {
        ArrayList<ᲇᲀᛶᛲ> arrayList;
        int[] iArr;
        int[] iArr2;
        byte b = this.ᛶᛴᛵᲁ;
        int i = 0;
        String[] strArr = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ArrayList arrayList2 = ((ᛴᲈᲁᛷ) r21).ᛲᲁᛷᛶ;
                if (arrayList2 != null && arrayList2.size() == strArr.length) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-118198044725248L));
                    return true;
                }
                ᛷᛸᛵᛴ r2 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-332100300967936L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-332164725477376L);
                r2.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17206183727104L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17227658563584L);
                String str = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(ᛷᛸᛵᛴ.ᲁᲀᲈᛳ(arrayList2, strArr), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17266313269248L), null, null, null, 62);
                r2.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-13873289105408L);
                ᛷᛸᛵᛴ.ᲇᛲᛲᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[0], str);
                return false;
            case 1:
                ᛴᲈᲁᛷ r1 = (ᛴᲈᲁᛷ) r21;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1.ᛵᛸᛵᛴ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-118438562893824L))) {
                    int length = strArr.length;
                    int[] iArr3 = new int[length];
                    while (i < length) {
                        iArr3[i] = i;
                        i++;
                    }
                    r1.ᛸᛸᛶᲈ(iArr3);
                    r1.ᛶᛱᲇᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-118451447795712L));
                } else {
                    r1.ᛸᛸᛶᲈ(new int[0]);
                    r1.ᛶᛱᲇᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-118468627664896L));
                }
                return true;
            case 2:
                ᛷᛸᛵᛴ r3 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                ArrayList arrayList3 = ((ᛴᲈᲁᛷ) r21).ᛲᲁᛷᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-398101063405568L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-398144013078528L);
                r3.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17206183727104L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17227658563584L);
                String str2 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(ᛷᛸᛵᛴ.ᲁᲀᲈᛳ(arrayList3, strArr), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17266313269248L), null, null, null, 62);
                r3.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14010728058880L);
                ᛷᛸᛵᛴ.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[6], str2);
                ᲈᛲᛱᲈ.ᛲᛲᛸᲈ.getClass();
                boolean z = ᲈᛲᛱᲈ.ᲀᲈᛳᲁ();
                WeakHashMap weakHashMap = ᲈᛲᛱᲈ.ᲁᲈᲁᛶ;
                synchronized (weakHashMap) {
                    Set setEntrySet = weakHashMap.entrySet();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1256183989538816L);
                    Set<Map.Entry> set = setEntrySet;
                    arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(set, 10));
                    for (Map.Entry entry : set) {
                        arrayList.add(new ᲇᲀᛶᛲ(entry.getKey(), entry.getValue()));
                    }
                }
                for (ᲇᲀᛶᛲ r4 : arrayList) {
                    View view = (View) r4.ᛴᛱᛲᛵ;
                    Integer num = (Integer) r4.ᛲᛲᛸᲈ;
                    ᲈᛲᛱᲈ r5 = ᲈᛲᛱᲈ.ᛲᛲᛸᲈ;
                    int iIntValue = num.intValue();
                    r5.getClass();
                    if (view.getVisibility() != (z ? 8 : iIntValue)) {
                        view.setVisibility(iIntValue);
                    }
                }
                StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-118481512566784L));
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                sb.append(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ());
                String string = sb.toString();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (string.length() != 0) {
                    int length2 = string.length();
                    int i2 = 0;
                    while (i2 < length2) {
                        int i3 = i2 + 2000;
                        if (i3 > length2) {
                            i3 = length2;
                        }
                        String strSubstring = string.substring(i2, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i2 = i3;
                    }
                }
                return false;
            case 3:
                ᛴᲈᲁᛷ r6 = (ᛴᲈᲁᛷ) r21;
                boolean z2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r6.ᛵᛸᛵᛴ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-120208089419776L));
                if (z2) {
                    int length3 = strArr.length;
                    iArr = new int[length3];
                    while (i < length3) {
                        iArr[i] = i;
                        i++;
                    }
                } else {
                    iArr = new int[0];
                }
                r6.ᛸᛸᛶᲈ(iArr);
                r6.ᛶᛱᲇᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z2 ? -120220974321664L : -120238154190848L));
                return true;
            case 4:
                ᛷᛸᛵᛴ r7 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                ArrayList arrayList4 = ((ᛴᲈᲁᛷ) r21).ᛲᲁᛷᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329222672879616L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329282802421760L);
                r7.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17274903203840L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17296378040320L);
                Set set2 = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(ᛷᛸᛵᛴ.ᲁᲀᲈᛳ(arrayList4, strArr));
                r7.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15282038378496L);
                ᛷᛸᛵᛴ.ᲀᛴᛴᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[108], set2);
                return false;
            case 5:
                ᛷᛸᛵᛴ r8 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                ArrayList arrayList5 = ((ᛴᲈᲁᛷ) r21).ᛲᲁᛷᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-353261604835328L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-353313144442880L);
                r8.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17206183727104L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17227658563584L);
                String str3 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(ᛷᛸᛵᛴ.ᲁᲀᲈᛳ(arrayList5, strArr), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17266313269248L), null, null, null, 62);
                r8.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14526124134400L);
                ᛷᛸᛵᛴ.ᛶᛱᛳᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[21], str3);
                return false;
            case 6:
                ᛴᲈᲁᛷ r9 = (ᛴᲈᲁᛷ) r21;
                boolean z3 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9.ᛵᛸᛵᛴ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-120349823340544L));
                if (z3) {
                    int length4 = strArr.length;
                    iArr2 = new int[length4];
                    while (i < length4) {
                        iArr2[i] = i;
                        i++;
                    }
                } else {
                    iArr2 = new int[0];
                }
                r9.ᛸᛸᛶᲈ(iArr2);
                r9.ᛶᛱᲇᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z3 ? -120362708242432L : -120379888111616L));
                return true;
            case 7:
                ᛷᛸᛵᛴ r10 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                ArrayList arrayList6 = ((ᛴᲈᲁᛷ) r21).ᛲᲁᛷᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-383944851197952L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-384026455576576L);
                r10.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17274903203840L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17296378040320L);
                Set set3 = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(ᛷᛸᛵᛴ.ᲁᲀᲈᛳ(arrayList6, strArr));
                r10.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15316398116864L);
                ᛷᛸᛵᛴ.ᛲᲀᛱᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[109], set3);
                return false;
            default:
                ᛷᛸᛵᛴ r11 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                ArrayList arrayList7 = ((ᛴᲈᲁᛷ) r21).ᛲᲁᛷᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350912257724416L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350989567135744L);
                r11.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17206183727104L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17227658563584L);
                String str4 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(ᛷᛸᛵᛴ.ᲁᲀᲈᛳ(arrayList7, strArr), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17266313269248L), null, null, null, 62);
                r11.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-13907648843776L);
                ᛷᛸᛵᛴ.ᲇᛸᛵᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[2], str4);
                return false;
        }
    }
}
