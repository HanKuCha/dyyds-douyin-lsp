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
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛸᛴᛶ {
    public static final ᲀᛸᛴᛶ ᛶᛴᛵᲁ = new ᲀᛸᛴᛶ();

    public static List ᛶᛴᛵᲁ(ᛷᛳᲈᛲ r8) {
        List listSingletonList;
        r8.getClass();
        if (r8 instanceof ᲁᛴᛵᲇ) {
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
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : (ᲈᛷᛱᛲ) setEntrySet) {
            String str = (String) entry.getKey();
            ᛷᛳᲈᛲ r2 = (ᛷᛳᲈᛲ) entry.getValue();
            r2.getClass();
            boolean z2 = r2 instanceof ᛶᲇᛱᲈ;
            ᲀᛸᛴᛶ r5 = ᛶᛴᛵᲁ;
            if (z2 && (((ᛶᲇᛱᲈ) r2).ᛴᛱᛲᛵ instanceof String)) {
                String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(r2.ᲇᛲᛲᛳ()).toString();
                r5.getClass();
                listSingletonList = (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, "url", true) && ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string, "http", true)) ? Collections.singletonList(string) : r1;
            } else {
                r5.getClass();
                listSingletonList = ᛶᛴᛵᲁ(r2);
            }
            ᲁᛱᛶᛶ.ᛳᲁᲇ(listSingletonList, arrayList2);
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v5, types: [yyds.ᛴᲇᛴᛶ] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static List ᲈᛵᲇᛶ(Aweme aweme) {
        Object obj;
        String string;
        ?? arrayList;
        ?? r0;
        ᲀᛸᛴᛶ r3;
        ᲀᛲᛲᛷ r1;
        ᛷᛳᲈᛲ r10;
        StringBuilder sb;
        ᛶᛳᛲᲇ r2 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (aweme == null || aweme.awemeType != 163) {
            return r2;
        }
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        Object obj2 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(aweme, "article_info");
        if (obj2 == null || (obj = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj2, "fe_data")) == null || (string = obj.toString()) == null) {
            return r2;
        }
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
            string = null;
        }
        if (string == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
            return r2;
        }
        try {
            ᛷᛳᲈᛲ r11 = ᛲᲈᛴᛵ.ᲇᲈᛱᛵ(string);
            if (r11 instanceof ᛱᛷᲇᛲ) {
                Iterator it = ((ᲈᛷᛱᛲ) r11.ᲈᛵᲇᛶ().ᛴᛱᛲᛵ.entrySet()).iterator();
                do {
                    boolean zHasNext = ((ᛱᛸᛴᛶ) it).hasNext();
                    r3 = ᛶᛴᛵᲁ;
                    if (!zHasNext) {
                        r1 = null;
                        break;
                    }
                    r1 = ((ᛱᛸᛴᛶ) it).ᛶᛴᛵᲁ();
                    String str = (String) r1.getKey();
                    r3.getClass();
                    sb = new StringBuilder();
                    int length = str.length();
                    for (int i = 0; i < length; i++) {
                        char cCharAt = str.charAt(i);
                        if (Character.isLetterOrDigit(cCharAt)) {
                            sb.append(cCharAt);
                        }
                    }
                } while (!sb.toString().toLowerCase(Locale.ROOT).equals("imagelist"));
                if (r1 == null || (r10 = (ᛷᛳᲈᛲ) r1.getValue()) == null) {
                    arrayList = r2;
                } else {
                    if (!(r10 instanceof ᲁᛴᛵᲇ)) {
                        r10 = null;
                    }
                    if (r10 != null) {
                        arrayList = new ArrayList();
                        for (ᛷᛳᲈᛲ r4 : ((ᲁᛴᛵᲇ) r10).ᛴᛱᛲᛵ) {
                            r3.getClass();
                            List list = ᲈᛴᛱᛵ.ᛳᛱᲈᛳ(ᛶᛴᛵᲁ(r4));
                            if (list.isEmpty()) {
                                list = null;
                            }
                            ᛵᲀᲀᲀ r5 = list != null ? new ᛵᲀᲀᲀ(list) : null;
                            if (r5 != null) {
                                arrayList.add(r5);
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
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("读取文章图片数据失败", th2);
            r0 = r2;
        }
        return (List) r0;
    }
}
