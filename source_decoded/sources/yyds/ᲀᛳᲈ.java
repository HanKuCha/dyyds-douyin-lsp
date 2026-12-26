package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲀᛳᲈ extends ᛳᲁᛲᲁ {
    public static String ᲀᲈᛳᲁ(String str) {
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ("|")) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("marginPrefix must be non-blank string.");
            return null;
        }
        List list = ᛷᛶᲈᛳ.ᲈᛴᛸᲀ(str);
        int length = str.length();
        list.size();
        int i = ᛸᲁᛴᛵ.ᛵᛷᛶ(list);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                throw null;
            }
            String str2 = (String) obj;
            if ((i2 == 0 || i2 == i) && ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i4 = -1;
                        break;
                    }
                    if (!ᛶᛸᛵᛶ.ᛱᛸᛷᛸ(str2.charAt(i4))) {
                        break;
                    }
                    i4++;
                }
                String strSubstring = (i4 == -1 || !str2.startsWith("|", i4)) ? null : str2.substring("|".length() + i4);
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i2 = i3;
        }
        StringBuilder sb = new StringBuilder(length);
        ᲈᛴᛱᛵ.ᛸᲀᲇᛲ(arrayList, sb, "\n", "", "", "...", null);
        return sb.toString();
    }

    public static String ᲇᛵᲀᛷ(String str) {
        return ᲇᛸᛴᲇ.ᛶᛷᛷᛶ(new ᛶᲁᛵᛷ(new ᛵᛴᛲᛷ(str, (byte) 6), new ᛱᲈᛳᛸ("    ", (byte) 8)), "\n");
    }
}
