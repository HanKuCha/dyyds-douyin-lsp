package yyds;

import android.content.Context;
import android.os.Looper;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛴ {
    public static final ᲈᛴ ᛶᛴᛵᲁ = new ᲈᛴ();
    public static final Object ᲈᛵᲇᛶ = new Object();
    public static final ᲈᛶᛶᛳ ᲇᛲᛲᛳ = new ᲈᛶᛶᛳ();

    public static ᲇᛱᛳᛶ ᛶᛲᲁᲀ(Context context) {
        try {
            ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
            if (ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context)) {
                return new ᲇᛱᛳᛶ(ᛸᛶᛴᛶ.ᲇᛲᛲᛳ(context), ᛸᛶᛴᛶ.ᛸᛲᛵᲁ(context), ᛸᛶᛴᛶ.ᛶᛴᛵᲁ(context));
            }
            return null;
        } catch (Exception e) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("创建WebDav实例失败", e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x022b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0243  */
    public static ᲁᲈᲈᛴ ᛶᛴᛵᲁ(JSONObject jSONObject) throws Throwable {
        ArrayList arrayList;
        Object objOpt;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        for (ᛵᲇᲈᛳ r1 : ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(ᲈᲀᲈᲀ.ᲇᛸᛵᛶ.values())) {
            if (jSONObject.has(r1.ᛶᛴᛵᲁ) && !jSONObject.isNull(r1.ᛶᛴᛵᲁ)) {
                ᲁᛱᲀᲈ r3 = r1.ᛸᛲᛵᲁ;
                ᲈᛴ r4 = ᛶᛴᛵᲁ;
                String str = r1.ᛶᛴᛵᲁ;
                Object obj = r1.ᲈᛵᲇᛶ;
                r4.getClass();
                if (obj instanceof String) {
                    objOpt = jSONObject.optString(str, (String) obj);
                } else if (obj instanceof Boolean) {
                    objOpt = Boolean.valueOf(jSONObject.optBoolean(str, ((Boolean) obj).booleanValue()));
                } else if (obj instanceof Integer) {
                    objOpt = Integer.valueOf(jSONObject.optInt(str, ((Number) obj).intValue()));
                } else if (obj instanceof Long) {
                    objOpt = Long.valueOf(jSONObject.optLong(str, ((Number) obj).longValue()));
                } else if (obj instanceof Float) {
                    objOpt = Float.valueOf((float) jSONObject.optDouble(str, ((Number) obj).floatValue()));
                } else if (obj instanceof Set) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : (Iterable) obj) {
                        if (obj2 instanceof String) {
                            arrayList2.add(obj2);
                        }
                    }
                    Set set = ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(arrayList2);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
                    if (jSONArrayOptJSONArray != null) {
                        ᲁᛷᛱᛷ r2 = new ᲁᛷᛱᛷ();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i);
                            if (strOptString.length() <= 0) {
                                strOptString = null;
                            }
                            if (strOptString != null) {
                                r2.add(strOptString);
                            }
                        }
                        objOpt = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(ᛷᛵᛷᛳ.ᛴᛱᛲᛵ(r2));
                    } else if (jSONObject.has(str)) {
                        List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(jSONObject.optString(str), new String[]{","}, 6);
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : list) {
                            if (((String) obj3).length() > 0) {
                                arrayList3.add(obj3);
                            }
                        }
                        objOpt = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(arrayList3);
                    } else {
                        objOpt = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(set);
                    }
                } else {
                    objOpt = jSONObject.opt(str);
                }
                r3.ᲁᲈᲁᛶ(objOpt);
            }
        }
        ᛷᛷᛵᛶ r13 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
        ArrayList arrayList4 = new ArrayList();
        EnumMap enumMap = new EnumMap(ᲇᲈᲁᲈ.class);
        for (ᲇᲈᲁᲈ r5 : ᲇᲈᲁᲈ.ᛵᛷᛶ) {
            ᛷᛷᛵᛶ r6 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
            synchronized (ᛷᛷᛵᛶ.ᲇᛲᛲᛳ[r5.ordinal()]) {
                long[] jArr = ᛷᛷᛵᛶ.ᛸᛲᛵᲁ;
                int iOrdinal = r5.ordinal();
                jArr[iOrdinal] = jArr[iOrdinal] + 1;
                String str2 = ᛷᛷᛵᛶ.ᛸᛳᛶᲁ(r5);
                ᛱᲁᛱᛱ r7 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) ? null : ᛷᛷᛵᛶ.ᲁᲈᲁᛶ(str2);
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) && r7 == null) {
                    ᛷᛷᛵᛶ.ᛸᛴᲈᛳ(r5, "");
                    arrayList4.add(r5);
                }
                String str3 = ᛷᛷᛵᛶ.ᛵᛷᛶ();
                ᛷᛷᛵᛶ.ᲈᛴᛱᲇ(r5, str3);
                enumMap.put(r5, new ᛶᲈᲇᛵ(str3, r7));
            }
        }
        synchronized (ᛷᛷᛵᛶ.ᲈᛵᲇᛶ) {
            EnumMap enumMap2 = ᛷᛷᛵᛶ.ᲇᛸᛵᛶ;
            enumMap2.clear();
            enumMap2.putAll(enumMap);
            ᛷᛷᛵᛶ.ᛴᛱᛲᛵ.clear();
        }
        ᛷᲀᛴᛱ r8 = new ᛷᲀᛴᛱ(ᲇᲈᲁᲈ.ᛵᛷᛶ, (byte) 9);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), Looper.getMainLooper())) {
            r8.ᲈᛵᲇᛶ();
        } else {
            ᛷᛷᛵᛶ.ᛸᛳᛱᛷ.post(new ᛵᲈᛸᛱ(r8, (byte) 1));
        }
        ᲁᲈᲈᛴ r0 = new ᲁᲈᲈᛴ(arrayList4);
        ᲈᛱᛱᛱ r14 = ᲈᛱᛱᛱ.ᛶᛴᛵᲁ;
        synchronized (r14) {
            LinkedHashMap linkedHashMap = r14.ᲈᛵᲇᛶ();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            arrayList = new ArrayList();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str4 = (String) entry.getKey();
                ᛸᛱᛳᛱ r9 = (ᛸᛱᛳᛱ) entry.getValue();
                String str5 = r9.ᛶᛴᛵᲁ;
                ᲈᛱᛱᛱ r10 = ᲈᛱᛱᛱ.ᛶᛴᛵᲁ;
                if (ᲈᛱᛱᛱ.ᲁᲈᲁᛶ(str5)) {
                    ᛷᛷᛵᛶ r11 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630282700460032L);
                    if (ᛷᛷᛵᛶ.ᲁᲈᲁᛶ(str5) == null) {
                        str5 = null;
                    }
                } else {
                    str5 = null;
                }
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = r9.ᲈᛵᲇᛶ;
                if (ᲈᛱᛱᛱ.ᲁᲈᲁᛶ(str6)) {
                    ᛷᛷᛵᛶ r12 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630282700460032L);
                    if (ᛷᛷᛵᛶ.ᲁᲈᲁᛶ(str6) == null) {
                        str6 = null;
                    }
                } else {
                    str6 = null;
                }
                if (str6 == null) {
                    str6 = "";
                }
                if (!str5.equals(r9.ᛶᛴᛵᲁ) || !str6.equals(r9.ᲈᛵᲇᛶ)) {
                    arrayList.add(str4);
                }
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5) || !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6)) {
                    linkedHashMap2.put(str4, new ᛸᛱᛳᛱ(str5, str6));
                }
            }
            ᛷᛸᛵᛴ r15 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
            ᲈᛱᛱᛱ r16 = ᲈᛱᛱᛱ.ᛶᛴᛵᲁ;
            String str7 = ᲈᛱᛱᛱ.ᛸᛲᛵᲁ(linkedHashMap2);
            r15.getClass();
            ᛷᛸᛵᛴ.ᲈᲇᛳᛴ(str7);
            ᲈᛱᛱᛱ.ᲁᲈᲁᛶ = linkedHashMap2;
            ᲈᛱᛱᛱ.ᛲᛲᛸᲈ = ᛷᛸᛵᛴ.ᲇᛳᛸᛱ();
            ᲈᛱᛱᛱ.ᲈᛵᲇᛶ.clear();
            ᲈᛱᛱᛱ.ᲇᛲᛲᛳ.clear();
        }
        ᛳᛷᲁᲇ r17 = new ᛳᛷᲁᲇ(ᲈᛴᛱᛵ.ᛳᛱᲈᛳ(ᛱᛲᛷᲀ.ᛲᲀᛳᛶ(r14.ᲈᛵᲇᛶ().keySet(), arrayList)), (byte) 1);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), Looper.getMainLooper())) {
            r17.ᲈᛵᲇᛶ();
            return r0;
        }
        ᲈᛱᛱᛱ.ᛴᛱᛲᛵ.post(new ᛵᲈᛸᛱ(r17, (byte) 2));
        return r0;
    }

    public static Object ᛸᛳᛱᛷ(Context context, ᛸᛶᛶᛳ r5) {
        ᛳᛶᲈᲇ r0 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        return ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛵᛱᛲᛴ(context, null, (byte) 18), r5);
    }

    public static JSONObject ᲁᲈᲁᛶ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        for (ᛵᲇᲈᛳ r2 : ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(ᲈᲀᲈᲀ.ᲇᛸᛵᛶ.values())) {
            String str = r2.ᛶᛴᛵᲁ;
            Object objValueOf = r2.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ();
            ᛶᛴᛵᲁ.getClass();
            if (objValueOf instanceof Set) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Iterable) objValueOf).iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                objValueOf = jSONArray;
            } else if (objValueOf instanceof Float) {
                objValueOf = Double.valueOf(((Number) objValueOf).floatValue());
            }
            jSONObject.put(str, objValueOf);
        }
        jSONObject.put("backupTime", System.currentTimeMillis());
        jSONObject.put("backupVersion", "261223130608");
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛲᛲᛸᲈ(Context context, String str, String str2, ᲀᛶᛲᲀ r8) {
        ᲀᛶᛸᛱ r0;
        if (r8 instanceof ᲀᛶᛸᛱ) {
            r0 = (ᲀᛶᛸᛱ) r8;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲀᛶᛸᛱ(this, r8);
            }
        } else {
            r0 = new ᲀᛶᛸᛱ(this, r8);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛶᲈᲇ r4 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r5 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            ᛲᛱᲁᲈ r9 = new ᛲᛱᲁᲈ(context, str, str2, (ᛲᛲᛷ) null);
            r0.ᛷᲈᛸᲀ = 1;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r5, r9, r0);
            ᛱᲇᛶ r6 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r6) {
                return r6;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛴᛱᛲᛵ(Context context, ᲀᛶᛲᲀ r7) {
        ᛴᲀᛲᛱ r0;
        if (r7 instanceof ᛴᲀᛲᛱ) {
            r0 = (ᛴᲀᛲᛱ) r7;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛴᲀᛲᛱ(this, r7);
            }
        } else {
            r0 = new ᛴᲀᛲᛱ(this, r7);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 != 0) {
            if (i2 == 1) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        r0.ᛷᲈᛸᲀ = 1;
        Object obj2 = ᛲᛲᛸᲈ(context, "ward_data_before_restore.json", "恢复前插眼数据备份", r0);
        Object obj3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        return obj2 == obj3 ? obj3 : obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛵᛷᛶ(String str, String str2, String str3, ᲀᛶᛲᲀ r12) {
        ᛳᲈᛵᲁ r0;
        if (r12 instanceof ᛳᲈᛵᲁ) {
            r0 = (ᛳᲈᛵᲁ) r12;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛳᲈᛵᲁ(this, r12);
            }
        } else {
            r0 = new ᛳᲈᛵᲁ(this, r12);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛶᲈᲇ r8 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r9 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            ᛱᛸᛶᛸ r2 = new ᛱᛸᛶᛸ(str, str2, str3, null, (byte) 1);
            r0.ᛷᲈᛸᲀ = 1;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r9, r2, r0);
            ᛱᲇᛶ r10 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r10) {
                return r10;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛷᲈᛸᲀ(Context context, ᲀᛶᛲᲀ r6) {
        ᛳᛲᲈᛲ r0;
        if (r6 instanceof ᛳᛲᲈᛲ) {
            r0 = (ᛳᛲᲈᛲ) r6;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛳᛲᲈᛲ(this, r6);
            }
        } else {
            r0 = new ᛳᛲᲈᛲ(this, r6);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        ᛲᛲᛷ r1 = null;
        byte b = 1;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛶᲈᲇ r4 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r5 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            ᲁᛷᛵᲀ r7 = new ᲁᛷᛵᲀ(context, r1, b);
            r0.ᛷᲈᛸᲀ = 1;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r5, r7, r0);
            ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r8) {
                return r8;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛸᛲᛵᲁ(Context context, ᲀᛶᛲᲀ r6) {
        ᲇᲁᛶᛳ r0;
        if (r6 instanceof ᲇᲁᛶᛳ) {
            r0 = (ᲇᲁᛶᛳ) r6;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲇᲁᛶᛳ(this, r6);
            }
        } else {
            r0 = new ᲇᲁᛶᛳ(this, r6);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        ᛲᛲᛷ r1 = null;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛶᲈᲇ r4 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r5 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            ᲁᛷᛵᲀ r7 = new ᲁᛷᛵᲀ(context, r1, (byte) 0);
            r0.ᛷᲈᛸᲀ = 1;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r5, r7, r0);
            ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r8) {
                return r8;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object ᲀᛵᛵᲁ(ᲇᛱᛳᛶ r18, String str, String str2, long j, String str3, ᲀᛶᛲᲀ r24) {
        ᛶᛸᲈᛲ r1;
        String str4;
        long j2;
        Object obj;
        ᲇᛱᛳᛶ r9;
        String str5;
        String str6;
        if (r24 instanceof ᛶᛸᲈᛲ) {
            r1 = (ᛶᛸᲈᛲ) r24;
            int i = r1.ᲇᲈᛱᛵ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r1.ᲇᲈᛱᛵ = i - Integer.MIN_VALUE;
            } else {
                r1 = new ᛶᛸᲈᛲ(this, r24);
            }
        } else {
            r1 = new ᛶᛸᲈᛲ(this, r24);
        }
        Object obj2 = r1.ᲁᛱᲇᛳ;
        int i2 = r1.ᲇᲈᛱᛵ;
        ᛲᛲᛷ r10 = null;
        ᛱᲇᛶ r12 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            r1.ᛸᛳᛱᛷ = r18;
            r1.ᲀᛵᛵᲁ = str;
            r1.ᛷᲈᛸᲀ = str2;
            str4 = str3;
            r1.ᲁᲈᛳᛸ = str4;
            j2 = j;
            r1.ᛶᛲᲁᲀ = (int) j2;
            r1.ᲇᲈᛱᛵ = 1;
            r18.getClass();
            ᛳᛶᲈᲇ r2 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛷᛸᛳᲈ(r18, str2, str, r10, (byte) 1), r1);
            if (obj != r12) {
                r9 = r18;
                str5 = str;
                str6 = str2;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
                return obj2;
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j3 = r1.ᛶᛲᲁᲀ;
        String str7 = r1.ᲁᲈᛳᛸ;
        str6 = r1.ᛷᲈᛸᲀ;
        str5 = r1.ᲀᛵᛵᲁ;
        r9 = r1.ᛸᛳᛱᛷ;
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
        obj = obj2;
        str4 = str7;
        j2 = j3;
        ᛵᛸᲀᲀ r3 = (ᛵᛸᲀᲀ) obj;
        if (r3 == null) {
            ᛶᲀᲁᛲ.ᲈᛴᛱᲇ(str4, "未找到");
            return null;
        }
        Long l = (Long) r3.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ;
        if (l.longValue() > 0 && l.longValue() > j2) {
            ᲀᛳᛱᛴ.ᲈᛵᲇᛶ(str4, "超过 ", (j2 / 1024) / 1024, "MB");
            return null;
        }
        r1.ᛸᛳᛱᛷ = null;
        r1.ᲀᛵᛵᲁ = null;
        r1.ᛷᲈᛸᲀ = null;
        r1.ᲁᲈᛳᛸ = null;
        r1.ᛶᛲᲁᲀ = (int) j2;
        r1.ᲇᲈᛱᛵ = 2;
        r9.getClass();
        if (j2 <= 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ("下载大小限制必须大于 0");
            return null;
        }
        ᛳᛶᲈᲇ r0 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        Object obj3 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛱᛸᛴᲁ(r9, str6, str5, j2, (ᛲᛲᛷ) null), r1);
        return obj3 == r12 ? r12 : obj3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᲁᛱᲇᛳ(Context context, ᲀᛶᛲᲀ r6) {
        ᛱᛶᛴᲈ r0;
        if (r6 instanceof ᛱᛶᛴᲈ) {
            r0 = (ᛱᛶᛴᲈ) r6;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛱᛶᛴᲈ(this, r6);
            }
        } else {
            r0 = new ᛱᛶᛴᲈ(this, r6);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        ᛲᛲᛷ r1 = null;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛶᲈᲇ r4 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r5 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            ᲁᛷᛵᲀ r7 = new ᲁᛷᛵᲀ(context, r1, (byte) 3);
            r0.ᛷᲈᛸᲀ = 1;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r5, r7, r0);
            ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r8) {
                return r8;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᲁᲈᛳᛸ(Context context, ᲀᛶᛲᲀ r6) {
        ᲈᛲᲈᛲ r0;
        if (r6 instanceof ᲈᛲᲈᛲ) {
            r0 = (ᲈᛲᲈᛲ) r6;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲈᛲᲈᛲ(this, r6);
            }
        } else {
            r0 = new ᲈᛲᲈᛲ(this, r6);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        ᛲᛲᛷ r1 = null;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛶᲈᲇ r4 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r5 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            ᲁᛷᛵᲀ r7 = new ᲁᛷᛵᲀ(context, r1, (byte) 2);
            r0.ᛷᲈᛸᲀ = 1;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r5, r7, r0);
            ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r8) {
                return r8;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᲇᛲᛲᛳ(Context context, ᲀᛶᛲᲀ r6) {
        ᛸᲀᛱᛲ r0;
        Object obj;
        if (r6 instanceof ᛸᲀᛱᛲ) {
            r0 = (ᛸᲀᛱᛲ) r6;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛸᲀᛱᛲ(this, r6);
            }
        } else {
            r0 = new ᛸᲀᛱᛲ(this, r6);
        }
        Object obj2 = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
            if (ᛸᛶᛴᛶ.ᲇᛸᛵᛶ(context)) {
                r0.ᛷᲈᛸᲀ = 1;
                obj = ᲇᛸᛵᛶ(context, r0);
                Object obj3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                if (obj == obj3) {
                    return obj3;
                }
            }
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
        if (i2 != 1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
        obj = ((ᲈᲈᲇᛲ) obj2).ᛴᛱᛲᛵ;
        if (!(obj instanceof ᛴᲇᛴᛶ)) {
            String str = "自动备份插眼: " + ((String) obj);
            if (str.length() != 0) {
                int length = str.length();
                int i3 = 0;
                while (i3 < length) {
                    int i4 = i3 + 2000;
                    if (i4 > length) {
                        i4 = length;
                    }
                    String strSubstring = str.substring(i3, i4);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i3 = i4;
                }
            }
        }
        Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th != null) {
            String message = th.getMessage();
            if (message == null) {
                message = "备份失败";
            }
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("自动备份插眼失败: ".concat(message));
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᲇᛸᛵᛶ(Context context, ᲀᛶᛲᲀ r7) {
        ᲀᛷᛴ r0;
        if (r7 instanceof ᲀᛷᛴ) {
            r0 = (ᲀᛷᛴ) r7;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲀᛷᛴ(this, r7);
            }
        } else {
            r0 = new ᲀᛷᛴ(this, r7);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 != 0) {
            if (i2 == 1) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        r0.ᛷᲈᛸᲀ = 1;
        Object obj2 = ᛲᛲᛸᲈ(context, "ward_data_backup.json", "插眼数据备份", r0);
        Object obj3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        return obj2 == obj3 ? obj3 : obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᲇᲈᛱᛵ(Context context, ᲀᛶᛲᲀ r6) {
        ᛷᛷᲀᲁ r0;
        if (r6 instanceof ᛷᛷᲀᲁ) {
            r0 = (ᛷᛷᲀᲁ) r6;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛷᛷᲀᲁ(this, r6);
            }
        } else {
            r0 = new ᛷᛷᲀᲁ(this, r6);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        ᛲᛲᛷ r1 = null;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛶᲈᲇ r4 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r5 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            ᛶᛴᛷᲀ r7 = new ᛶᛴᛷᲀ(context, r1, (byte) 10);
            r0.ᛷᲈᛸᲀ = 1;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r5, r7, r0);
            ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r8) {
                return r8;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᲈᛵᲇᛶ(Context context, ᲀᛶᛲᲀ r6) {
        ᲇᲇᛶᛷ r0;
        Object obj;
        if (r6 instanceof ᲇᲇᛶᛷ) {
            r0 = (ᲇᲇᛶᛷ) r6;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲇᲇᛶᛷ(this, r6);
            }
        } else {
            r0 = new ᲇᲇᛶᛷ(this, r6);
        }
        Object obj2 = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
            if (ᛸᛶᛴᛶ.ᲇᛸᛵᛶ(context)) {
                r0.ᛷᲈᛸᲀ = 1;
                obj = ᛸᛲᛵᲁ(context, r0);
                Object obj3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                if (obj == obj3) {
                    return obj3;
                }
            }
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
        if (i2 != 1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
        obj = ((ᲈᲈᲇᛲ) obj2).ᛴᛱᛲᛵ;
        if (!(obj instanceof ᛴᲇᛴᛶ)) {
            String str = "自动备份配置: " + ((String) obj);
            if (str.length() != 0) {
                int length = str.length();
                int i3 = 0;
                while (i3 < length) {
                    int i4 = i3 + 2000;
                    if (i4 > length) {
                        i4 = length;
                    }
                    String strSubstring = str.substring(i3, i4);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i3 = i4;
                }
            }
        }
        Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th != null) {
            String message = th.getMessage();
            if (message == null) {
                message = "恢复失败";
            }
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("自动备份配置失败: ".concat(message));
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    public static ᲁᲈᲈᛴ ᛲᛴᲁᛷ(JSONObject jSONObject) {
        ᲁᲈᲈᛴ r7;
        synchronized (ᲈᛵᲇᛶ) {
            ᛶᛴᛵᲁ.getClass();
            JSONObject jSONObject2 = ᲁᲈᲁᛶ();
            try {
                r7 = ᛶᛴᛵᲁ(jSONObject);
            } catch (Exception e) {
                try {
                    ᛶᛴᛵᲁ.getClass();
                    ᛶᛴᛵᲁ(jSONObject2);
                    if ("配置恢复失败，已恢复调用前配置".length() != 0) {
                        int length = "配置恢复失败，已恢复调用前配置".length();
                        int i = 0;
                        while (i < length) {
                            int i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring = "配置恢复失败，已恢复调用前配置".substring(i, i2);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i = i2;
                        }
                    }
                } catch (Exception e2) {
                    ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(e, e2);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("配置恢复失败，且调用前配置回滚不完整", e2);
                }
                throw e;
            }
        }
        return r7;
    }
}
