package yyds;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛱᲇᛴ {
    public static final ᛳᛱᲇᛴ ᛶᛴᛵᲁ;
    public static final List ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865634023378944L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865771462332416L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865840181809152L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865964735860736L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866029160370176L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866046340239360L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866067815075840L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866102174814208L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866153714421760L);
        ᛶᛴᛵᲁ = new ᛳᛱᲇᛴ();
        ᲈᛵᲇᛶ = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866196664094720L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866235318800384L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866273973506048L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866291153375232L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866342692982784L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866402822524928L));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ed  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [yyds.ᛶᛳᛲᲇ] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Iterable, java.util.List] */
    public static Object ᛲᛲᛸᲈ(Object obj, ᛳᲀᛳᛵ r11, boolean z) throws JSONException {
        ?? arrayList;
        Object objPut;
        Object obj2;
        boolean z2 = obj instanceof JSONArray;
        if (z2) {
            JSONArray jSONArray = (JSONArray) obj;
            ᲁᛴᛲᲇ r2 = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, jSONArray.length());
            arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(r2, 10));
            Iterator it = r2.iterator();
            while (true) {
                ᲈᲈᛵᛱ r4 = (ᲈᲈᛵᛱ) it;
                if (!r4.ᲁᲈᲁᛶ) {
                    break;
                }
                arrayList.add(jSONArray.opt(r4.nextInt()));
            }
        } else {
            arrayList = obj instanceof List ? (List) obj : ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (r11.ᛶᛴᛵᲁ) {
            linkedHashSet.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864689130573824L));
        }
        if (r11.ᲈᛵᲇᛶ) {
            linkedHashSet.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864723490312192L));
        }
        if (r11.ᲇᛲᛲᛳ) {
            linkedHashSet.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864775029919744L));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList(linkedHashSet.size() + arrayList.size());
        for (Object obj3 : arrayList) {
            ᛳᛱᲇᛴ r5 = ᛶᛴᛵᲁ;
            r5.getClass();
            String str = null;
            if (obj3 instanceof JSONObject) {
                String strOptString = ((JSONObject) obj3).optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864916763840512L));
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString)) {
                    str = strOptString;
                }
            } else if (obj3 instanceof Map) {
                Object obj4 = ((Map) obj3).get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864933943709696L));
                if (obj4 instanceof String) {
                    str = (String) obj4;
                }
            }
            if (str != null) {
                hashSet.add(str);
                if (linkedHashSet.contains(str)) {
                    obj2 = ᛷᲈᛸᲀ(obj3, Collections.singletonMap(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864817979592704L), Boolean.FALSE));
                } else {
                    obj2 = ᲈᛵᲇᛶ(r5, obj3, false);
                }
            } else {
                obj2 = ᲈᛵᲇᛶ(r5, obj3, false);
            }
            arrayList2.add(obj2);
        }
        boolean z3 = z || z2;
        for (String str2 : ᛱᛲᛷᲀ.ᛳᲈᲁᛲ(linkedHashSet, hashSet)) {
            if (z3) {
                objPut = new JSONObject().put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864839454429184L), str2).put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864856634298368L), false);
            } else {
                ᲇᲀᛶᛲ[] r12 = {new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864878109134848L), str2), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864895289004032L), Boolean.FALSE)};
                LinkedHashMap linkedHashMap = new LinkedHashMap(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(2));
                ᛲᲈᛴᛵ.ᛸᛳᛶᲁ(linkedHashMap, r12);
                objPut = linkedHashMap;
            }
            arrayList2.add(objPut);
        }
        if (!z3) {
            return arrayList2;
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            jSONArray2.put(it2.next());
        }
        return jSONArray2;
    }

    public static LinkedHashMap ᛴᛱᛲᛵ(Map map, Map map2) {
        ᛳᛱᲇᛴ r3;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-860943919091712L);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            r3 = ᛶᛴᛵᲁ;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ᲈᛵᲇᛶ(r3, entry.getValue(), false));
        }
        if (map2 != null) {
            for (String str : ᲈᛵᲇᛶ) {
                if (!linkedHashMap.containsKey(str) && map2.containsKey(str)) {
                    linkedHashMap.put(str, ᲈᛵᲇᛶ(r3, map2.get(str), false));
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0124  */
    /* JADX WARN: Code duplicated, block: B:61:0x0137  */
    public static Object ᛶᛴᛵᲁ(Object obj, boolean z, IdentityHashMap identityHashMap, int i) throws JSONException {
        Object jSONArray;
        Object jSONArray2;
        if (obj != null && obj != JSONObject.NULL && i <= 16) {
            Object obj2 = identityHashMap.get(obj);
            if (obj2 != null) {
                return obj2;
            }
            boolean z2 = obj instanceof JSONObject;
            ᛳᛱᲇᛴ r7 = ᛶᛴᛵᲁ;
            if (z2) {
                JSONObject jSONObject = new JSONObject();
                identityHashMap.put(obj, jSONObject);
                JSONObject jSONObject2 = (JSONObject) obj;
                Iterator<String> itKeys = jSONObject2.keys();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865316195799040L);
                for (String str : ᲇᛸᛴᲇ.ᛷᲇᛲᛷ(new ᛲᛵᛳᲇ(new ᛵᛴᛲᛷ(itKeys, (byte) 4)))) {
                    if (z) {
                        r7.getClass();
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865522354229248L)) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865573893836800L))) {
                            jSONArray2 = new JSONArray();
                        } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865359145472000L))) {
                            jSONArray2 = 0;
                        } else {
                            r7.getClass();
                            jSONArray2 = ᛶᛴᛵᲁ(jSONObject2.opt(str), z, identityHashMap, i + 1);
                        }
                    } else {
                        r7.getClass();
                        jSONArray2 = ᛶᛴᛵᲁ(jSONObject2.opt(str), z, identityHashMap, i + 1);
                    }
                    if (jSONArray2 == null) {
                        jSONArray2 = JSONObject.NULL;
                    }
                    jSONObject.put(str, jSONArray2);
                }
                return jSONObject;
            }
            if (obj instanceof JSONArray) {
                JSONArray jSONArray3 = new JSONArray();
                identityHashMap.put(obj, jSONArray3);
                JSONArray jSONArray4 = (JSONArray) obj;
                int length = jSONArray4.length();
                for (int i2 = 0; i2 < length; i2++) {
                    r7.getClass();
                    Object obj3 = ᛶᛴᛵᲁ(jSONArray4.opt(i2), z, identityHashMap, i + 1);
                    if (obj3 == null) {
                        obj3 = JSONObject.NULL;
                    }
                    jSONArray3.put(obj3);
                }
                return jSONArray3;
            }
            if (obj instanceof Map) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                identityHashMap.put(obj, linkedHashMap);
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (z && (key instanceof String)) {
                        String str2 = (String) key;
                        r7.getClass();
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865522354229248L)) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865573893836800L))) {
                            jSONArray = value instanceof List ? ᛶᛳᛲᲇ.ᛴᛱᛲᛵ : new JSONArray();
                        } else if (z) {
                            r7.getClass();
                            jSONArray = ᛶᛴᛵᲁ(value, z, identityHashMap, i + 1);
                        } else {
                            r7.getClass();
                            jSONArray = ᛶᛴᛵᲁ(value, z, identityHashMap, i + 1);
                        }
                    } else if (z || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(key, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865440749850624L))) {
                        r7.getClass();
                        jSONArray = ᛶᛴᛵᲁ(value, z, identityHashMap, i + 1);
                    } else {
                        jSONArray = 0;
                    }
                    linkedHashMap.put(key, jSONArray);
                }
                return linkedHashMap;
            }
            if (obj instanceof List) {
                ArrayList arrayList = new ArrayList(((List) obj).size());
                identityHashMap.put(obj, arrayList);
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    r7.getClass();
                    arrayList.add(ᛶᛴᛵᲁ(it.next(), z, identityHashMap, i + 1));
                }
                return arrayList;
            }
        }
        return obj;
    }

    public static Object ᛷᲈᛸᲀ(Object obj, Map map) throws JSONException {
        Object string;
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            return obj;
        }
        if (obj instanceof Map) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry2 : ((Map) obj).entrySet()) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
            for (Map.Entry entry3 : map.entrySet()) {
                linkedHashMap.put((String) entry3.getKey(), entry3.getValue());
            }
            return linkedHashMap;
        }
        if (!(obj instanceof String)) {
            return obj;
        }
        try {
            JSONObject jSONObject2 = new JSONObject((String) obj);
            for (Map.Entry entry4 : map.entrySet()) {
                jSONObject2.put((String) entry4.getKey(), entry4.getValue());
            }
            string = jSONObject2.toString();
        } catch (Throwable th) {
            string = new ᛴᲇᛴᛶ(th);
        }
        return !(string instanceof ᛴᲇᛴᛶ) ? string : obj;
    }

    public static boolean ᛸᛲᛵᲁ(Uri uri) {
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(uri != null ? uri.getQueryParameter(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861137192620032L)) : null, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861171552358400L))) {
            return true;
        }
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(uri != null ? uri.getQueryParameter(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861308991311872L)) : null, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861347646017536L));
    }

    public static ᛳᲀᛳᛵ ᲁᲈᛳᛸ(LinkedHashSet linkedHashSet) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-859247407009792L);
        return new ᛳᲀᛳᛵ(linkedHashSet.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-859277471780864L)), linkedHashSet.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-859367666094080L)), linkedHashSet.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-859449270472704L)));
    }

    public static Object ᲁᲈᲁᛶ(Object obj, ᛳᲀᛳᛵ r6) throws JSONException {
        Object objValueOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (r6.ᲈᛵᲇᛶ) {
            linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862846589603840L), 1);
            linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862966848688128L), 1);
        }
        if (r6.ᲇᛲᛲᛳ) {
            linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-863057043001344L), 1);
        }
        Object obj2 = ᛷᲈᛸᲀ(obj, linkedHashMap);
        boolean z = obj2 instanceof JSONObject;
        ᛳᛱᲇᛴ r1 = ᛶᛴᛵᲁ;
        if (z) {
            JSONObject jSONObject = (JSONObject) obj2;
            if (!jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-863155827249152L))) {
                return obj2;
            }
            jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-863280381300736L), r1.ᛸᛳᛱᛷ(jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-863404935352320L)), r6));
            return obj2;
        }
        if (!(obj2 instanceof Map)) {
            if (!(obj2 instanceof String)) {
                return obj2;
            }
            try {
                objValueOf = String.valueOf(ᲁᲈᲁᛶ(new JSONObject((String) obj2), r6));
            } catch (Throwable th) {
                objValueOf = new ᛴᲇᛴᛶ(th);
            }
            return !(objValueOf instanceof ᛴᲇᛴᛶ) ? objValueOf : obj2;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map map = (Map) obj2;
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap2.put(entry.getKey(), entry.getValue());
        }
        if (map.containsKey(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-863529489403904L))) {
            linkedHashMap2.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-863654043455488L), r1.ᛸᛳᛱᛷ(map.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-863778597507072L)), r6));
        }
        return linkedHashMap2;
    }

    public static final boolean ᲇᛲᛲᛳ(Object obj, String str) {
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).has(str);
        }
        if (obj instanceof Map) {
            return ((Map) obj).containsKey(str);
        }
        return false;
    }

    public static /* synthetic */ Object ᲈᛵᲇᛶ(ᛳᛱᲇᛴ r1, Object obj, boolean z) {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        r1.getClass();
        return ᛶᛴᛵᲁ(obj, z, identityHashMap, 0);
    }

    public final Object ᛸᛳᛱᛷ(Object obj, ᛳᲀᛳᛵ r11) throws JSONException {
        Object string;
        boolean z = obj instanceof JSONObject;
        ᛳᛱᲇᛴ r6 = ᛶᛴᛵᲁ;
        if (z) {
            Object obj2 = ᲈᛵᲇᛶ(this, obj, false);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-863903151558656L);
            JSONObject jSONObject = (JSONObject) obj2;
            Object objOpt = jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864431432536064L));
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864495857045504L);
            r6.getClass();
            jSONObject.put(str, ᛲᛲᛸᲈ(objOpt, r11, true));
            return jSONObject;
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof String)) {
                return obj;
            }
            try {
                JSONObject jSONObject2 = new JSONObject((String) obj);
                Object objOpt2 = jSONObject2.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864431432536064L));
                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864495857045504L);
                r6.getClass();
                jSONObject2.put(str2, ᛲᛲᛸᲈ(objOpt2, r11, true));
                string = jSONObject2.toString();
            } catch (Throwable th) {
                string = new ᛴᲇᛴᛶ(th);
            }
            return !(string instanceof ᛴᲇᛴᛶ) ? string : obj;
        }
        Object obj3 = ᲈᛵᲇᛶ(this, obj, false);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864147964694528L);
        Map map = (Map) obj3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864560281554944L);
        Object obj4 = map.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864624706064384L));
        r6.getClass();
        linkedHashMap.put(str3, ᛲᛲᛸᲈ(obj4, r11, false));
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007a  */
    /* JADX WARN: Code duplicated, block: B:21:0x008b  */
    /* JADX WARN: Code duplicated, block: B:23:0x008f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00df  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:37:0x012c  */
    /* JADX WARN: Code duplicated, block: B:39:0x014d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0151  */
    /* JADX WARN: Code duplicated, block: B:44:0x0166 A[LOOP:0: B:42:0x0160->B:44:0x0166, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x017a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0194  */
    /* JADX WARN: Code duplicated, block: B:51:0x01af  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:60:0x0217  */
    public final Object ᲀᛵᛵᲁ(Object obj, ᛳᲀᛳᛵ r11, boolean z) throws JSONException {
        Object obj2;
        boolean z2;
        ᛳᛱᲇᛴ r2;
        LinkedHashMap linkedHashMap;
        boolean zContainsKey;
        Object obj3;
        JSONObject jSONObject;
        Object objOpt;
        boolean z3 = r11.ᛶᛴᛵᲁ();
        boolean z4 = r11.ᲇᛲᛲᛳ;
        boolean z5 = r11.ᲈᛵᲇᛶ;
        Object obj4 = obj;
        if (!z3) {
            if (z) {
                boolean z6 = ᲇᛲᛲᛳ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864951123578880L));
                obj4 = obj;
                if (z6) {
                    if (ᲇᛲᛲᛳ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864989778284544L)) || ᲇᛲᛲᛳ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865037022924800L)) || ᲇᛲᛲᛳ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865092857499648L)) || ᲇᛲᛲᛳ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865110037368832L)) || ᲇᛲᛲᛳ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865127217238016L))) {
                        obj2 = ᲈᛵᲇᛶ(this, obj, r11.ᛶᛴᛵᲁ);
                        z2 = obj2 instanceof JSONObject;
                        r2 = ᛶᛴᛵᲁ;
                        if (z2) {
                            jSONObject = (JSONObject) obj2;
                            if (z5) {
                                jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861416365494272L), 1);
                                jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861583869218816L), 1);
                            }
                            if (z4) {
                                jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861704128303104L), 1);
                            }
                            if (jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861802912550912L))) {
                                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861820092420096L);
                                objOpt = jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861837272289280L));
                                r2.getClass();
                                if (z5) {
                                    objOpt = ᛷᲈᛸᲀ(objOpt, Collections.singletonMap(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862756395290624L), 1));
                                }
                                jSONObject.put(str, objOpt);
                            }
                            if (jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861854452158464L))) {
                                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861893106864128L);
                                Object objOpt2 = jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861931761569792L));
                                r2.getClass();
                                jSONObject.put(str2, ᲁᲈᲁᛶ(objOpt2, r11));
                            }
                            if (jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861970416275456L))) {
                                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862009070981120L);
                                Object objOpt3 = jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862047725686784L));
                                r2.getClass();
                                jSONObject.put(str3, ᲁᲈᲁᛶ(objOpt3, r11));
                            }
                            return jSONObject;
                        }
                        obj4 = obj;
                        if (obj2 instanceof Map) {
                            linkedHashMap = new LinkedHashMap();
                            for (Map.Entry entry : ((Map) obj2).entrySet()) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                            if (z5) {
                                linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862086380392448L), 1);
                                linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862253884116992L), 1);
                            }
                            if (z4) {
                                linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862374143201280L), 1);
                            }
                            if (linkedHashMap.containsKey(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862472927449088L))) {
                                String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862490107318272L);
                                obj3 = linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862507287187456L));
                                r2.getClass();
                                if (z5) {
                                    obj3 = ᛷᲈᛸᲀ(obj3, Collections.singletonMap(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862756395290624L), 1));
                                }
                                linkedHashMap.put(str4, obj3);
                            }
                            if (linkedHashMap.containsKey(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862524467056640L))) {
                                String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862563121762304L);
                                Object obj5 = linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862601776467968L));
                                r2.getClass();
                                linkedHashMap.put(str5, ᲁᲈᲁᛶ(obj5, r11));
                            }
                            zContainsKey = linkedHashMap.containsKey(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862640431173632L));
                            obj4 = linkedHashMap;
                            if (zContainsKey) {
                                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862679085879296L);
                                Object obj6 = linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862717740584960L));
                                r2.getClass();
                                linkedHashMap.put(str6, ᲁᲈᲁᛶ(obj6, r11));
                                obj4 = linkedHashMap;
                            }
                        }
                    } else {
                        boolean z7 = ᲇᛲᛲᛳ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865178756845568L));
                        obj4 = obj;
                        if (z7) {
                            obj2 = ᲈᛵᲇᛶ(this, obj, r11.ᛶᛴᛵᲁ);
                            z2 = obj2 instanceof JSONObject;
                            r2 = ᛶᛴᛵᲁ;
                            if (z2) {
                                jSONObject = (JSONObject) obj2;
                                if (z5) {
                                    jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861416365494272L), 1);
                                    jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861583869218816L), 1);
                                }
                                if (z4) {
                                    jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861704128303104L), 1);
                                }
                                if (jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861802912550912L))) {
                                    String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861820092420096L);
                                    objOpt = jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861837272289280L));
                                    r2.getClass();
                                    if (z5) {
                                        objOpt = ᛷᲈᛸᲀ(objOpt, Collections.singletonMap(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862756395290624L), 1));
                                    }
                                    jSONObject.put(str7, objOpt);
                                }
                                if (jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861854452158464L))) {
                                    String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861893106864128L);
                                    Object objOpt4 = jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861931761569792L));
                                    r2.getClass();
                                    jSONObject.put(str8, ᲁᲈᲁᛶ(objOpt4, r11));
                                }
                                if (jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861970416275456L))) {
                                    String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862009070981120L);
                                    Object objOpt5 = jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862047725686784L));
                                    r2.getClass();
                                    jSONObject.put(str9, ᲁᲈᲁᛶ(objOpt5, r11));
                                }
                                return jSONObject;
                            }
                            obj4 = obj;
                            if (obj2 instanceof Map) {
                                linkedHashMap = new LinkedHashMap();
                                while (r9.hasNext()) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                                if (z5) {
                                    linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862086380392448L), 1);
                                    linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862253884116992L), 1);
                                }
                                if (z4) {
                                    linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862374143201280L), 1);
                                }
                                if (linkedHashMap.containsKey(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862472927449088L))) {
                                    String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862490107318272L);
                                    obj3 = linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862507287187456L));
                                    r2.getClass();
                                    if (z5) {
                                        obj3 = ᛷᲈᛸᲀ(obj3, Collections.singletonMap(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862756395290624L), 1));
                                    }
                                    linkedHashMap.put(str10, obj3);
                                }
                                if (linkedHashMap.containsKey(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862524467056640L))) {
                                    String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862563121762304L);
                                    Object obj7 = linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862601776467968L));
                                    r2.getClass();
                                    linkedHashMap.put(str11, ᲁᲈᲁᛶ(obj7, r11));
                                }
                                zContainsKey = linkedHashMap.containsKey(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862640431173632L));
                                obj4 = linkedHashMap;
                                if (zContainsKey) {
                                    String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862679085879296L);
                                    Object obj8 = linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862717740584960L));
                                    r2.getClass();
                                    linkedHashMap.put(str12, ᲁᲈᲁᛶ(obj8, r11));
                                    obj4 = linkedHashMap;
                                }
                            }
                        }
                    }
                }
            } else {
                obj2 = ᲈᛵᲇᛶ(this, obj, r11.ᛶᛴᛵᲁ);
                z2 = obj2 instanceof JSONObject;
                r2 = ᛶᛴᛵᲁ;
                if (z2) {
                    jSONObject = (JSONObject) obj2;
                    if (z5) {
                        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861416365494272L), 1);
                        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861583869218816L), 1);
                    }
                    if (z4) {
                        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861704128303104L), 1);
                    }
                    if (jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861802912550912L))) {
                        String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861820092420096L);
                        objOpt = jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861837272289280L));
                        r2.getClass();
                        if (z5) {
                            objOpt = ᛷᲈᛸᲀ(objOpt, Collections.singletonMap(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862756395290624L), 1));
                        }
                        jSONObject.put(str13, objOpt);
                    }
                    if (jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861854452158464L))) {
                        String str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861893106864128L);
                        Object objOpt6 = jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861931761569792L));
                        r2.getClass();
                        jSONObject.put(str14, ᲁᲈᲁᛶ(objOpt6, r11));
                    }
                    if (jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-861970416275456L))) {
                        String str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862009070981120L);
                        Object objOpt7 = jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862047725686784L));
                        r2.getClass();
                        jSONObject.put(str15, ᲁᲈᲁᛶ(objOpt7, r11));
                    }
                    return jSONObject;
                }
                obj4 = obj;
                if (obj2 instanceof Map) {
                    linkedHashMap = new LinkedHashMap();
                    while (r9.hasNext()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                    if (z5) {
                        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862086380392448L), 1);
                        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862253884116992L), 1);
                    }
                    if (z4) {
                        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862374143201280L), 1);
                    }
                    if (linkedHashMap.containsKey(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862472927449088L))) {
                        String str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862490107318272L);
                        obj3 = linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862507287187456L));
                        r2.getClass();
                        if (z5) {
                            obj3 = ᛷᲈᛸᲀ(obj3, Collections.singletonMap(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862756395290624L), 1));
                        }
                        linkedHashMap.put(str16, obj3);
                    }
                    if (linkedHashMap.containsKey(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862524467056640L))) {
                        String str17 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862563121762304L);
                        Object obj9 = linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862601776467968L));
                        r2.getClass();
                        linkedHashMap.put(str17, ᲁᲈᲁᛶ(obj9, r11));
                    }
                    zContainsKey = linkedHashMap.containsKey(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862640431173632L));
                    obj4 = linkedHashMap;
                    if (zContainsKey) {
                        String str18 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862679085879296L);
                        Object obj10 = linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862717740584960L));
                        r2.getClass();
                        linkedHashMap.put(str18, ᲁᲈᲁᛶ(obj10, r11));
                        obj4 = linkedHashMap;
                    }
                }
            }
        }
        return obj4;
    }

    public final Map ᲇᛸᛵᛶ(Map map, ᛳᲀᛳᛵ r7) throws JSONException {
        Object obj = 1;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-859676903739392L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-859702673543168L);
        boolean z = r7.ᲇᛲᛲᛳ;
        if (!r7.ᛶᛴᛵᲁ()) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-859565234589696L);
            Object obj2 = ᲀᛵᛵᲁ(map, r7, false);
            Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
            if (map2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (r7.ᛶᛴᛵᲁ) {
                    linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-859745623216128L), ᛶᛳᛲᲇ.ᛴᛱᛲᛵ);
                    for (String str : ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-859797162823680L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-859857292365824L))) {
                        if (map2.containsKey(str)) {
                            linkedHashMap.put(str, map2.get(str));
                        }
                    }
                }
                if (r7.ᲈᛵᲇᛶ) {
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-859938896744448L);
                    Object obj3 = map2.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-860106400468992L));
                    if (obj3 == null) {
                        obj3 = obj;
                    }
                    linkedHashMap.put(str2, obj3);
                    String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-860273904193536L);
                    Object obj4 = map2.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-860394163277824L));
                    if (obj4 == null) {
                        obj4 = obj;
                    }
                    linkedHashMap.put(str3, obj4);
                }
                if (z) {
                    String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-860514422362112L);
                    Object obj5 = map2.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-860613206609920L));
                    linkedHashMap.put(str4, obj5 != null ? obj5 : 1);
                }
                if (map2.containsKey(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-860711990857728L))) {
                    linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-860750645563392L), map2.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-860789300269056L)));
                }
                if (z && map2.containsKey(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-860827954974720L))) {
                    linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-860866609680384L), map2.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-860905264386048L)));
                }
                return linkedHashMap;
            }
        }
        return ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
    }
}
