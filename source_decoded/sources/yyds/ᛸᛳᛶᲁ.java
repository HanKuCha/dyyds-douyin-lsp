package yyds;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛳᛶᲁ {
    public static volatile Map ᛸᛳᛱᛷ;
    public static volatile Map ᲁᲈᲁᛶ;
    public static final ᛸᛳᛶᲁ ᛶᛴᛵᲁ = new ᛸᛳᛶᲁ();
    public static final ᛷᛷᛶᛶ ᲈᛵᲇᛶ = new ᛷᛷᛶᛶ();
    public static final ConcurrentHashMap ᲇᛲᛲᛳ = new ConcurrentHashMap();
    public static final ConcurrentHashMap ᛸᛲᛵᲁ = new ConcurrentHashMap();
    public static final AtomicBoolean ᲇᛸᛵᛶ = new AtomicBoolean(false);
    public static final Object ᛴᛱᛲᛵ = new Object();
    public static final Object ᛲᛲᛸᲈ = new Object();

    public static Boolean ᛲᛲᛸᲈ(String str) {
        String lowerCase = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString().toLowerCase(Locale.ROOT);
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 48) {
            if (iHashCode != 49) {
                if (iHashCode != 3569038) {
                    if (iHashCode != 97196323 || !lowerCase.equals("false")) {
                        return null;
                    }
                } else if (!lowerCase.equals("true")) {
                    return null;
                }
            } else if (!lowerCase.equals("1")) {
                return null;
            }
            return Boolean.TRUE;
        }
        if (!lowerCase.equals("0")) {
            return null;
        }
        return Boolean.FALSE;
    }

    public static Map ᛶᛴᛵᲁ() {
        Object obj;
        Map map;
        Map map2 = ᛸᛳᛱᛷ;
        if (map2 != null) {
            return map2;
        }
        synchronized (ᛲᛲᛸᲈ) {
            Map map3 = ᛸᛳᛱᛷ;
            if (map3 != null) {
                return map3;
            }
            String string = ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().getString("ab_test_observed_catalog", "");
            if (string == null) {
                string = "";
            }
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
                map = ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
            } else {
                try {
                    ᛶᛴᛵᲁ.getClass();
                    obj = ᲇᛲᛲᛳ(string);
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("读取 A/B 捕获目录失败", th2);
                    obj = ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
                }
                map = (Map) obj;
            }
            Map map4 = ᛲᲈᛴᛵ.ᛶᛱᛳᛸ(map);
            ᛸᛳᛱᛷ = map4;
            return map4;
        }
    }

    public static Integer ᛸᛲᛵᲁ(String str) {
        Object objDecode;
        try {
            objDecode = Integer.decode(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString());
        } catch (Throwable th) {
            objDecode = new ᛴᲇᛴᛶ(th);
        }
        if (objDecode instanceof ᛴᲇᛴᛶ) {
            objDecode = null;
        }
        return (Integer) objDecode;
    }

    public static String ᛸᛳᛱᛷ(Object obj, ᛱᛸᛷᛸ r5) {
        Object string;
        if (obj == null) {
            return "null";
        }
        try {
            int iOrdinal = r5.ordinal();
            if (iOrdinal == 5) {
                string = obj instanceof String ? (String) obj : null;
                if (string == null) {
                    string = obj.toString();
                }
            } else if (iOrdinal != 6) {
                string = obj.toString();
            } else {
                boolean zIsArray = obj.getClass().isArray();
                ᛷᛷᛶᛶ r0 = ᲈᛵᲇᛶ;
                if (zIsArray) {
                    int length = Array.getLength(obj);
                    ArrayList arrayList = new ArrayList(length);
                    for (int i = 0; i < length; i++) {
                        arrayList.add(Array.get(obj, i));
                    }
                    string = r0.ᛴᛱᛲᛵ(arrayList);
                } else {
                    string = r0.ᛴᛱᛲᛵ(obj);
                }
            }
        } catch (Throwable th) {
            string = new ᛴᲇᛴᛶ(th);
        }
        Object string2 = obj.toString();
        if (string instanceof ᛴᲇᛴᛶ) {
            string = string2;
        }
        return (String) string;
    }

    public static void ᲀᛵᛵᲁ(LinkedHashMap linkedHashMap) {
        Map map = ᛲᲈᛴᛵ.ᛶᛱᛳᛸ(linkedHashMap);
        ᛷᛸᛵᛴ r0 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
        String str = map.isEmpty() ? "" : ᲈᛵᲇᛶ.ᛴᛱᛲᛵ(ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(map.values(), new ᲁᛶᛳᲈ((byte) 7)));
        r0.getClass();
        ᛷᛸᛵᛴ.ᛴᛶᛳᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[227], str);
        ᲁᲈᲁᛶ = map;
        ᛸᛲᛵᲁ.clear();
    }

    public static Long ᲇᛸᛵᛶ(String str) {
        Object objDecode;
        try {
            objDecode = Long.decode(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString());
        } catch (Throwable th) {
            objDecode = new ᛴᲇᛴᛶ(th);
        }
        if (objDecode instanceof ᛴᲇᛴᛶ) {
            objDecode = null;
        }
        return (Long) objDecode;
    }

    public static Map ᲈᛵᲇᛶ() {
        Object obj;
        Map map;
        Map map2 = ᲁᲈᲁᛶ;
        if (map2 != null) {
            return map2;
        }
        synchronized (ᛴᛱᛲᛵ) {
            Map map3 = ᲁᲈᲁᛶ;
            if (map3 != null) {
                return map3;
            }
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            String str = (String) ᛷᛸᛵᛴ.ᛴᛶᛳᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[227]);
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                map = ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
            } else {
                try {
                    ᛶᛴᛵᲁ.getClass();
                    obj = ᛴᛱᛲᛵ(str);
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("读取 A/B 覆盖规则失败", th2);
                    obj = ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
                }
                map = (Map) obj;
            }
            Map map4 = ᛲᲈᛴᛵ.ᛶᛱᛳᛸ(map);
            ᲁᲈᲁᛶ = map4;
            return map4;
        }
    }

    public static LinkedHashMap ᛴᛱᛲᛵ(String str) {
        Object string;
        String str2;
        Object obj;
        Object obj2;
        Iterable<ᛸᛲᛵᲁ> iterable = (List) ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(str, new ᲇᲈᛱᛵ().ᲈᛵᲇᛶ);
        if (iterable == null) {
            iterable = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        ArrayList arrayList = new ArrayList();
        for (ᛸᛲᛵᲁ r2 : iterable) {
            ᛸᛲᛵᲁ r3 = null;
            if (r2 != null) {
                try {
                    string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(r2.ᛶᛴᛵᲁ).toString();
                } catch (Throwable th) {
                    string = new ᛴᲇᛴᛶ(th);
                }
                if (string instanceof ᛴᲇᛴᛶ) {
                    string = null;
                }
                String str3 = (String) string;
                if (str3 != null) {
                    if (str3.length() > 0) {
                        str2 = str3;
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        try {
                            obj = r2.ᲈᛵᲇᛶ;
                        } catch (Throwable th2) {
                            obj = new ᛴᲇᛴᛶ(th2);
                        }
                        if (obj instanceof ᛴᲇᛴᛶ) {
                            obj = null;
                        }
                        ᛱᛸᛷᛸ r7 = (ᛱᛸᛷᛸ) obj;
                        if (r7 != null) {
                            try {
                                obj2 = r2.ᲇᛲᛲᛳ;
                            } catch (Throwable th3) {
                                obj2 = new ᛴᲇᛴᛶ(th3);
                            }
                            if (obj2 instanceof ᛴᲇᛴᛶ) {
                                obj2 = null;
                            }
                            String str4 = (String) obj2;
                            if (str4 != null) {
                                r3 = new ᛸᛲᛵᲁ(str2, r7, str4, r2.ᛸᛲᛵᲁ, r2.ᲇᛸᛵᛶ);
                            }
                        }
                    }
                }
            }
            if (r3 != null) {
                arrayList.add(r3);
            }
        }
        int i = ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(ᛶᛸᲁᲈ.ᛶᛵ(arrayList, 10));
        if (i < 16) {
            i = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(i);
        for (Object obj3 : arrayList) {
            linkedHashMap.put(((ᛸᛲᛵᲁ) obj3).ᛶᛴᛵᲁ, obj3);
        }
        return linkedHashMap;
    }

    public static void ᲁᲈᲁᛶ(ᛸᛲᛵᲁ r9, String str) {
        Object obj;
        String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(r9.ᛶᛴᛵᲁ).toString();
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
            ᛱᛸᛷᛸ r0 = r9.ᲈᛵᲇᛶ;
            String str2 = r9.ᲇᛲᛲᛳ;
            switch (r0.ordinal()) {
                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                    if (ᛲᛲᛸᲈ(str2) == null) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Boolean 仅支持 true、false、1、0");
                        return;
                    }
                    break;
                case 1:
                    if (ᛸᛲᛵᲁ(str2) == null) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Int 格式错误，支持十进制或 0x 十六进制");
                        return;
                    }
                    break;
                case 2:
                    if (ᲇᛸᛵᛶ(str2) == null) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Long 格式错误，支持十进制或 0x 十六进制");
                        return;
                    }
                    break;
                case 3:
                    if (ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString()) == null) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Float 格式错误");
                        return;
                    }
                    break;
                case 4:
                    String string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString();
                    Double dValueOf = null;
                    try {
                        if (ᲈᛱᛵᛲ.ᛶᲈᛸ(string2)) {
                            dValueOf = Double.valueOf(Double.parseDouble(string2));
                        }
                        break;
                    } catch (NumberFormatException unused) {
                    }
                    if (dValueOf == null) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Double 格式错误");
                        return;
                    }
                    break;
                case 5:
                    break;
                case 6:
                    try {
                        obj = ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(Object.class, str2);
                    } catch (Throwable th) {
                        obj = new ᛴᲇᛴᛶ(th);
                    }
                    Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                    if (th2 != null) {
                        ᛶᲀᲁᛲ.ᲇᲈᛷᲈ(th2.getMessage(), "JSON 格式错误：");
                        return;
                    }
                    break;
                default:
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return;
            }
            synchronized (ᛴᛱᛲᛵ) {
                ᛶᛴᛵᲁ.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap(ᲈᛵᲇᛶ());
                if (str != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) && !str.equals(string)) {
                    linkedHashMap.remove(str);
                }
                linkedHashMap.put(string, ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(r9, string, false, 0L, 30));
                ᲀᛵᛵᲁ(linkedHashMap);
            }
            return;
        }
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ("实验 Key 不能为空");
    }

    public static LinkedHashMap ᲇᛲᛲᛳ(String str) {
        Object string;
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Iterable<ᲇᛲᛲᛳ> iterable = (List) ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(str, new ᛲᛴᲁᛷ().ᲈᛵᲇᛶ);
        if (iterable == null) {
            iterable = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        ArrayList arrayList = new ArrayList();
        for (ᲇᛲᛲᛳ r2 : iterable) {
            Object obj6 = null;
            if (r2 != null) {
                try {
                    string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(r2.ᛶᛴᛵᲁ).toString();
                } catch (Throwable th) {
                    string = new ᛴᲇᛴᛶ(th);
                }
                if (string instanceof ᛴᲇᛴᛶ) {
                    string = null;
                }
                String str3 = (String) string;
                if (str3 != null) {
                    if (str3.length() > 0) {
                        str2 = str3;
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        try {
                            obj = r2.ᲈᛵᲇᛶ;
                        } catch (Throwable th2) {
                            obj = new ᛴᲇᛴᛶ(th2);
                        }
                        if (obj instanceof ᛴᲇᛴᛶ) {
                            obj = null;
                        }
                        ᛱᛸᛷᛸ r7 = (ᛱᛸᛷᛸ) obj;
                        if (r7 != null) {
                            try {
                                obj2 = r2.ᲇᛲᛲᛳ;
                            } catch (Throwable th3) {
                                obj2 = new ᛴᲇᛴᛶ(th3);
                            }
                            if (obj2 instanceof ᛴᲇᛴᛶ) {
                                obj2 = null;
                            }
                            String str4 = (String) obj2;
                            if (str4 == null) {
                                str4 = "null";
                            }
                            String str5 = str4;
                            try {
                                obj3 = r2.ᛸᛲᛵᲁ;
                            } catch (Throwable th4) {
                                obj3 = new ᛴᲇᛴᛶ(th4);
                            }
                            if (obj3 instanceof ᛴᲇᛴᛶ) {
                                obj3 = null;
                            }
                            String str6 = (String) obj3;
                            if (str6 == null) {
                                str6 = "null";
                            }
                            String str7 = str6;
                            try {
                                obj4 = r2.ᲇᛸᛵᛶ;
                            } catch (Throwable th5) {
                                obj4 = new ᛴᲇᛴᛶ(th5);
                            }
                            if (obj4 instanceof ᛴᲇᛴᛶ) {
                                obj4 = null;
                            }
                            String str8 = (String) obj4;
                            long j = r2.ᛴᛱᛲᛵ;
                            try {
                                obj5 = r2.ᛲᛲᛸᲈ;
                            } catch (Throwable th6) {
                                obj5 = new ᛴᲇᛴᛶ(th6);
                            }
                            if (!(obj5 instanceof ᛴᲇᛴᛶ)) {
                                obj6 = obj5;
                            }
                            obj6 = new ᲇᛲᛲᛳ(str2, r7, str5, str7, str8, j, (String) obj6);
                        }
                    }
                }
            }
            if (obj6 != null) {
                arrayList.add(obj6);
            }
        }
        int i = ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(ᛶᛸᲁᲈ.ᛶᛵ(arrayList, 10));
        if (i < 16) {
            i = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(i);
        for (Object obj7 : arrayList) {
            linkedHashMap.put(((ᲇᛲᛲᛳ) obj7).ᛶᛴᛵᲁ, obj7);
        }
        return linkedHashMap;
    }
}
