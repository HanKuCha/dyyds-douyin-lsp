package yyds;

import com.tencent.mmkv.MMKV;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛷᛶᛱ {
    public static final ᛳᛷᛶᛱ ᛶᛴᛵᲁ;
    public static final ᛷᲀᛲᛶ ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897515565617152L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897588580061184L);
        ᛶᛴᛵᲁ = new ᛳᛷᛶᛱ();
        ᲈᛵᲇᛶ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 29));
    }

    public static void ᛶᛴᛵᲁ(String str, String str2, String str3, String str4, long j) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896149766017024L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896171240853504L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896205600591872L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896248550264832L);
        ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896308679806976L) + str3 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896360219414528L) + str4 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896390284185600L) + j + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896420348956672L));
        ArrayList arrayList = new ArrayList(ᲈᛵᲇᛶ());
        ᛶᲇᲇᲇ r0 = new ᛶᲇᲇᲇ(System.currentTimeMillis(), str, str2, str3, str4, j, System.currentTimeMillis());
        File file = new File(str4);
        if (file.exists()) {
            ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896514838237184L) + file.length() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896566377844736L));
        } else {
            String str5 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-896433233858560L, str4, -941002109489152L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(str5);
        }
        int i = 0;
        arrayList.add(0, r0);
        while (arrayList.size() > 20) {
            ᛶᲇᲇᲇ r13 = (ᛶᲇᲇᲇ) arrayList.remove(arrayList.size() - 1);
            try {
                new File(r13.ᲇᛸᛵᛶ).delete();
                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896596442615808L) + r13.ᲇᛸᛵᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str6.length() != 0) {
                    int length = str6.length();
                    int i2 = 0;
                    while (i2 < length) {
                        int i3 = i2 + 2000;
                        if (i3 > length) {
                            i3 = length;
                        }
                        String strSubstring = str6.substring(i2, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i2 = i3;
                    }
                }
            } catch (Exception e) {
                String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896647982223360L) + e.getMessage();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str7.length() != 0) {
                    int length2 = str7.length();
                    int i4 = 0;
                    while (i4 < length2) {
                        int i5 = i4 + 2000;
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        String strSubstring2 = str7.substring(i4, i5);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                        i4 = i5;
                    }
                }
            }
        }
        ᲇᛲᛲᛳ(arrayList);
        String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896703816798208L) + arrayList.size();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
        if (str8.length() != 0) {
            int length3 = str8.length();
            while (i < length3) {
                int i6 = i + 2000;
                if (i6 > length3) {
                    i6 = length3;
                }
                String strSubstring3 = str8.substring(i, i6);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                i = i6;
            }
        }
    }

    public static void ᲇᛲᛲᛳ(ArrayList arrayList) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ᛶᲇᲇᲇ r1 = (ᛶᲇᲇᲇ) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897013054443520L), r1.ᛶᛴᛵᲁ);
                jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897025939345408L), r1.ᲈᛵᲇᛶ);
                jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897047414181888L), r1.ᲇᛲᛲᛳ);
                jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897081773920256L), r1.ᛸᛲᛵᲁ);
                jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897124723593216L), r1.ᲇᛸᛵᛶ);
                jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897184853135360L), r1.ᛴᛱᛲᛵ);
                jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897223507841024L), r1.ᛲᛲᛸᲈ);
                jSONArray.put(jSONObject);
            }
            ((MMKV) ᲈᛵᲇᛶ.getValue()).putString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897270752481280L), jSONArray.toString());
        } catch (Exception e) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897343766925312L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
        }
    }

    public static List ᲈᛵᲇᛶ() {
        String string = ((MMKV) ᲈᛵᲇᛶ.getValue()).getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895398146740224L), null);
        ᛶᛳᛲᲇ r1 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (string == null) {
            return r1;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                long j = jSONObject.getLong(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895471161184256L));
                String string2 = jSONObject.getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895484046086144L));
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895505520922624L);
                String string3 = jSONObject.getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895569945432064L));
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895604305170432L);
                String string4 = jSONObject.getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895668729679872L));
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895711679352832L);
                String string5 = jSONObject.getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895776103862272L));
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895836233404416L);
                ᛶᲇᲇᲇ r13 = new ᛶᲇᲇᲇ(j, string2, string3, string4, string5, jSONObject.optLong(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895900657913856L), 0L), jSONObject.getLong(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895939312619520L)));
                String str = r13.ᲇᛸᛵᛶ;
                if (!new File(str).exists()) {
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895986557259776L) + str;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (str2.length() != 0) {
                        int length2 = str2.length();
                        int i2 = 0;
                        while (i2 < length2) {
                            int i3 = i2 + 2000;
                            if (i3 > length2) {
                                i3 = length2;
                            }
                            String strSubstring = str2.substring(i2, i3);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i2 = i3;
                        }
                    }
                }
                arrayList.add(r13);
            }
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896046686801920L) + arrayList.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896068161638400L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (str3.length() != 0) {
                int length3 = str3.length();
                int i4 = 0;
                while (i4 < length3) {
                    int i5 = i4 + 2000;
                    if (i5 > length3) {
                        i5 = length3;
                    }
                    String strSubstring2 = str3.substring(i4, i5);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                    i4 = i5;
                }
            }
            return ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(arrayList, new ᲇᛴᲇᛵ((byte) 4));
        } catch (Exception e) {
            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-896098226409472L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, e);
            return r1;
        }
    }
}
