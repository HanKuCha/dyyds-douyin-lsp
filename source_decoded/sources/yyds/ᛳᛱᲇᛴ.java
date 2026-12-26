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
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛱᲇᛴ {
    public static final ᛳᛱᲇᛴ ᛶᛴᛵᲁ = new ᛳᛱᲇᛴ();
    public static final List ᲈᛵᲇᛶ = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ("abParams", "settings", "biz", "historyData", "history_array", "history_array_size");

    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [yyds.ᛶᛳᛲᲇ] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.ArrayList] */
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
            linkedHashSet.add("history");
        }
        if (r11.ᲈᛵᲇᛶ) {
            linkedHashSet.add("guessSearch");
        }
        if (r11.ᲇᛲᛲᛳ) {
            linkedHashSet.add("billboard");
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList(linkedHashSet.size() + arrayList.size());
        for (Object obj3 : arrayList) {
            ᛳᛱᲇᛴ r5 = ᛶᛴᛵᲁ;
            r5.getClass();
            String str = null;
            if (obj3 instanceof JSONObject) {
                String strOptString = ((JSONObject) obj3).optString("key");
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString)) {
                    str = strOptString;
                }
            } else if (obj3 instanceof Map) {
                Object obj4 = ((Map) obj3).get("key");
                if (obj4 instanceof String) {
                    str = (String) obj4;
                }
            }
            if (str != null) {
                hashSet.add(str);
                if (linkedHashSet.contains(str)) {
                    obj2 = ᛷᲈᛸᲀ(obj3, Collections.singletonMap("show", Boolean.FALSE));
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
                objPut = new JSONObject().put("key", str2).put("show", false);
            } else {
                ᲇᲀᛶᛲ[] r12 = {new ᲇᲀᛶᛲ("key", str2), new ᲇᲀᛶᛲ("show", Boolean.FALSE)};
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

    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0115  */
    /* JADX WARN: Code duplicated, block: B:61:0x0121  */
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
                for (String str : ᲇᛸᛴᲇ.ᛷᲇᛲᛷ(new ᛲᛵᛳᲇ(new ᛵᛴᛲᛷ(jSONObject2.keys(), (byte) 4)))) {
                    if (z) {
                        r7.getClass();
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865522354229248L)) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-865573893836800L))) {
                            jSONArray2 = new JSONArray();
                        } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, "history_array_size")) {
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
                    } else if (z || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(key, "history_array_size")) {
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
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(uri != null ? uri.getQueryParameter("channel") : null, "fe_lynx_main_search_transfer_v2")) {
            return true;
        }
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(uri != null ? uri.getQueryParameter("bdhm_bid") : null, "search_transfer");
    }

    public static Object ᲁᲈᲁᛶ(Object obj, ᛳᲀᛳᛵ r6) throws JSONException {
        Object objValueOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (r6.ᲈᛵᲇᛶ) {
            linkedHashMap.put("disable_guess_search_module", 1);
            linkedHashMap.put("st_hide_suggest_word", 1);
        }
        if (r6.ᲇᛲᛲᛳ) {
            linkedHashMap.put("middle_page_rank_close", 1);
        }
        Object obj2 = ᛷᲈᛸᲀ(obj, linkedHashMap);
        boolean z = obj2 instanceof JSONObject;
        ᛳᛱᲇᛴ r1 = ᛶᛴᛵᲁ;
        if (z) {
            JSONObject jSONObject = (JSONObject) obj2;
            if (!jSONObject.has("search_transfer_v2_page_conf")) {
                return obj2;
            }
            jSONObject.put("search_transfer_v2_page_conf", r1.ᛸᛳᛱᛷ(jSONObject.opt("search_transfer_v2_page_conf"), r6));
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
        if (map.containsKey("search_transfer_v2_page_conf")) {
            linkedHashMap2.put("search_transfer_v2_page_conf", r1.ᛸᛳᛱᛷ(map.get("search_transfer_v2_page_conf"), r6));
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
            JSONObject jSONObject = (JSONObject) ᲈᛵᲇᛶ(this, obj, false);
            Object objOpt = jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864431432536064L));
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-864495857045504L);
            r6.getClass();
            jSONObject.put(str, ᛲᛲᛸᲈ(objOpt, r11, true));
            return jSONObject;
        }
        if (obj instanceof Map) {
            Map map = (Map) ᲈᛵᲇᛶ(this, obj, false);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            Object obj2 = map.get("pageComponents");
            r6.getClass();
            linkedHashMap.put("pageComponents", ᛲᛲᛸᲈ(obj2, r11, false));
            return linkedHashMap;
        }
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

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1 A[LOOP:0: B:42:0x00db->B:44:0x00e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x011b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0132  */
    /* JADX WARN: Code duplicated, block: B:60:0x014c  */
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
                boolean z6 = ᲇᛲᛲᛳ(obj, "settings");
                obj4 = obj;
                if (z6) {
                    if (ᲇᛲᛲᛳ(obj, "enter_from") || ᲇᛲᛲᛳ(obj, "search_style") || ᲇᛲᛲᛳ(obj, "biz") || ᲇᛲᛲᛳ(obj, "log") || ᲇᛲᛲᛳ(obj, "historyData")) {
                        obj2 = ᲈᛵᲇᛶ(this, obj, r11.ᛶᛴᛵᲁ);
                        z2 = obj2 instanceof JSONObject;
                        r2 = ᛶᛴᛵᲁ;
                        if (z2) {
                            jSONObject = (JSONObject) obj2;
                            if (z5) {
                                jSONObject.put("BizDowngradeSearchMiddleGuessYouSearch", 1);
                                jSONObject.put("disable_guess_search_module", 1);
                            }
                            if (z4) {
                                jSONObject.put("middle_page_rank_close", 1);
                            }
                            if (jSONObject.has("biz")) {
                                objOpt = jSONObject.opt("biz");
                                r2.getClass();
                                if (z5) {
                                    objOpt = ᛷᲈᛸᲀ(objOpt, Collections.singletonMap(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862756395290624L), 1));
                                }
                                jSONObject.put("biz", objOpt);
                            }
                            if (jSONObject.has("settings")) {
                                Object objOpt2 = jSONObject.opt("settings");
                                r2.getClass();
                                jSONObject.put("settings", ᲁᲈᲁᛶ(objOpt2, r11));
                            }
                            if (jSONObject.has("abParams")) {
                                Object objOpt3 = jSONObject.opt("abParams");
                                r2.getClass();
                                jSONObject.put("abParams", ᲁᲈᲁᛶ(objOpt3, r11));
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
                                linkedHashMap.put("BizDowngradeSearchMiddleGuessYouSearch", 1);
                                linkedHashMap.put("disable_guess_search_module", 1);
                            }
                            if (z4) {
                                linkedHashMap.put("middle_page_rank_close", 1);
                            }
                            if (linkedHashMap.containsKey("biz")) {
                                obj3 = linkedHashMap.get("biz");
                                r2.getClass();
                                if (z5) {
                                    obj3 = ᛷᲈᛸᲀ(obj3, Collections.singletonMap(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862756395290624L), 1));
                                }
                                linkedHashMap.put("biz", obj3);
                            }
                            if (linkedHashMap.containsKey("settings")) {
                                Object obj5 = linkedHashMap.get("settings");
                                r2.getClass();
                                linkedHashMap.put("settings", ᲁᲈᲁᛶ(obj5, r11));
                            }
                            zContainsKey = linkedHashMap.containsKey("abParams");
                            obj4 = linkedHashMap;
                            if (zContainsKey) {
                                Object obj6 = linkedHashMap.get("abParams");
                                r2.getClass();
                                linkedHashMap.put("abParams", ᲁᲈᲁᛶ(obj6, r11));
                                obj4 = linkedHashMap;
                            }
                        }
                    } else {
                        boolean z7 = ᲇᛲᛲᛳ(obj, "search_middle_na_timming_enable");
                        obj4 = obj;
                        if (z7) {
                            obj2 = ᲈᛵᲇᛶ(this, obj, r11.ᛶᛴᛵᲁ);
                            z2 = obj2 instanceof JSONObject;
                            r2 = ᛶᛴᛵᲁ;
                            if (z2) {
                                jSONObject = (JSONObject) obj2;
                                if (z5) {
                                    jSONObject.put("BizDowngradeSearchMiddleGuessYouSearch", 1);
                                    jSONObject.put("disable_guess_search_module", 1);
                                }
                                if (z4) {
                                    jSONObject.put("middle_page_rank_close", 1);
                                }
                                if (jSONObject.has("biz")) {
                                    objOpt = jSONObject.opt("biz");
                                    r2.getClass();
                                    if (z5) {
                                        objOpt = ᛷᲈᛸᲀ(objOpt, Collections.singletonMap(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862756395290624L), 1));
                                    }
                                    jSONObject.put("biz", objOpt);
                                }
                                if (jSONObject.has("settings")) {
                                    Object objOpt4 = jSONObject.opt("settings");
                                    r2.getClass();
                                    jSONObject.put("settings", ᲁᲈᲁᛶ(objOpt4, r11));
                                }
                                if (jSONObject.has("abParams")) {
                                    Object objOpt5 = jSONObject.opt("abParams");
                                    r2.getClass();
                                    jSONObject.put("abParams", ᲁᲈᲁᛶ(objOpt5, r11));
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
                                    linkedHashMap.put("BizDowngradeSearchMiddleGuessYouSearch", 1);
                                    linkedHashMap.put("disable_guess_search_module", 1);
                                }
                                if (z4) {
                                    linkedHashMap.put("middle_page_rank_close", 1);
                                }
                                if (linkedHashMap.containsKey("biz")) {
                                    obj3 = linkedHashMap.get("biz");
                                    r2.getClass();
                                    if (z5) {
                                        obj3 = ᛷᲈᛸᲀ(obj3, Collections.singletonMap(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862756395290624L), 1));
                                    }
                                    linkedHashMap.put("biz", obj3);
                                }
                                if (linkedHashMap.containsKey("settings")) {
                                    Object obj7 = linkedHashMap.get("settings");
                                    r2.getClass();
                                    linkedHashMap.put("settings", ᲁᲈᲁᛶ(obj7, r11));
                                }
                                zContainsKey = linkedHashMap.containsKey("abParams");
                                obj4 = linkedHashMap;
                                if (zContainsKey) {
                                    Object obj8 = linkedHashMap.get("abParams");
                                    r2.getClass();
                                    linkedHashMap.put("abParams", ᲁᲈᲁᛶ(obj8, r11));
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
                        jSONObject.put("BizDowngradeSearchMiddleGuessYouSearch", 1);
                        jSONObject.put("disable_guess_search_module", 1);
                    }
                    if (z4) {
                        jSONObject.put("middle_page_rank_close", 1);
                    }
                    if (jSONObject.has("biz")) {
                        objOpt = jSONObject.opt("biz");
                        r2.getClass();
                        if (z5) {
                            objOpt = ᛷᲈᛸᲀ(objOpt, Collections.singletonMap(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862756395290624L), 1));
                        }
                        jSONObject.put("biz", objOpt);
                    }
                    if (jSONObject.has("settings")) {
                        Object objOpt6 = jSONObject.opt("settings");
                        r2.getClass();
                        jSONObject.put("settings", ᲁᲈᲁᛶ(objOpt6, r11));
                    }
                    if (jSONObject.has("abParams")) {
                        Object objOpt7 = jSONObject.opt("abParams");
                        r2.getClass();
                        jSONObject.put("abParams", ᲁᲈᲁᛶ(objOpt7, r11));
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
                        linkedHashMap.put("BizDowngradeSearchMiddleGuessYouSearch", 1);
                        linkedHashMap.put("disable_guess_search_module", 1);
                    }
                    if (z4) {
                        linkedHashMap.put("middle_page_rank_close", 1);
                    }
                    if (linkedHashMap.containsKey("biz")) {
                        obj3 = linkedHashMap.get("biz");
                        r2.getClass();
                        if (z5) {
                            obj3 = ᛷᲈᛸᲀ(obj3, Collections.singletonMap(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-862756395290624L), 1));
                        }
                        linkedHashMap.put("biz", obj3);
                    }
                    if (linkedHashMap.containsKey("settings")) {
                        Object obj9 = linkedHashMap.get("settings");
                        r2.getClass();
                        linkedHashMap.put("settings", ᲁᲈᲁᛶ(obj9, r11));
                    }
                    zContainsKey = linkedHashMap.containsKey("abParams");
                    obj4 = linkedHashMap;
                    if (zContainsKey) {
                        Object obj10 = linkedHashMap.get("abParams");
                        r2.getClass();
                        linkedHashMap.put("abParams", ᲁᲈᲁᛶ(obj10, r11));
                        obj4 = linkedHashMap;
                    }
                }
            }
        }
        return obj4;
    }

    public final Map ᲇᛸᛵᛶ(Map map, ᛳᲀᛳᛵ r7) throws JSONException {
        Object obj = 1;
        boolean z = r7.ᲇᛲᛲᛳ;
        if (!r7.ᛶᛴᛵᲁ()) {
            Object obj2 = ᲀᛵᛵᲁ(map, r7, false);
            Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
            if (map2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (r7.ᛶᛴᛵᲁ) {
                    linkedHashMap.put("historyData", ᛶᛳᛲᲇ.ᛴᛱᛲᛵ);
                    for (String str : ᛸᲁᛴᛵ.ᲈᛴᛱᲇ("history_array", "history_array_size")) {
                        if (map2.containsKey(str)) {
                            linkedHashMap.put(str, map2.get(str));
                        }
                    }
                }
                if (r7.ᲈᛵᲇᛶ) {
                    Object obj3 = map2.get("BizDowngradeSearchMiddleGuessYouSearch");
                    if (obj3 == null) {
                        obj3 = obj;
                    }
                    linkedHashMap.put("BizDowngradeSearchMiddleGuessYouSearch", obj3);
                    Object obj4 = map2.get("disable_guess_search_module");
                    if (obj4 == null) {
                        obj4 = obj;
                    }
                    linkedHashMap.put("disable_guess_search_module", obj4);
                }
                if (z) {
                    Object obj5 = map2.get("middle_page_rank_close");
                    linkedHashMap.put("middle_page_rank_close", obj5 != null ? obj5 : 1);
                }
                if (map2.containsKey("abParams")) {
                    linkedHashMap.put("abParams", map2.get("abParams"));
                }
                if (z && map2.containsKey("settings")) {
                    linkedHashMap.put("settings", map2.get("settings"));
                }
                return linkedHashMap;
            }
        }
        return ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
    }

    public static LinkedHashMap ᛴᛱᛲᛵ(Map map, Map map2) {
        ᛳᛱᲇᛴ r3;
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

    public static ᛳᲀᛳᛵ ᲁᲈᛳᛸ(LinkedHashSet linkedHashSet) {
        return new ᛳᲀᛳᛵ(linkedHashSet.contains("intermediate.history"), linkedHashSet.contains("intermediate.guess"), linkedHashSet.contains("intermediate.hot"));
    }
}
