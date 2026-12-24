package yyds;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛸᛴᛶ {
    public static final ᲀᛸᛴᛶ ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888921336057856L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888977170632704L);
        ᛶᛴᛵᲁ = new ᲀᛸᛴᛶ();
    }

    public static List ᛶᛴᛵᲁ(ᛷᛳᲈᛲ r8) {
        List listSingletonList;
        r8.getClass();
        if (r8 instanceof ᲁᛴᛵᲇ) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888590623576064L);
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ᲁᛴᛵᲇ) r8).ᛴᛱᛲᛵ.iterator();
            while (it.hasNext()) {
                ᲁᛱᛶᛶ.ᛳᲁᲇ(ᛶᛴᛵᲁ((ᛷᛳᲈᛲ) it.next()), arrayList);
            }
            return arrayList;
        }
        boolean z = r8 instanceof ᛱᛷᲇᛲ;
        ᛶᛳᛲᲇ r1 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (!z) {
            return r1;
        }
        Set setEntrySet = r8.ᲈᛵᲇᛶ().ᛴᛱᛲᛵ.entrySet();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888676522921984L);
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : (ᲈᛷᛱᛲ) setEntrySet) {
            String str = (String) entry.getKey();
            ᛷᛳᲈᛲ r2 = (ᛷᛳᲈᛲ) entry.getValue();
            r2.getClass();
            boolean z2 = r2 instanceof ᛶᲇᛱᲈ;
            ᲀᛸᛴᛶ r5 = ᛶᛴᛵᲁ;
            if (z2 && (((ᛶᲇᛱᲈ) r2).ᛴᛱᛲᛵ instanceof String)) {
                String str2 = r2.ᲇᛲᛲᛳ();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888736652464128L);
                String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString();
                r5.getClass();
                listSingletonList = (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888831141744640L), true) && ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888809666908160L), true)) ? Collections.singletonList(string) : r1;
            } else {
                r5.getClass();
                listSingletonList = ᛶᛴᛵᲁ(r2);
            }
            ᲁᛱᛶᛶ.ᛳᲁᲇ(listSingletonList, arrayList2);
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0118  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6, types: [yyds.ᛴᲇᛴᛶ] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    public static List ᲈᛵᲇᛶ(Aweme aweme) {
        Object obj;
        String string;
        ?? arrayList;
        ?? r0;
        ᲀᛸᛴᛶ r3;
        ᲀᛲᛲᛷ r1;
        ᛷᛳᲈᛲ r10;
        String lowerCase;
        ᛶᛳᛲᲇ r2 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (aweme == null || aweme.awemeType != 163) {
            return r2;
        }
        ᛴᲁᲀᛱ r4 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888255616126976L);
        r4.getClass();
        Object obj2 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(aweme, str);
        if (obj2 == null || (obj = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888311450701824L))) == null || (string = obj.toString()) == null) {
            return r2;
        }
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
            string = null;
        }
        if (string == null) {
            return r2;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888345810440192L);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
            return r2;
        }
        try {
            ᛷᛳᲈᛲ r11 = ᛲᲈᛴᛵ.ᲇᲈᛱᛵ(string);
            if (r11 instanceof ᛱᛷᲇᛲ) {
                Set setEntrySet = r11.ᲈᛵᲇᛶ().ᛴᛱᛲᛵ.entrySet();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888375875211264L);
                Iterator it = ((ᲈᛷᛱᛲ) setEntrySet).iterator();
                do {
                    boolean zHasNext = ((ᛱᛸᛴᛶ) it).hasNext();
                    r3 = ᛶᛴᛵᲁ;
                    if (!zHasNext) {
                        r1 = null;
                        break;
                    }
                    r1 = ((ᛱᛸᛴᛶ) it).ᛶᛴᛵᲁ();
                    Object key = r1.getKey();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888436004753408L);
                    String str2 = (String) key;
                    r3.getClass();
                    StringBuilder sb = new StringBuilder();
                    int length = str2.length();
                    for (int i = 0; i < length; i++) {
                        char cCharAt = str2.charAt(i);
                        if (Character.isLetterOrDigit(cCharAt)) {
                            sb.append(cCharAt);
                        }
                    }
                    lowerCase = sb.toString().toLowerCase(Locale.ROOT);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888848321613824L);
                } while (!lowerCase.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888500429262848L)));
                if (r1 == null || (r10 = (ᛷᛳᲈᛲ) r1.getValue()) == null) {
                    arrayList = r2;
                } else {
                    if (!(r10 instanceof ᲁᛴᛵᲇ)) {
                        r10 = null;
                    }
                    if (r10 != null) {
                        arrayList = new ArrayList();
                        for (ᛷᛳᲈᛲ r5 : ((ᲁᛴᛵᲇ) r10).ᛴᛱᛲᛵ) {
                            r3.getClass();
                            List list = ᲈᛴᛱᛵ.ᛳᛱᲈᛳ(ᛶᛴᛵᲁ(r5));
                            if (list.isEmpty()) {
                                list = null;
                            }
                            ᛵᲀᲀᲀ r6 = list != null ? new ᛵᲀᲀᲀ(list) : null;
                            if (r6 != null) {
                                arrayList.add(r6);
                            }
                        }
                    } else {
                        arrayList = r2;
                    }
                }
            } else {
                arrayList = r2;
            }
        } catch (Throwable th) {
            arrayList = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(arrayList);
        if (th2 == null) {
            r0 = arrayList;
        } else {
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888543378935808L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, th2);
            r0 = r2;
        }
        return (List) r0;
    }
}
