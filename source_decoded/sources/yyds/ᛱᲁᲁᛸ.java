package yyds;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛱᲁᲁᛸ implements ᛵᛷᛳᲁ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ String[] ᲈᛵᲇᛶ;

    public /* synthetic */ ᛱᲁᲁᛸ(String[] strArr, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = strArr;
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00ad: INVOKE (r11 I:long) STATIC call: yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(long):java.lang.String A[MD:(long):java.lang.String (m)] (LINE:261), block:B:21:0x00a2 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x013c: INVOKE (r11 I:long) STATIC call: yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(long):java.lang.String A[MD:(long):java.lang.String (m)] (LINE:459), block:B:38:0x0131 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0254: INVOKE (r11 I:long) STATIC call: yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(long):java.lang.String A[MD:(long):java.lang.String (m)] (LINE:830), block:B:80:0x024f */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00b0: INVOKE (r9 I:long) STATIC call: yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(long):java.lang.String A[MD:(long):java.lang.String (m)] (LINE:264), block:B:21:0x00a2 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x013f: INVOKE (r9 I:long) STATIC call: yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(long):java.lang.String A[MD:(long):java.lang.String (m)] (LINE:462), block:B:38:0x0131 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0257: INVOKE (r9 I:long) STATIC call: yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(long):java.lang.String A[MD:(long):java.lang.String (m)] (LINE:833), block:B:80:0x024f */
    @Override // yyds.ᛵᛷᛳᲁ
    public final boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r21) {
        long j;
        long j2;
        long j3;
        long j4;
        ArrayList<ᲇᲀᛶᛲ> arrayList;
        int[] iArr;
        long j5;
        long j6;
        int[] iArr2;
        byte b = this.ᛶᛴᛵᲁ;
        int i = 0;
        String[] strArr = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ArrayList arrayList2 = ((ᛴᲈᲁᛷ) r21).ᛲᲁᛷᛶ;
                if (arrayList2 != null && arrayList2.size() == strArr.length) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请至少保留一个");
                    return true;
                }
                ᛷᛸᛵᛴ r2 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                r2.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                String str = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(ᛷᛸᛵᛴ.ᲁᲀᲈᛳ(arrayList2, strArr), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17266313269248L), null, null, null, 62);
                r2.getClass();
                ᛷᛸᛵᛴ.ᲇᛲᛲᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[0], str);
                return false;
            case 1:
                ᛴᲈᲁᛷ r1 = (ᛴᲈᲁᛷ) r21;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1.ᛵᛸᛵᛴ, "全选")) {
                    int length = strArr.length;
                    int[] iArr3 = new int[length];
                    while (i < length) {
                        iArr3[i] = i;
                        i++;
                    }
                    r1.ᛸᛸᛶᲈ(iArr3);
                    r1.ᛶᛱᲇᛶ("全不选");
                } else {
                    r1.ᛸᛸᛶᲈ(new int[0]);
                    r1.ᛶᛱᲇᛶ("全选");
                }
                return true;
            case 2:
                ᛷᛸᛵᛴ r3 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                ArrayList arrayList3 = ((ᛴᲈᲁᛷ) r21).ᛲᲁᛷᛶ;
                r3.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j3);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                String str2 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(ᛷᛸᛵᛴ.ᲁᲀᲈᛳ(arrayList3, strArr), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17266313269248L), null, null, null, 62);
                r3.getClass();
                ᛷᛸᛵᛴ.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[6], str2);
                ᲈᛲᛱᲈ.ᛲᛲᛸᲈ.getClass();
                boolean z = ᲈᛲᛱᲈ.ᲀᲈᛳᲁ();
                WeakHashMap weakHashMap = ᲈᛲᛱᲈ.ᲁᲈᲁᛶ;
                synchronized (weakHashMap) {
                    Set<Map.Entry> setEntrySet = weakHashMap.entrySet();
                    arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(setEntrySet, 10));
                    for (Map.Entry entry : setEntrySet) {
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
                StringBuilder sb = new StringBuilder("rightWord = ");
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                sb.append(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ());
                String string = sb.toString();
                if (string.length() != 0) {
                    int length2 = string.length();
                    int i2 = 0;
                    while (i2 < length2) {
                        int i3 = i2 + 2000;
                        if (i3 > length2) {
                            i3 = length2;
                        }
                        String strSubstring = string.substring(i2, i3);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i2 = i3;
                    }
                }
                return false;
            case 3:
                ᛴᲈᲁᛷ r6 = (ᛴᲈᲁᛷ) r21;
                boolean z2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r6.ᛵᛸᛵᛴ, "全选");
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
                r7.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17274903203840L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17296378040320L);
                Set set = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(ᛷᛸᛵᛴ.ᲁᲀᲈᛳ(arrayList4, strArr));
                r7.getClass();
                ᛷᛸᛵᛴ.ᲀᛴᛴᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[108], set);
                return false;
            case 5:
                ᛷᛸᛵᛴ r8 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                ArrayList arrayList5 = ((ᛴᲈᲁᛷ) r21).ᛲᲁᛷᛶ;
                r8.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j6);
                String str3 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(ᛷᛸᛵᛴ.ᲁᲀᲈᛳ(arrayList5, strArr), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17266313269248L), null, null, null, 62);
                r8.getClass();
                ᛷᛸᛵᛴ.ᛶᛱᛳᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[21], str3);
                return false;
            case 6:
                ᛴᲈᲁᛷ r9 = (ᛴᲈᲁᛷ) r21;
                boolean z3 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9.ᛵᛸᛵᛴ, "全选");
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
                r10.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17274903203840L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17296378040320L);
                Set set2 = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(ᛷᛸᛵᛴ.ᲁᲀᲈᛳ(arrayList6, strArr));
                r10.getClass();
                ᛷᛸᛵᛴ.ᛲᲀᛱᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[109], set2);
                return false;
            default:
                ᛷᛸᛵᛴ r11 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                ArrayList arrayList7 = ((ᛴᲈᲁᛷ) r21).ᛲᲁᛷᛶ;
                r11.getClass();
                String str4 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(ᛷᛸᛵᛴ.ᲁᲀᲈᛳ(arrayList7, strArr), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17266313269248L), null, null, null, 62);
                r11.getClass();
                ᛷᛸᛵᛴ.ᲇᛸᛵᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[2], str4);
                return false;
        }
    }
}
