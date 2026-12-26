package yyds;

import android.graphics.BitmapFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᛶᛳ {
    public static final ᛵᛸᛶᛳ ᛶᛴᛵᲁ = new ᛵᛸᛶᛳ();
    public static final ᛷᲀᛲᛶ ᲈᛵᲇᛶ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 4));
    public static final LinkedHashMap ᲇᛲᛲᛳ = new LinkedHashMap();
    public static String ᛸᛲᛵᲁ = "";
    public static final ConcurrentHashMap ᲇᛸᛵᛶ = new ConcurrentHashMap();
    public static final ᛷᲀᛲᛶ ᛴᛱᛲᛵ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 5));

    public static ᲇᲀᛶᛲ ᛱᛸᛷᛸ(ᛱᛷᲇᛲ r5, String str) {
        Object obj;
        ᛷᛳᲈᛲ r6 = (ᛷᛳᲈᛲ) r5.ᛴᛱᛲᛵ.get(str);
        Object obj2 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (r6 == null) {
            return new ᲇᲀᛶᛲ("", obj2);
        }
        if (!(r6 instanceof ᛱᛷᲇᛲ)) {
            return new ᲇᲀᛶᛲ("", obj2);
        }
        ᛱᛷᲇᛲ r7 = r6.ᲈᛵᲇᛶ();
        ᛱᛳᛱᛶ r0 = r7.ᛴᛱᛲᛵ;
        String str2 = ᛲᲀᛳᛶ(r7, "uri");
        try {
            ᲁᛴᛵᲇ r1 = (ᲁᛴᛵᲇ) r0.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-839052470784000L));
            if (r1 == null) {
                r1 = (ᲁᛴᛵᲇ) r0.get("url_list");
            }
            obj = null;
            if (r1 != null) {
                ArrayList arrayList = new ArrayList();
                for (ᛷᛳᲈᛲ r3 : r1.ᛴᛱᛲᛵ) {
                    r3.getClass();
                    if (!(r3 instanceof ᛶᲇᛱᲈ)) {
                        r3 = null;
                    }
                    String str3 = r3 != null ? r3.ᲇᛲᛲᛳ() : null;
                    if (str3 != null) {
                        arrayList.add(str3);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : arrayList) {
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj3)) {
                        arrayList2.add(obj3);
                    }
                }
                obj = ᲈᛴᛱᛵ.ᛳᛱᲈᛳ(arrayList2);
            }
            if (obj == null) {
                obj = obj2;
            }
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        if (!(obj instanceof ᛴᲇᛴᛶ)) {
            obj2 = obj;
        }
        return new ᲇᲀᛶᛲ(str2, (List) obj2);
    }

    public static Object ᛲᛲᛸᲈ(Class cls) {
        Object obj;
        ArrayList arrayList = ᛶᛴᛵᲁ(cls);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            Field field = (Field) obj2;
            if (Modifier.isStatic(field.getModifiers()) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field.getType(), cls)) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.size() != 1) {
            return null;
        }
        try {
            ((Field) ᲈᛴᛱᛵ.ᛳᛶᲇᛵ(arrayList2)).setAccessible(true);
            obj = ((Field) ᲈᛴᛱᛵ.ᛳᛶᲇᛵ(arrayList2)).get(null);
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        if (obj instanceof ᛴᲇᛴᛶ) {
            return null;
        }
        return obj;
    }

    public static String ᛲᲀᛳᛶ(ᛱᛷᲇᛲ r2, String str) {
        Object obj;
        try {
            ᛷᛳᲈᛲ r3 = (ᛷᛳᲈᛲ) r2.ᛴᛱᛲᛵ.get(str);
            obj = null;
            if (r3 != null) {
                if (!(r3 instanceof ᛶᲇᛱᲈ)) {
                    r3 = null;
                }
                if (r3 != null) {
                    obj = r3.ᲇᛲᛲᛳ();
                }
            }
            if (obj == null) {
                obj = "";
            }
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        if (obj instanceof ᛴᲇᛴᛶ) {
            obj = "";
        }
        return (String) obj;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    public static int ᛳᲈᲁᛲ(ᛱᛷᲇᛲ r1, String str) {
        Object objValueOf;
        int i;
        try {
            ᛷᛳᲈᛲ r2 = (ᛷᛳᲈᛲ) r1.ᛴᛱᛲᛵ.get(str);
            if (r2 == null) {
                i = 0;
            } else {
                if (!(r2 instanceof ᛶᲇᛱᲈ)) {
                    r2 = null;
                }
                if (r2 != null) {
                    i = r2.ᛶᛴᛵᲁ();
                } else {
                    i = 0;
                }
            }
            objValueOf = Integer.valueOf(i);
        } catch (Throwable th) {
            objValueOf = new ᛴᲇᛴᛶ(th);
        }
        if (objValueOf instanceof ᛴᲇᛴᛶ) {
            objValueOf = 0;
        }
        return ((Number) objValueOf).intValue();
    }

    public static Collection ᛴᛱᛲᛵ(Object obj) throws IllegalAccessException {
        Field field = (Field) ᲇᛸᛴᲇ.ᛷᲀᛸᛶ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(obj.getClass().getDeclaredFields()), new ᛳᲇᲇᲀ((byte) 21)), new ᛳᲇᲇᲀ((byte) 22)));
        if (field == null) {
            return null;
        }
        field.setAccessible(true);
        Object obj2 = field.get(null);
        if (!(obj2 instanceof Collection) || ((obj2 instanceof ᛸᛱᛳᛸ) && !(obj2 instanceof ᲁᲀᛶᛲ))) {
            return null;
        }
        return (Collection) obj2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    public static Object ᛵᛷᛶ() {
        Object obj;
        ᛳᛵᛵᛵ r0 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        Method method = ᲈᛵᛵᲇ.ᲁᛵᛵᛶ;
        Object objInvoke = method != null ? method.invoke(null, null) : null;
        if (objInvoke == null && ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "getIMInternalService is null", -940568317792256L) != 0) {
            int length = "getIMInternalService is null".length();
            int i = 0;
            while (i < length) {
                int i2 = i + 2000;
                if (i2 > length) {
                    i2 = length;
                }
                String strSubstring = "getIMInternalService is null".substring(i, i2);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                i = i2;
            }
        }
        Object[] objArr = new Object[0];
        if (objInvoke != null) {
            try {
                int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r1 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(objInvoke);
                ((ᛷᛵᲁᛶ) r1.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r2 = r1.ᛳᲈᲁᛲ();
                r2.ᛸᛲᛵᲁ();
                r2.ᲈᛵᲇᛶ = "getMessageService";
                ᛴᛳᲁᛳ r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2.ᛶᛴᛵᲁ());
                if (r3 != null) {
                    obj = r3.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                } else {
                    obj = null;
                }
            } catch (Exception e) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                return null;
            }
        } else {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public static String ᛶᛱᛳᛸ(Object obj, String str) {
        String string;
        Object obj2 = ᲇᛵᲀᛷ(obj, str);
        if (obj2 == null) {
            return null;
        }
        ᛶᛴᛵᲁ.getClass();
        Object obj3 = ᲇᛵᲀᛷ(obj2, "uri");
        if (obj3 == null || (string = obj3.toString()) == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
            return null;
        }
        return string;
    }

    public static Object ᛶᛲᲁᲀ() {
        try {
            Method method = ᲈᛵᛵᲇ.ᲀᛱᛶ;
            if (method != null) {
                return method.invoke(null, null);
            }
            return null;
        } catch (Exception e) {
            String str = "getConversationListModel error: " + e.getMessage();
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
            return null;
        }
    }

    public static ArrayList ᛶᛴᛵᲁ(Class cls) {
        ArrayList arrayList = new ArrayList();
        while (cls != null && !cls.equals(Object.class)) {
            ᲁᛱᛶᛶ.ᛶᛱᛸᛲ(arrayList, cls.getDeclaredFields());
            cls = cls.getSuperclass();
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:7:0x0033  */
    public static String ᛶᲈᛸ(Object obj, String str) {
        Object obj2;
        ᛳᛵᛵᛵ r0 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        Object[] objArr = new Object[0];
        String str2 = null;
        if (obj != null) {
            try {
                int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r5 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r5.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r6 = r5.ᛳᲈᲁᛲ();
                r6.ᛸᛲᛵᲁ();
                r6.ᲈᛵᲇᛶ = str;
                ᛴᛳᲁᛳ r7 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r6.ᛶᛴᛵᲁ());
                if (r7 != null) {
                    obj2 = r7.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                } else {
                    obj2 = null;
                }
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                str2 = (String) obj2;
            } catch (Exception e) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
            }
        } else {
            obj2 = null;
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            str2 = (String) obj2;
        }
        return str2 == null ? "" : str2;
    }

    public static void ᛷᲀᛴᛱ(boolean z) {
        Object objInvoke;
        Method method = ᲈᛵᛵᲇ.ᛸᛴᲈᛳ;
        if (method != null) {
            try {
                method.setAccessible(true);
                objInvoke = method.invoke(null, Boolean.valueOf(z));
            } catch (Throwable th) {
                objInvoke = new ᛴᲇᛴᛶ(th);
            }
            Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
            if (th2 != null) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("请求抖音收藏表情失败, loadMore=" + z, th2);
            }
        }
    }

    public static Object ᛷᲈᛸᲀ() {
        Method method = ᲈᛵᛵᲇ.ᛴᛸᲁᛷ;
        if (method != null) {
            return method.invoke(null, null);
        }
        return null;
    }

    public static ᛳᛵᛳ ᛸᛲᛵᲁ(Object obj, String str) {
        try {
            String str2 = ((ᛷᛷᛶᛶ) ᲈᛵᲇᛶ.getValue()).ᛴᛱᛲᛵ(obj);
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) || str2.equals("{}")) {
                return null;
            }
            String hexString = ᲈᛴᛱᲇ(obj);
            if (hexString == null) {
                hexString = Integer.toHexString(str2.hashCode());
            }
            String str3 = hexString;
            Object obj2 = ᲇᛵᲀᛷ(obj, "displayName");
            String string = obj2 != null ? obj2.toString() : null;
            if (string == null) {
                string = "";
            }
            String str4 = string;
            String str5 = (String) ᲇᛸᛴᲇ.ᛳᲁᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(new String[]{"staticUrl", "animateUrl"}), new ᛸᛵᛳᛲ(obj, (byte) 4)), new ᛳᲇᲇᲀ((byte) 25)));
            if (str5 == null) {
                str5 = "";
            }
            return new ᛳᛵᛳ(str3, str4, str5, str2, !str.equals("0") ? str : null);
        } catch (Throwable th) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("保存抖音表情快照失败", th);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [yyds.ᛶᛳᛲᲇ] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v1, types: [yyds.ᛴᲇᛴᛶ] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    public static List ᛸᛳᛱᛷ() {
        ?? arrayList;
        ?? r0 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        Object obj = ᲁᲈᛳᛸ();
        if (obj == null) {
            ᛶᲀᲁᛲ.ᲇᛸᛵᛶ("联系人服务尚未就绪");
            return null;
        }
        Method method = ᲈᛵᛵᲇ.ᛷᲇᛲᛷ;
        if (method == null) {
            ᛶᲀᲁᛲ.ᲇᛸᛵᛶ("好友入口未适配");
            return null;
        }
        String str = ᲁᛱᲇᛳ();
        try {
            Object objInvoke = method.invoke(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-847041109954560L));
            ?? r2 = objInvoke instanceof List ? (List) objInvoke : 0;
            if (r2 == 0) {
                r2 = r0;
            }
            ArrayList arrayList2 = ᲈᛴᛱᛵ.ᛷᲇᛲᛷ(r2);
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ᛱᛴᛱᛱ r3 = ᲇᛲᛲᛳ(it.next());
                if (r3 != null) {
                    arrayList3.add(r3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᛱᛴᛱᛱ) obj2).ᲇᛸᛵᛶ, str)) {
                    arrayList4.add(obj2);
                }
            }
            HashSet hashSet = new HashSet();
            arrayList = new ArrayList();
            for (Object obj3 : arrayList4) {
                if (hashSet.add(((ᛱᛴᛱᛱ) obj3).ᲇᛸᛵᛶ)) {
                    arrayList.add(obj3);
                }
            }
        } catch (Throwable th) {
            arrayList = new ᛴᲇᛴᛶ(th);
        }
        boolean z = arrayList instanceof ᛴᲇᛴᛶ;
        if (!z) {
            String str2 = "抖音真实好友列表: count=" + ((List) arrayList).size();
            if (str2.length() != 0) {
                int length = str2.length();
                int i = 0;
                while (i < length) {
                    int i2 = i + 2000;
                    if (i2 > length) {
                        i2 = length;
                    }
                    String strSubstring = str2.substring(i, i2);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i = i2;
                }
            }
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(arrayList);
        if (th2 != null) {
            String str3 = "读取抖音真实好友列表失败: " + th2.getMessage();
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, th2);
        }
        if (!z) {
            r0 = arrayList;
        }
        return (List) r0;
    }

    public static Aweme ᛸᛳᛶᲁ(Object obj) {
        Aweme aweme;
        if (obj == null) {
            return null;
        }
        try {
            Method method = (Method) ᛴᛱᛲᛵ.getValue();
            Object objInvoke = method != null ? method.invoke(obj, null) : null;
            aweme = objInvoke instanceof Aweme ? (Aweme) objInvoke : null;
        } catch (Throwable th) {
            aweme = new ᛴᲇᛴᛶ(th);
        }
        return aweme instanceof ᛴᲇᛴᛶ ? null : aweme;
    }

    public static boolean ᛸᛴᲈᛳ() {
        Object obj;
        Object obj2;
        try {
            obj = ᛷᲈᛸᲀ();
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        int i = 0;
        if (th2 != null) {
            String strConcat = "评论暂停失败: ".concat(th2.getClass().getSimpleName());
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (strConcat.length() != 0) {
                int length = strConcat.length();
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 2000;
                    if (i3 > length) {
                        i3 = length;
                    }
                    String strSubstring = strConcat.substring(i2, i3);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i2 = i3;
                }
            }
        }
        if (obj instanceof ᛴᲇᛴᛶ) {
            obj = null;
        }
        if (obj != null) {
            Method method = ᲈᛵᛵᲇ.ᛵᛵᛴ;
            if (method != null) {
                try {
                    obj2 = Boolean.TRUE;
                    method.invoke(obj, obj2);
                } catch (Throwable th3) {
                    obj2 = new ᛴᲇᛴᛶ(th3);
                }
                Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th4 != null) {
                    String strConcat2 = "评论暂停失败: ".concat(th4.getClass().getSimpleName());
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (strConcat2.length() != 0) {
                        int length2 = strConcat2.length();
                        while (i < length2) {
                            int i4 = i + 2000;
                            if (i4 > length2) {
                                i4 = length2;
                            }
                            String strSubstring2 = strConcat2.substring(i, i4);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                            i = i4;
                        }
                    }
                }
                Boolean bool = Boolean.FALSE;
                if (obj2 instanceof ᛴᲇᛴᛶ) {
                    obj2 = bool;
                }
                return ((Boolean) obj2).booleanValue();
            }
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "评论暂停失败：暂停入口不可用", -940568317792256L) != 0) {
                int length3 = "评论暂停失败：暂停入口不可用".length();
                int i5 = 0;
                while (i5 < length3) {
                    int i6 = i5 + 2000;
                    if (i6 > length3) {
                        i6 = length3;
                    }
                    String strSubstring3 = "评论暂停失败：暂停入口不可用".substring(i5, i6);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                    i5 = i6;
                }
            }
        } else if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "评论暂停失败：当前视频面板不可用", -940568317792256L) != 0) {
            int length4 = "评论暂停失败：当前视频面板不可用".length();
            int i7 = 0;
            while (i7 < length4) {
                int i8 = i7 + 2000;
                if (i8 > length4) {
                    i8 = length4;
                }
                String strSubstring4 = "评论暂停失败：当前视频面板不可用".substring(i7, i8);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                i7 = i8;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:108:0x01bc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r2v0, types: [yyds.ᛴᲇᛴᛶ] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    public static List ᲀᛵᛵᲁ() {
        ?? arrayList;
        Throwable th;
        ?? r0;
        Object next;
        ᛵᲈᛲᲀ r8;
        Object next2;
        Object obj;
        Object obj2;
        ᛶᛳᛲᲇ r1 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        try {
            ᛸᛳᛱ r2 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
            ᛱᛳᛳᛵ r3 = (ᛱᛳᛳᛵ) ᛶᲀᲇᛶ.ᛲᛴᲁᛷ("getFluxComponentIdClass", "视频控件完整枚举", true);
            if (r3 == null) {
                return r1;
            }
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ClassLoader classLoader = ᛴᲁᲀᛱ.ᲁᛱᲇᛳ();
            ᛶᛴᛲᲀ r4 = ᲇᲀᲀᛲ.ᛶᛴᛵᲁ;
            Class cls = ᲇᲀᲀᛲ.ᛶᛴᛵᲁ(classLoader, r3.ᛶᛴᛵᲁ);
            List list = ᛶᲀᲇᛶ.ᲁᲈᛳᛸ("getFluxComponentIdTextFields", "视频控件枚举描述", true);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ᛱᲀᛳᲀ r5 = (ᛱᲀᛳᲀ) it.next();
                try {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    Field field = ᛱᲀᛳᲀ.ᛶᛴᛵᲁ(r5, ᛴᲁᲀᛱ.ᲁᛱᲇᛳ());
                    field.setAccessible(true);
                    obj2 = field;
                } catch (Throwable th2) {
                    obj2 = new ᛴᲇᛴᛶ(th2);
                }
                Field field2 = (Field) (obj2 instanceof ᛴᲇᛴᛶ ? null : obj2);
                if (field2 != null) {
                    arrayList2.add(field2);
                }
                arrayList = new ᛴᲇᛴᛶ(th);
                th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(arrayList);
                if (th != null) {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("读取完整视频控件枚举失败", th);
                }
                r0 = r1;
                if (!(arrayList instanceof ᛴᲇᛴᛶ)) {
                    r0 = arrayList;
                }
                return (List) r0;
            }
            Object[] enumConstants = cls.getEnumConstants();
            if (enumConstants == null) {
                enumConstants = new Object[0];
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : enumConstants) {
                Enum r9 = obj3 instanceof Enum ? (Enum) obj3 : null;
                if (r9 == null) {
                    r8 = null;
                } else {
                    String lowerCase = r9.name().toLowerCase(Locale.ROOT);
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        try {
                            Object obj4 = ((Field) it2.next()).get(obj3);
                            obj = obj4 instanceof String ? (String) obj4 : null;
                        } catch (Throwable th3) {
                            obj = new ᛴᲇᛴᛶ(th3);
                        }
                        if (obj instanceof ᛴᲇᛴᛶ) {
                            obj = null;
                        }
                        String str = (String) obj;
                        if (str != null) {
                            arrayList4.add(str);
                        }
                    }
                    ArrayList arrayList5 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList4, 10));
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) it3.next()).toString());
                    }
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj5 : arrayList5) {
                        if (((String) obj5).length() > 0) {
                            arrayList6.add(obj5);
                        }
                    }
                    Iterator it4 = arrayList6.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it4.next();
                        String str2 = (String) next;
                        for (int i = 0; i < str2.length(); i++) {
                            char cCharAt = str2.charAt(i);
                            if ((13312 <= cCharAt && cCharAt < 19904) || ((19968 <= cCharAt && cCharAt < 40960) || (63744 <= cCharAt && cCharAt < 64256))) {
                                break;
                            }
                        }
                    }
                    String str3 = (String) next;
                    if (str3 == null) {
                        Iterator it5 = arrayList6.iterator();
                        do {
                            if (!it5.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it5.next();
                        } while (ᲇᛱᛴᛱ.ᛷᲀᛴᛱ((String) next2, lowerCase));
                        str3 = (String) next2;
                        if (str3 == null) {
                            str3 = lowerCase;
                        }
                    }
                    r8 = new ᛵᲈᛲᲀ(lowerCase, str3);
                }
                if (r8 != null) {
                    arrayList3.add(r8);
                }
            }
            HashSet hashSet = new HashSet();
            arrayList = new ArrayList();
            for (Object obj6 : arrayList3) {
                if (hashSet.add(((ᛵᲈᛲᲀ) obj6).ᛶᛴᛵᲁ)) {
                    arrayList.add(obj6);
                }
            }
            th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(arrayList);
            if (th != null) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("读取完整视频控件枚举失败", th);
            }
            r0 = r1;
            if (!(arrayList instanceof ᛴᲇᛴᛶ)) {
                r0 = arrayList;
            }
            return (List) r0;
        } catch (Throwable th4) {
            arrayList = new ᛴᲇᛴᛶ(th4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:59:0x0146  */
    /* JADX WARN: Code duplicated, block: B:65:0x015e  */
    /* JADX WARN: Code duplicated, block: B:70:0x018d A[Catch: Exception -> 0x019f, TryCatch #0 {Exception -> 0x019f, blocks: (B:68:0x0169, B:70:0x018d, B:72:0x0197, B:75:0x019c), top: B:123:0x0169 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0196  */
    /* JADX WARN: Code duplicated, block: B:74:0x019b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0049  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:94:0x0209  */
    /* JADX WARN: Code duplicated, block: B:97:0x020e  */
    public static ArrayList ᲀᲈᛳᲁ(Object obj, String str) {
        Object obj2;
        List list;
        Object obj3;
        long j;
        Long l;
        long jLongValue;
        String strValueOf;
        long j2;
        ᲁᲈᛵᲀ r7;
        String str2;
        Object[] objArr;
        String str3;
        ᛴᛳᲁᛳ r0;
        Object obj4;
        Object obj5;
        Object obj6;
        ᛳᛵᛵᛵ r1 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        Object[] objArr2 = new Object[0];
        long j3 = -940804540993536L;
        long j4 = -940770181255168L;
        List list2 = null;
        if (obj != null) {
            try {
                int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r12 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r12.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r13 = r12.ᛳᲈᲁᛲ();
                r13.ᛸᛲᛵᲁ();
                r13.ᲈᛵᲇᛶ = "getSingleChatMembers";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                ᛴᛳᲁᛳ r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r13.ᛶᛴᛵᲁ());
                if (r2 != null) {
                    obj2 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                } else {
                    obj2 = null;
                }
                if (!(obj2 instanceof List)) {
                    obj2 = null;
                }
                list = (List) obj2;
            } catch (Exception e) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                list = null;
            }
        } else {
            obj2 = null;
            if (!(obj2 instanceof List)) {
                obj2 = null;
            }
            list = (List) obj2;
        }
        List list3 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (list == null) {
            list = list3;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj7 : list) {
            ᛳᛵᛵᛵ r3 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850382594510848L);
            Object[] objArr3 = new Object[0];
            if (obj7 != null) {
                try {
                    int i2 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    j = j3;
                    try {
                        ᛷᛲᛴᛵ r5 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj7);
                        ((ᛷᛵᲁᛶ) r5.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r6 = r5.ᛳᲈᲁᛲ();
                        r6.ᛸᛲᛵᲁ();
                        r6.ᲈᛵᲇᛶ = str4;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r6.ᛶᛴᛵᲁ());
                        obj6 = r4 != null ? r4.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0)) : null;
                        if (!(obj6 instanceof Long)) {
                            obj6 = null;
                        }
                        l = (Long) obj6;
                    } catch (Exception e2) {
                        e = e2;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                        l = null;
                    }
                } catch (Exception e3) {
                    e = e3;
                    j = j3;
                }
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                strValueOf = String.valueOf(jLongValue);
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strValueOf, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850485673725952L)) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strValueOf, str)) {
                    j2 = j4;
                    r7 = null;
                } else {
                    ᛳᛵᛵᛵ r8 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850494263660544L);
                    Object[] objArr4 = new Object[0];
                    if (obj7 != null) {
                        try {
                            int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r15 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj7);
                            j2 = j4;
                            try {
                                ((ᛷᛵᲁᛶ) r15.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r9 = r15.ᛳᲈᲁᛲ();
                                r9.ᛸᛲᛵᲁ();
                                r9.ᲈᛵᲇᛶ = str5;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                                ᛴᛳᲁᛳ r10 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r9.ᛶᛴᛵᲁ());
                                obj5 = r10 != null ? r10.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0)) : null;
                                if (!(obj5 instanceof String)) {
                                    obj5 = null;
                                }
                                str2 = (String) obj5;
                            } catch (Exception e4) {
                                e = e4;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                                str2 = null;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            j2 = j4;
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str6 = str2;
                        ᛳᛵᛵᛵ r11 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        objArr = new Object[0];
                        if (obj7 != null) {
                            try {
                                int i4 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r14 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj7);
                                ((ᛷᛵᲁᛶ) r14.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r16 = r14.ᛳᲈᲁᛲ();
                                r16.ᛸᛲᛵᲁ();
                                r16.ᲈᛵᲇᛶ = "getAlias";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                                r0 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r16.ᛶᛴᛵᲁ());
                                if (r0 != null) {
                                    obj4 = r0.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                                } else {
                                    obj4 = null;
                                }
                            } catch (Exception e6) {
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e6);
                                str3 = null;
                            }
                        } else {
                            obj4 = null;
                        }
                        if (!(obj4 instanceof String)) {
                            obj4 = null;
                        }
                        str3 = (String) obj4;
                        if (str3 == null) {
                            str3 = "";
                        }
                        r7 = new ᲁᲈᛵᲀ(strValueOf, str6, str3);
                    } else {
                        j2 = j4;
                    }
                    if (!(obj5 instanceof String)) {
                        obj5 = null;
                    }
                    str2 = (String) obj5;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str7 = str2;
                    ᛳᛵᛵᛵ r17 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    objArr = new Object[0];
                    if (obj7 != null) {
                        int i5 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r18 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj7);
                        ((ᛷᛵᲁᛶ) r18.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r19 = r18.ᛳᲈᲁᛲ();
                        r19.ᛸᛲᛵᲁ();
                        r19.ᲈᛵᲇᛶ = "getAlias";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        r0 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r19.ᛶᛴᛵᲁ());
                        if (r0 != null) {
                            obj4 = r0.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                        } else {
                            obj4 = null;
                        }
                    } else {
                        obj4 = null;
                    }
                    if (!(obj4 instanceof String)) {
                        obj4 = null;
                    }
                    str3 = (String) obj4;
                    if (str3 == null) {
                        str3 = "";
                    }
                    r7 = new ᲁᲈᛵᲀ(strValueOf, str7, str3);
                }
                if (r7 != null) {
                    arrayList.add(r7);
                }
                j3 = j;
                j4 = j2;
            } else {
                j = j3;
            }
            if (!(obj6 instanceof Long)) {
                obj6 = null;
            }
            l = (Long) obj6;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            strValueOf = String.valueOf(jLongValue);
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strValueOf, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850485673725952L))) {
                j2 = j4;
                r7 = null;
            } else {
                j2 = j4;
                r7 = null;
            }
            if (r7 != null) {
                arrayList.add(r7);
            }
            j3 = j;
            j4 = j2;
        }
        long j5 = j3;
        long j6 = j4;
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        ᛳᛵᛵᛵ r20 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        Object[] objArr5 = new Object[0];
        if (obj != null) {
            try {
                int i6 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r21 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r21.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r22 = r21.ᛳᲈᲁᛲ();
                r22.ᛸᛲᛵᲁ();
                r22.ᲈᛵᲇᛶ = "getMemberIds";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                ᛴᛳᲁᛳ r23 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r22.ᛶᛴᛵᲁ());
                if (r23 != null) {
                    obj3 = r23.ᛶᲈᛸ(Arrays.copyOf(objArr5, 0));
                } else {
                    obj3 = null;
                }
                if (!(obj3 instanceof List)) {
                    obj3 = null;
                }
                list2 = (List) obj3;
            } catch (Exception e7) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j6);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e7);
            }
        } else {
            obj3 = null;
            if (!(obj3 instanceof List)) {
                obj3 = null;
            }
            list2 = (List) obj3;
        }
        if (list2 != null) {
            list3 = list2;
        }
        ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().toString());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj8 : arrayList2) {
            String str8 = (String) obj8;
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str8, str) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str8, "0") && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str8, "-1")) {
                arrayList3.add(obj8);
            }
        }
        ArrayList arrayList4 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(new ᲁᲈᛵᲀ((String) it2.next(), "", ""));
        }
        return arrayList4;
    }

    public static void ᲁᛱᲀᲈ(ᛵᛸᛶᛳ r3) {
        Method method;
        Object objInvoke;
        r3.getClass();
        Object obj = ᛶᛲᲁᲀ();
        r3.getClass();
        if (obj == null || (method = ᲈᛵᛵᲇ.ᛸᲁᲈᲀ) == null) {
            return;
        }
        try {
            objInvoke = method.invoke(obj, null);
        } catch (Throwable th) {
            objInvoke = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
        if (th2 != null) {
            String str = "requestConversationListRefresh error: " + th2.getMessage();
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
        }
    }

    public static void ᲁᛳᛵᲀ(ᲀᛸᛵ r3) {
        Object objInvoke;
        if (r3 != null) {
            Collection collection = r3.ᲇᛲᛲᛳ;
            if (collection != null) {
                synchronized (collection) {
                    collection.remove(r3.ᲈᛵᲇᛶ);
                }
                return;
            }
            Method method = ᲈᛵᛵᲇ.ᛶᛱᛳᛸ;
            if (method != null) {
                try {
                    method.setAccessible(true);
                    objInvoke = method.invoke(r3.ᛶᛴᛵᲁ, r3.ᲈᛵᲇᛶ);
                } catch (Throwable th) {
                    objInvoke = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                if (th2 != null) {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("注销抖音收藏表情监听失败", th2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0042  */
    public static String ᲁᛵᛵᛶ(Object obj) {
        Object obj2;
        ᛳᛵᛵᛵ r0 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        Object[] objArr = new Object[0];
        Object obj3 = null;
        if (obj != null) {
            try {
                int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r4 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r4.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r5 = r4.ᛳᲈᲁᛲ();
                r5.ᛸᛲᛵᲁ();
                r5.ᲈᛵᲇᛶ = "getDisplayAvatar";
                ᛴᛳᲁᛳ r1 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r5.ᛶᛴᛵᲁ());
                if (r1 != null) {
                    obj2 = r1.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                } else {
                    obj2 = null;
                }
            } catch (Exception e) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
            }
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            obj2 = null;
        }
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᲈᛶᛴᲁ r7 = ᲇᛸᛴᲇ.ᛴᛸᲁᛷ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(new Object[]{obj2, ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, "avatar_thumb"), ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, "avatar_larger")}));
        ᛳᲇᲇᲀ r2 = new ᛳᲇᲇᲀ((byte) 19);
        ᛵᛱᲇᲇ r3 = new ᛵᛱᲇᲇ(r7);
        while (r3.hasNext()) {
            Object obj4 = r2.ᲁᲈᲁᛶ(r3.next());
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj4)) {
                obj3 = obj4;
                break;
            }
        }
        String str = (String) obj3;
        return str == null ? "" : str;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    public static Object ᲁᲈᛳᛸ() {
        Object objInvoke;
        Method method;
        Object objInvoke2;
        Method method2 = ᲈᛵᛵᲇ.ᛳᛱᲈᛳ;
        if (method2 != null) {
            try {
                objInvoke = method2.invoke(null, null);
            } catch (Throwable th) {
                objInvoke = new ᛴᲇᛴᛶ(th);
            }
            Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
            if (th2 != null) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("getIMService error", th2);
            }
            if (objInvoke instanceof ᛴᲇᛴᛶ) {
                objInvoke = null;
            }
        } else {
            objInvoke = null;
        }
        if (objInvoke == null || (method = ᲈᛵᛵᲇ.ᛷᲀᛸᛶ) == null) {
            return null;
        }
        try {
            objInvoke2 = method.invoke(objInvoke, null);
        } catch (Throwable th3) {
            objInvoke2 = new ᛴᲇᛴᛶ(th3);
        }
        Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke2);
        if (th4 != null) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("getContactService error", th4);
        }
        if (objInvoke2 instanceof ᛴᲇᛴᛶ) {
            return null;
        }
        return objInvoke2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025b A[Catch: Exception -> 0x026e, TryCatch #2 {Exception -> 0x026e, blocks: (B:99:0x0237, B:101:0x025b, B:103:0x0265, B:106:0x026a), top: B:247:0x0237 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0264  */
    /* JADX WARN: Code duplicated, block: B:105:0x0269  */
    /* JADX WARN: Code duplicated, block: B:111:0x0282  */
    /* JADX WARN: Code duplicated, block: B:123:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:169:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:172:0x03df  */
    /* JADX WARN: Code duplicated, block: B:174:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:211:0x04b8 A[Catch: all -> 0x0520, PHI: r14
  0x04b8: PHI (r14v4 java.lang.Object) = (r14v3 java.lang.Object), (r14v11 java.lang.Object) binds: [B:194:0x046d, B:209:0x04b4] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0520, blocks: (B:183:0x0418, B:185:0x041e, B:187:0x0422, B:188:0x042f, B:190:0x0435, B:192:0x0444, B:193:0x044d, B:200:0x048a, B:202:0x0490, B:203:0x04a7, B:207:0x04ae, B:213:0x04bf, B:199:0x0484, B:211:0x04b8, B:215:0x04c6, B:217:0x04d6, B:219:0x0503, B:221:0x050a, B:224:0x050f, B:196:0x0474), top: B:243:0x0418, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x0237 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x009e  */
    /* JADX WARN: Code duplicated, block: B:253:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x01df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x028c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x0402 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ef A[Catch: Exception -> 0x0107, TryCatch #9 {Exception -> 0x0107, blocks: (B:33:0x00d1, B:35:0x00ef, B:40:0x00ff, B:43:0x0104), top: B:261:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:42:0x0103  */
    /* JADX WARN: Code duplicated, block: B:49:0x0121 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:54:0x014f A[Catch: Exception -> 0x0161, TryCatch #12 {Exception -> 0x0161, blocks: (B:52:0x012b, B:54:0x014f, B:56:0x0159, B:59:0x015e), top: B:267:0x012b }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0158  */
    /* JADX WARN: Code duplicated, block: B:58:0x015d  */
    /* JADX WARN: Code duplicated, block: B:65:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a9 A[Catch: Exception -> 0x01bb, TryCatch #8 {Exception -> 0x01bb, blocks: (B:68:0x0185, B:70:0x01a9, B:72:0x01b3, B:75:0x01b8), top: B:259:0x0185 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:86:0x0203 A[Catch: Exception -> 0x0215, TryCatch #6 {Exception -> 0x0215, blocks: (B:84:0x01df, B:86:0x0203, B:88:0x020d, B:91:0x0212), top: B:255:0x01df }] */
    /* JADX WARN: Code duplicated, block: B:87:0x020c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0211  */
    /* JADX WARN: Code duplicated, block: B:97:0x022f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v5 */
    public static List ᲁᲈᲁᛶ() {
        int i;
        long j;
        long j2;
        ?? r0;
        ᲇᲀᛶᛲ r1;
        Object objInvoke;
        long j3;
        Boolean bool;
        String str;
        Object obj;
        String str2;
        Object obj2;
        long j4;
        Boolean bool2;
        boolean z;
        String str3;
        Object[] objArr;
        long j5;
        Boolean bool3;
        boolean z2;
        Object[] objArr2;
        Boolean bool4;
        ᛴᛳᲁᛳ r2;
        Object obj3;
        Object[] objArr3;
        String str4;
        ᛴᛳᲁᛳ r3;
        Object obj4;
        Object[] objArr4;
        Boolean bool5;
        ᛴᛳᲁᛳ r4;
        Object obj5;
        Object[] objArr5;
        Boolean bool6;
        ᛴᛳᲁᛳ r5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9 = ᛶᛲᲁᲀ();
        ᛶᛳᛲᲇ r6 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (obj9 == null) {
            return r6;
        }
        List list = ᲇᲈᛷᲈ(obj9, ᲈᛵᛵᲇ.ᛲᲁᛷᛶ);
        boolean zIsEmpty = list.isEmpty();
        ᛵᛸᛶᛳ r7 = ᛶᛴᛵᲁ;
        if (zIsEmpty) {
            Method method = ᲈᛵᛵᲇ.ᲀᛷᛲᲈ;
            r7.getClass();
            list = ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(ᲇᲈᛷᲈ(obj9, method), new ᛵᛷᛶ(r7, (byte) 5));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            i = 0;
            j = -940770181255168L;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            r7.getClass();
            ᛳᛵᛵᛵ r8 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851258767839232L);
            Object[] objArr6 = new Object[0];
            if (next != null) {
                try {
                    int i2 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    j4 = -1027240757825536L;
                    try {
                        ᛷᛲᛴᛵ r9 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                        ((ᛷᛵᲁᛶ) r9.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r10 = r9.ᛳᲈᲁᛲ();
                        r10.ᛸᛲᛵᲁ();
                        r10.ᲈᛵᲇᛶ = str5;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r11 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r10.ᛶᛴᛵᲁ());
                        obj8 = r11 != null ? r11.ᛶᲈᛸ(Arrays.copyOf(objArr6, 0)) : null;
                        if (!(obj8 instanceof Boolean)) {
                            obj8 = null;
                        }
                        bool2 = (Boolean) obj8;
                    } catch (Exception e) {
                        e = e;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                        bool2 = null;
                    }
                } catch (Exception e2) {
                    e = e2;
                    j4 = -1027240757825536L;
                }
                z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool2, Boolean.TRUE);
                ᛳᛵᛵᛵ r12 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851387616858112L);
                objArr = new Object[0];
                if (next != null) {
                    try {
                        int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r15 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                        j5 = -940804540993536L;
                        try {
                            ((ᛷᛵᲁᛶ) r15.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r13 = r15.ᛳᲈᲁᛲ();
                            r13.ᛸᛲᛵᲁ();
                            r13.ᲈᛵᲇᛶ = str3;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            ᛴᛳᲁᛳ r14 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r13.ᛶᛴᛵᲁ());
                            obj7 = r14 != null ? r14.ᛶᲈᛸ(Arrays.copyOf(objArr, 0)) : null;
                            if (!(obj7 instanceof Boolean)) {
                                obj7 = null;
                            }
                            bool3 = (Boolean) obj7;
                        } catch (Exception e3) {
                            e = e3;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                            bool3 = null;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        j5 = -940804540993536L;
                    }
                    z2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool3, Boolean.TRUE);
                    if (z || z2) {
                        ᛳᛵᛵᛵ r16 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        objArr2 = new Object[0];
                        if (next != null) {
                            try {
                                int i4 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r17 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r17.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r18 = r17.ᛳᲈᲁᛲ();
                                r18.ᛸᛲᛵᲁ();
                                r18.ᲈᛵᲇᛶ = "isDeleted";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r18.ᛶᛴᛵᲁ());
                                if (r2 != null) {
                                    obj3 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                                } else {
                                    obj3 = null;
                                }
                            } catch (Exception e5) {
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e5);
                                bool4 = null;
                            }
                        } else {
                            obj3 = null;
                        }
                        if (!(obj3 instanceof Boolean)) {
                            obj3 = null;
                        }
                        bool4 = (Boolean) obj3;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool4, Boolean.TRUE)) {
                            if (z2) {
                                ᛳᛵᛵᛵ r19 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                objArr5 = new Object[0];
                                if (next != null) {
                                    try {
                                        int i5 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r20 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r20.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r21 = r20.ᛳᲈᲁᛲ();
                                        r21.ᛸᛲᛵᲁ();
                                        r21.ᲈᛵᲇᛶ = "isDissolved";
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21.ᛶᛴᛵᲁ());
                                        if (r5 != null) {
                                            obj6 = r5.ᛶᲈᛸ(Arrays.copyOf(objArr5, 0));
                                        } else {
                                            obj6 = null;
                                        }
                                    } catch (Exception e6) {
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e6);
                                        bool6 = null;
                                    }
                                } else {
                                    obj6 = null;
                                }
                                if (!(obj6 instanceof Boolean)) {
                                    obj6 = null;
                                }
                                bool6 = (Boolean) obj6;
                                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool6, Boolean.TRUE)) {
                                    if (z2) {
                                        ᛳᛵᛵᛵ r22 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                        objArr4 = new Object[0];
                                        if (next != null) {
                                            try {
                                                int i6 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                                ᛷᛲᛴᛵ r23 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                                ((ᛷᛵᲁᛶ) r23.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                                ᛱᛱᛷᛲ r24 = r23.ᛳᲈᲁᛲ();
                                                r24.ᛸᛲᛵᲁ();
                                                r24.ᲈᛵᲇᛶ = "isMember";
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                                r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r24.ᛶᛴᛵᲁ());
                                                if (r4 != null) {
                                                    obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                                                } else {
                                                    obj5 = null;
                                                }
                                            } catch (Exception e7) {
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e7);
                                                bool5 = null;
                                            }
                                        } else {
                                            obj5 = null;
                                        }
                                        if (!(obj5 instanceof Boolean)) {
                                            obj5 = null;
                                        }
                                        bool5 = (Boolean) obj5;
                                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                                            ᛳᛵᛵᛵ r25 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                            objArr3 = new Object[0];
                                            if (next != null) {
                                                try {
                                                    int i7 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                                    ᛷᛲᛴᛵ r26 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                                    ((ᛷᛵᲁᛶ) r26.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                                    ᛱᛱᛷᛲ r27 = r26.ᛳᲈᲁᛲ();
                                                    r27.ᛸᛲᛵᲁ();
                                                    r27.ᲈᛵᲇᛶ = "getConversationId";
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                                    r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r27.ᛶᛴᛵᲁ());
                                                    if (r3 != null) {
                                                        obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                                    } else {
                                                        obj4 = null;
                                                    }
                                                } catch (Exception e8) {
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e8);
                                                    str4 = null;
                                                }
                                            } else {
                                                obj4 = null;
                                            }
                                            if (!(obj4 instanceof String)) {
                                                obj4 = null;
                                            }
                                            str4 = (String) obj4;
                                            if (str4 == null) {
                                                str4 = "";
                                            }
                                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                                        }
                                    } else {
                                        ᛳᛵᛵᛵ r28 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                        objArr3 = new Object[0];
                                        if (next != null) {
                                            int i8 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                            ᛷᛲᛴᛵ r29 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                            ((ᛷᛵᲁᛶ) r29.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                            ᛱᛱᛷᛲ r210 = r29.ᛳᲈᲁᛲ();
                                            r210.ᛸᛲᛵᲁ();
                                            r210.ᲈᛵᲇᛶ = "getConversationId";
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                            r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r210.ᛶᛴᛵᲁ());
                                            if (r3 != null) {
                                                obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                            } else {
                                                obj4 = null;
                                            }
                                        } else {
                                            obj4 = null;
                                        }
                                        if (!(obj4 instanceof String)) {
                                            obj4 = null;
                                        }
                                        str4 = (String) obj4;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                                    }
                                }
                            } else if (z2) {
                                ᛳᛵᛵᛵ r211 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                objArr4 = new Object[0];
                                if (next != null) {
                                    int i9 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r212 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r212.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r213 = r212.ᛳᲈᲁᛲ();
                                    r213.ᛸᛲᛵᲁ();
                                    r213.ᲈᛵᲇᛶ = "isMember";
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                    r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r213.ᛶᛴᛵᲁ());
                                    if (r4 != null) {
                                        obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                                    } else {
                                        obj5 = null;
                                    }
                                } else {
                                    obj5 = null;
                                }
                                if (!(obj5 instanceof Boolean)) {
                                    obj5 = null;
                                }
                                bool5 = (Boolean) obj5;
                                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                                    ᛳᛵᛵᛵ r214 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i10 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r215 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r215.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r216 = r215.ᛳᲈᲁᛲ();
                                        r216.ᛸᛲᛵᲁ();
                                        r216.ᲈᛵᲇᛶ = "getConversationId";
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r216.ᛶᛴᛵᲁ());
                                        if (r3 != null) {
                                            obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                        } else {
                                            obj4 = null;
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                    if (!(obj4 instanceof String)) {
                                        obj4 = null;
                                    }
                                    str4 = (String) obj4;
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                                }
                            } else {
                                ᛳᛵᛵᛵ r217 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i11 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r218 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r218.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r219 = r218.ᛳᲈᲁᛲ();
                                    r219.ᛸᛲᛵᲁ();
                                    r219.ᲈᛵᲇᛶ = "getConversationId";
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                    r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r219.ᛶᛴᛵᲁ());
                                    if (r3 != null) {
                                        obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                    } else {
                                        obj4 = null;
                                    }
                                } else {
                                    obj4 = null;
                                }
                                if (!(obj4 instanceof String)) {
                                    obj4 = null;
                                }
                                str4 = (String) obj4;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                            }
                        }
                    }
                    if (i != 0) {
                        arrayList.add(next);
                    }
                } else {
                    j5 = -940804540993536L;
                }
                if (!(obj7 instanceof Boolean)) {
                    obj7 = null;
                }
                bool3 = (Boolean) obj7;
                z2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool3, Boolean.TRUE);
                if (z) {
                    ᛳᛵᛵᛵ r110 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    objArr2 = new Object[0];
                    if (next != null) {
                        int i12 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                        ((ᛷᛵᲁᛶ) r111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r112 = r111.ᛳᲈᲁᛲ();
                        r112.ᛸᛲᛵᲁ();
                        r112.ᲈᛵᲇᛶ = "isDeleted";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                        r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r112.ᛶᛴᛵᲁ());
                        if (r2 != null) {
                            obj3 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                        } else {
                            obj3 = null;
                        }
                    } else {
                        obj3 = null;
                    }
                    if (!(obj3 instanceof Boolean)) {
                        obj3 = null;
                    }
                    bool4 = (Boolean) obj3;
                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool4, Boolean.TRUE)) {
                        if (z2) {
                            ᛳᛵᛵᛵ r113 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr5 = new Object[0];
                            if (next != null) {
                                int i13 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r220 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r220.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r221 = r220.ᛳᲈᲁᛲ();
                                r221.ᛸᛲᛵᲁ();
                                r221.ᲈᛵᲇᛶ = "isDissolved";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r221.ᛶᛴᛵᲁ());
                                if (r5 != null) {
                                    obj6 = r5.ᛶᲈᛸ(Arrays.copyOf(objArr5, 0));
                                } else {
                                    obj6 = null;
                                }
                            } else {
                                obj6 = null;
                            }
                            if (!(obj6 instanceof Boolean)) {
                                obj6 = null;
                            }
                            bool6 = (Boolean) obj6;
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool6, Boolean.TRUE)) {
                                if (z2) {
                                    ᛳᛵᛵᛵ r2110 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    objArr4 = new Object[0];
                                    if (next != null) {
                                        int i14 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r2111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r2111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r2112 = r2111.ᛳᲈᲁᛲ();
                                        r2112.ᛸᛲᛵᲁ();
                                        r2112.ᲈᛵᲇᛶ = "isMember";
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2112.ᛶᛴᛵᲁ());
                                        if (r4 != null) {
                                            obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                                        } else {
                                            obj5 = null;
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                    if (!(obj5 instanceof Boolean)) {
                                        obj5 = null;
                                    }
                                    bool5 = (Boolean) obj5;
                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                                        ᛳᛵᛵᛵ r2113 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                        objArr3 = new Object[0];
                                        if (next != null) {
                                            int i15 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                            ᛷᛲᛴᛵ r2114 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                            ((ᛷᛵᲁᛶ) r2114.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                            ᛱᛱᛷᛲ r2115 = r2114.ᛳᲈᲁᛲ();
                                            r2115.ᛸᛲᛵᲁ();
                                            r2115.ᲈᛵᲇᛶ = "getConversationId";
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                            r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2115.ᛶᛴᛵᲁ());
                                            if (r3 != null) {
                                                obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                            } else {
                                                obj4 = null;
                                            }
                                        } else {
                                            obj4 = null;
                                        }
                                        if (!(obj4 instanceof String)) {
                                            obj4 = null;
                                        }
                                        str4 = (String) obj4;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                                    }
                                } else {
                                    ᛳᛵᛵᛵ r2116 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i16 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r2117 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r2117.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r2118 = r2117.ᛳᲈᲁᛲ();
                                        r2118.ᛸᛲᛵᲁ();
                                        r2118.ᲈᛵᲇᛶ = "getConversationId";
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2118.ᛶᛴᛵᲁ());
                                        if (r3 != null) {
                                            obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                        } else {
                                            obj4 = null;
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                    if (!(obj4 instanceof String)) {
                                        obj4 = null;
                                    }
                                    str4 = (String) obj4;
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                                }
                            }
                        } else if (z2) {
                            ᛳᛵᛵᛵ r2119 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr4 = new Object[0];
                            if (next != null) {
                                int i17 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r21110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r21110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r21111 = r21110.ᛳᲈᲁᛲ();
                                r21111.ᛸᛲᛵᲁ();
                                r21111.ᲈᛵᲇᛶ = "isMember";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21111.ᛶᛴᛵᲁ());
                                if (r4 != null) {
                                    obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                                } else {
                                    obj5 = null;
                                }
                            } else {
                                obj5 = null;
                            }
                            if (!(obj5 instanceof Boolean)) {
                                obj5 = null;
                            }
                            bool5 = (Boolean) obj5;
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                                ᛳᛵᛵᛵ r21112 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i18 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r21113 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r21113.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r21114 = r21113.ᛳᲈᲁᛲ();
                                    r21114.ᛸᛲᛵᲁ();
                                    r21114.ᲈᛵᲇᛶ = "getConversationId";
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                    r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21114.ᛶᛴᛵᲁ());
                                    if (r3 != null) {
                                        obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                    } else {
                                        obj4 = null;
                                    }
                                } else {
                                    obj4 = null;
                                }
                                if (!(obj4 instanceof String)) {
                                    obj4 = null;
                                }
                                str4 = (String) obj4;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                            }
                        } else {
                            ᛳᛵᛵᛵ r21115 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr3 = new Object[0];
                            if (next != null) {
                                int i19 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r21116 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r21116.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r21117 = r21116.ᛳᲈᲁᛲ();
                                r21117.ᛸᛲᛵᲁ();
                                r21117.ᲈᛵᲇᛶ = "getConversationId";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21117.ᛶᛴᛵᲁ());
                                if (r3 != null) {
                                    obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                } else {
                                    obj4 = null;
                                }
                            } else {
                                obj4 = null;
                            }
                            if (!(obj4 instanceof String)) {
                                obj4 = null;
                            }
                            str4 = (String) obj4;
                            if (str4 == null) {
                                str4 = "";
                            }
                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                        }
                    }
                } else {
                    ᛳᛵᛵᛵ r114 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    objArr2 = new Object[0];
                    if (next != null) {
                        int i110 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                        ((ᛷᛵᲁᛶ) r115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r116 = r115.ᛳᲈᲁᛲ();
                        r116.ᛸᛲᛵᲁ();
                        r116.ᲈᛵᲇᛶ = "isDeleted";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                        r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r116.ᛶᛴᛵᲁ());
                        if (r2 != null) {
                            obj3 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                        } else {
                            obj3 = null;
                        }
                    } else {
                        obj3 = null;
                    }
                    if (!(obj3 instanceof Boolean)) {
                        obj3 = null;
                    }
                    bool4 = (Boolean) obj3;
                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool4, Boolean.TRUE)) {
                        if (z2) {
                            ᛳᛵᛵᛵ r117 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr5 = new Object[0];
                            if (next != null) {
                                int i111 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r222 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r222.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r223 = r222.ᛳᲈᲁᛲ();
                                r223.ᛸᛲᛵᲁ();
                                r223.ᲈᛵᲇᛶ = "isDissolved";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r223.ᛶᛴᛵᲁ());
                                if (r5 != null) {
                                    obj6 = r5.ᛶᲈᛸ(Arrays.copyOf(objArr5, 0));
                                } else {
                                    obj6 = null;
                                }
                            } else {
                                obj6 = null;
                            }
                            if (!(obj6 instanceof Boolean)) {
                                obj6 = null;
                            }
                            bool6 = (Boolean) obj6;
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool6, Boolean.TRUE)) {
                                if (z2) {
                                    ᛳᛵᛵᛵ r21118 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    objArr4 = new Object[0];
                                    if (next != null) {
                                        int i112 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r21119 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r21119.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r211110 = r21119.ᛳᲈᲁᛲ();
                                        r211110.ᛸᛲᛵᲁ();
                                        r211110.ᲈᛵᲇᛶ = "isMember";
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r211110.ᛶᛴᛵᲁ());
                                        if (r4 != null) {
                                            obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                                        } else {
                                            obj5 = null;
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                    if (!(obj5 instanceof Boolean)) {
                                        obj5 = null;
                                    }
                                    bool5 = (Boolean) obj5;
                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                                        ᛳᛵᛵᛵ r211111 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                        objArr3 = new Object[0];
                                        if (next != null) {
                                            int i113 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                            ᛷᛲᛴᛵ r211112 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                            ((ᛷᛵᲁᛶ) r211112.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                            ᛱᛱᛷᛲ r211113 = r211112.ᛳᲈᲁᛲ();
                                            r211113.ᛸᛲᛵᲁ();
                                            r211113.ᲈᛵᲇᛶ = "getConversationId";
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                            r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r211113.ᛶᛴᛵᲁ());
                                            if (r3 != null) {
                                                obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                            } else {
                                                obj4 = null;
                                            }
                                        } else {
                                            obj4 = null;
                                        }
                                        if (!(obj4 instanceof String)) {
                                            obj4 = null;
                                        }
                                        str4 = (String) obj4;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                                    }
                                } else {
                                    ᛳᛵᛵᛵ r211114 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i114 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r211115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r211115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r211116 = r211115.ᛳᲈᲁᛲ();
                                        r211116.ᛸᛲᛵᲁ();
                                        r211116.ᲈᛵᲇᛶ = "getConversationId";
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r211116.ᛶᛴᛵᲁ());
                                        if (r3 != null) {
                                            obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                        } else {
                                            obj4 = null;
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                    if (!(obj4 instanceof String)) {
                                        obj4 = null;
                                    }
                                    str4 = (String) obj4;
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                                }
                            }
                        } else if (z2) {
                            ᛳᛵᛵᛵ r211117 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr4 = new Object[0];
                            if (next != null) {
                                int i115 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r211118 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r211118.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r211119 = r211118.ᛳᲈᲁᛲ();
                                r211119.ᛸᛲᛵᲁ();
                                r211119.ᲈᛵᲇᛶ = "isMember";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r211119.ᛶᛴᛵᲁ());
                                if (r4 != null) {
                                    obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                                } else {
                                    obj5 = null;
                                }
                            } else {
                                obj5 = null;
                            }
                            if (!(obj5 instanceof Boolean)) {
                                obj5 = null;
                            }
                            bool5 = (Boolean) obj5;
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                                ᛳᛵᛵᛵ r2111110 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i116 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r2111111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r2111111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r2111112 = r2111111.ᛳᲈᲁᛲ();
                                    r2111112.ᛸᛲᛵᲁ();
                                    r2111112.ᲈᛵᲇᛶ = "getConversationId";
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                    r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2111112.ᛶᛴᛵᲁ());
                                    if (r3 != null) {
                                        obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                    } else {
                                        obj4 = null;
                                    }
                                } else {
                                    obj4 = null;
                                }
                                if (!(obj4 instanceof String)) {
                                    obj4 = null;
                                }
                                str4 = (String) obj4;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                            }
                        } else {
                            ᛳᛵᛵᛵ r2111113 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr3 = new Object[0];
                            if (next != null) {
                                int i117 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r2111114 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r2111114.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r2111115 = r2111114.ᛳᲈᲁᛲ();
                                r2111115.ᛸᛲᛵᲁ();
                                r2111115.ᲈᛵᲇᛶ = "getConversationId";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2111115.ᛶᛴᛵᲁ());
                                if (r3 != null) {
                                    obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                } else {
                                    obj4 = null;
                                }
                            } else {
                                obj4 = null;
                            }
                            if (!(obj4 instanceof String)) {
                                obj4 = null;
                            }
                            str4 = (String) obj4;
                            if (str4 == null) {
                                str4 = "";
                            }
                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                        }
                    }
                }
                if (i != 0) {
                    arrayList.add(next);
                }
            } else {
                j4 = -1027240757825536L;
            }
            if (!(obj8 instanceof Boolean)) {
                obj8 = null;
            }
            bool2 = (Boolean) obj8;
            z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool2, Boolean.TRUE);
            ᛳᛵᛵᛵ r118 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851387616858112L);
            objArr = new Object[0];
            if (next != null) {
                int i20 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r119 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                j5 = -940804540993536L;
                ((ᛷᛵᲁᛶ) r119.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r120 = r119.ᛳᲈᲁᛲ();
                r120.ᛸᛲᛵᲁ();
                r120.ᲈᛵᲇᛶ = str3;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                ᛴᛳᲁᛳ r121 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r120.ᛶᛴᛵᲁ());
                if (r121 != null) {
                }
                if (!(obj7 instanceof Boolean)) {
                    obj7 = null;
                }
                bool3 = (Boolean) obj7;
                z2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool3, Boolean.TRUE);
                if (z) {
                    ᛳᛵᛵᛵ r1110 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    objArr2 = new Object[0];
                    if (next != null) {
                        int i118 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r1111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                        ((ᛷᛵᲁᛶ) r1111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r1112 = r1111.ᛳᲈᲁᛲ();
                        r1112.ᛸᛲᛵᲁ();
                        r1112.ᲈᛵᲇᛶ = "isDeleted";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                        r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r1112.ᛶᛴᛵᲁ());
                        if (r2 != null) {
                            obj3 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                        } else {
                            obj3 = null;
                        }
                    } else {
                        obj3 = null;
                    }
                    if (!(obj3 instanceof Boolean)) {
                        obj3 = null;
                    }
                    bool4 = (Boolean) obj3;
                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool4, Boolean.TRUE)) {
                        if (z2) {
                            ᛳᛵᛵᛵ r1113 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr5 = new Object[0];
                            if (next != null) {
                                int i119 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r224 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r224.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r225 = r224.ᛳᲈᲁᛲ();
                                r225.ᛸᛲᛵᲁ();
                                r225.ᲈᛵᲇᛶ = "isDissolved";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r225.ᛶᛴᛵᲁ());
                                if (r5 != null) {
                                    obj6 = r5.ᛶᲈᛸ(Arrays.copyOf(objArr5, 0));
                                } else {
                                    obj6 = null;
                                }
                            } else {
                                obj6 = null;
                            }
                            if (!(obj6 instanceof Boolean)) {
                                obj6 = null;
                            }
                            bool6 = (Boolean) obj6;
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool6, Boolean.TRUE)) {
                                if (z2) {
                                    ᛳᛵᛵᛵ r2111116 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    objArr4 = new Object[0];
                                    if (next != null) {
                                        int i1110 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r2111117 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r2111117.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r2111118 = r2111117.ᛳᲈᲁᛲ();
                                        r2111118.ᛸᛲᛵᲁ();
                                        r2111118.ᲈᛵᲇᛶ = "isMember";
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2111118.ᛶᛴᛵᲁ());
                                        if (r4 != null) {
                                            obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                                        } else {
                                            obj5 = null;
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                    if (!(obj5 instanceof Boolean)) {
                                        obj5 = null;
                                    }
                                    bool5 = (Boolean) obj5;
                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                                        ᛳᛵᛵᛵ r2111119 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                        objArr3 = new Object[0];
                                        if (next != null) {
                                            int i1111 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                            ᛷᛲᛴᛵ r21111110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                            ((ᛷᛵᲁᛶ) r21111110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                            ᛱᛱᛷᛲ r21111111 = r21111110.ᛳᲈᲁᛲ();
                                            r21111111.ᛸᛲᛵᲁ();
                                            r21111111.ᲈᛵᲇᛶ = "getConversationId";
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                            r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21111111.ᛶᛴᛵᲁ());
                                            if (r3 != null) {
                                                obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                            } else {
                                                obj4 = null;
                                            }
                                        } else {
                                            obj4 = null;
                                        }
                                        if (!(obj4 instanceof String)) {
                                            obj4 = null;
                                        }
                                        str4 = (String) obj4;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                                    }
                                } else {
                                    ᛳᛵᛵᛵ r21111112 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i1112 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r21111113 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r21111113.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r21111114 = r21111113.ᛳᲈᲁᛲ();
                                        r21111114.ᛸᛲᛵᲁ();
                                        r21111114.ᲈᛵᲇᛶ = "getConversationId";
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21111114.ᛶᛴᛵᲁ());
                                        if (r3 != null) {
                                            obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                        } else {
                                            obj4 = null;
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                    if (!(obj4 instanceof String)) {
                                        obj4 = null;
                                    }
                                    str4 = (String) obj4;
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                                }
                            }
                        } else if (z2) {
                            ᛳᛵᛵᛵ r21111115 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr4 = new Object[0];
                            if (next != null) {
                                int i1113 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r21111116 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r21111116.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r21111117 = r21111116.ᛳᲈᲁᛲ();
                                r21111117.ᛸᛲᛵᲁ();
                                r21111117.ᲈᛵᲇᛶ = "isMember";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21111117.ᛶᛴᛵᲁ());
                                if (r4 != null) {
                                    obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                                } else {
                                    obj5 = null;
                                }
                            } else {
                                obj5 = null;
                            }
                            if (!(obj5 instanceof Boolean)) {
                                obj5 = null;
                            }
                            bool5 = (Boolean) obj5;
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                                ᛳᛵᛵᛵ r21111118 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i1114 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r21111119 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r21111119.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r211111110 = r21111119.ᛳᲈᲁᛲ();
                                    r211111110.ᛸᛲᛵᲁ();
                                    r211111110.ᲈᛵᲇᛶ = "getConversationId";
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                    r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r211111110.ᛶᛴᛵᲁ());
                                    if (r3 != null) {
                                        obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                    } else {
                                        obj4 = null;
                                    }
                                } else {
                                    obj4 = null;
                                }
                                if (!(obj4 instanceof String)) {
                                    obj4 = null;
                                }
                                str4 = (String) obj4;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                            }
                        } else {
                            ᛳᛵᛵᛵ r211111111 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr3 = new Object[0];
                            if (next != null) {
                                int i1115 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r211111112 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r211111112.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r211111113 = r211111112.ᛳᲈᲁᛲ();
                                r211111113.ᛸᛲᛵᲁ();
                                r211111113.ᲈᛵᲇᛶ = "getConversationId";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r211111113.ᛶᛴᛵᲁ());
                                if (r3 != null) {
                                    obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                } else {
                                    obj4 = null;
                                }
                            } else {
                                obj4 = null;
                            }
                            if (!(obj4 instanceof String)) {
                                obj4 = null;
                            }
                            str4 = (String) obj4;
                            if (str4 == null) {
                                str4 = "";
                            }
                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                        }
                    }
                } else {
                    ᛳᛵᛵᛵ r1114 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    objArr2 = new Object[0];
                    if (next != null) {
                        int i1116 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r1115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                        ((ᛷᛵᲁᛶ) r1115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r1116 = r1115.ᛳᲈᲁᛲ();
                        r1116.ᛸᛲᛵᲁ();
                        r1116.ᲈᛵᲇᛶ = "isDeleted";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                        r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r1116.ᛶᛴᛵᲁ());
                        if (r2 != null) {
                            obj3 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                        } else {
                            obj3 = null;
                        }
                    } else {
                        obj3 = null;
                    }
                    if (!(obj3 instanceof Boolean)) {
                        obj3 = null;
                    }
                    bool4 = (Boolean) obj3;
                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool4, Boolean.TRUE)) {
                        if (z2) {
                            ᛳᛵᛵᛵ r1117 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr5 = new Object[0];
                            if (next != null) {
                                int i1117 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r226 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r226.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r227 = r226.ᛳᲈᲁᛲ();
                                r227.ᛸᛲᛵᲁ();
                                r227.ᲈᛵᲇᛶ = "isDissolved";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r227.ᛶᛴᛵᲁ());
                                if (r5 != null) {
                                    obj6 = r5.ᛶᲈᛸ(Arrays.copyOf(objArr5, 0));
                                } else {
                                    obj6 = null;
                                }
                            } else {
                                obj6 = null;
                            }
                            if (!(obj6 instanceof Boolean)) {
                                obj6 = null;
                            }
                            bool6 = (Boolean) obj6;
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool6, Boolean.TRUE)) {
                                if (z2) {
                                    ᛳᛵᛵᛵ r211111114 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    objArr4 = new Object[0];
                                    if (next != null) {
                                        int i1118 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r211111115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r211111115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r211111116 = r211111115.ᛳᲈᲁᛲ();
                                        r211111116.ᛸᛲᛵᲁ();
                                        r211111116.ᲈᛵᲇᛶ = "isMember";
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r211111116.ᛶᛴᛵᲁ());
                                        if (r4 != null) {
                                            obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                                        } else {
                                            obj5 = null;
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                    if (!(obj5 instanceof Boolean)) {
                                        obj5 = null;
                                    }
                                    bool5 = (Boolean) obj5;
                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                                        ᛳᛵᛵᛵ r211111117 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                        objArr3 = new Object[0];
                                        if (next != null) {
                                            int i1119 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                            ᛷᛲᛴᛵ r211111118 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                            ((ᛷᛵᲁᛶ) r211111118.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                            ᛱᛱᛷᛲ r211111119 = r211111118.ᛳᲈᲁᛲ();
                                            r211111119.ᛸᛲᛵᲁ();
                                            r211111119.ᲈᛵᲇᛶ = "getConversationId";
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                            r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r211111119.ᛶᛴᛵᲁ());
                                            if (r3 != null) {
                                                obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                            } else {
                                                obj4 = null;
                                            }
                                        } else {
                                            obj4 = null;
                                        }
                                        if (!(obj4 instanceof String)) {
                                            obj4 = null;
                                        }
                                        str4 = (String) obj4;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                                    }
                                } else {
                                    ᛳᛵᛵᛵ r2111111110 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i11110 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r2111111111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r2111111111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r2111111112 = r2111111111.ᛳᲈᲁᛲ();
                                        r2111111112.ᛸᛲᛵᲁ();
                                        r2111111112.ᲈᛵᲇᛶ = "getConversationId";
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2111111112.ᛶᛴᛵᲁ());
                                        if (r3 != null) {
                                            obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                        } else {
                                            obj4 = null;
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                    if (!(obj4 instanceof String)) {
                                        obj4 = null;
                                    }
                                    str4 = (String) obj4;
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                                }
                            }
                        } else if (z2) {
                            ᛳᛵᛵᛵ r2111111113 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr4 = new Object[0];
                            if (next != null) {
                                int i11111 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r2111111114 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r2111111114.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r2111111115 = r2111111114.ᛳᲈᲁᛲ();
                                r2111111115.ᛸᛲᛵᲁ();
                                r2111111115.ᲈᛵᲇᛶ = "isMember";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2111111115.ᛶᛴᛵᲁ());
                                if (r4 != null) {
                                    obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                                } else {
                                    obj5 = null;
                                }
                            } else {
                                obj5 = null;
                            }
                            if (!(obj5 instanceof Boolean)) {
                                obj5 = null;
                            }
                            bool5 = (Boolean) obj5;
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                                ᛳᛵᛵᛵ r2111111116 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i11112 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r2111111117 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r2111111117.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r2111111118 = r2111111117.ᛳᲈᲁᛲ();
                                    r2111111118.ᛸᛲᛵᲁ();
                                    r2111111118.ᲈᛵᲇᛶ = "getConversationId";
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                    r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2111111118.ᛶᛴᛵᲁ());
                                    if (r3 != null) {
                                        obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                    } else {
                                        obj4 = null;
                                    }
                                } else {
                                    obj4 = null;
                                }
                                if (!(obj4 instanceof String)) {
                                    obj4 = null;
                                }
                                str4 = (String) obj4;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                            }
                        } else {
                            ᛳᛵᛵᛵ r2111111119 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr3 = new Object[0];
                            if (next != null) {
                                int i11113 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r21111111110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r21111111110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r21111111111 = r21111111110.ᛳᲈᲁᛲ();
                                r21111111111.ᛸᛲᛵᲁ();
                                r21111111111.ᲈᛵᲇᛶ = "getConversationId";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21111111111.ᛶᛴᛵᲁ());
                                if (r3 != null) {
                                    obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                } else {
                                    obj4 = null;
                                }
                            } else {
                                obj4 = null;
                            }
                            if (!(obj4 instanceof String)) {
                                obj4 = null;
                            }
                            str4 = (String) obj4;
                            if (str4 == null) {
                                str4 = "";
                            }
                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                        }
                    }
                }
                if (i != 0) {
                    arrayList.add(next);
                }
            } else {
                j5 = -940804540993536L;
            }
            if (!(obj7 instanceof Boolean)) {
                obj7 = null;
            }
            bool3 = (Boolean) obj7;
            z2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool3, Boolean.TRUE);
            if (z) {
                ᛳᛵᛵᛵ r1118 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                objArr2 = new Object[0];
                if (next != null) {
                    int i11114 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r1119 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                    ((ᛷᛵᲁᛶ) r1119.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r11110 = r1119.ᛳᲈᲁᛲ();
                    r11110.ᛸᛲᛵᲁ();
                    r11110.ᲈᛵᲇᛶ = "isDeleted";
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                    r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r11110.ᛶᛴᛵᲁ());
                    if (r2 != null) {
                        obj3 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                    } else {
                        obj3 = null;
                    }
                } else {
                    obj3 = null;
                }
                if (!(obj3 instanceof Boolean)) {
                    obj3 = null;
                }
                bool4 = (Boolean) obj3;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool4, Boolean.TRUE)) {
                    if (z2) {
                        ᛳᛵᛵᛵ r11111 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        objArr5 = new Object[0];
                        if (next != null) {
                            int i11115 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r228 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                            ((ᛷᛵᲁᛶ) r228.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r229 = r228.ᛳᲈᲁᛲ();
                            r229.ᛸᛲᛵᲁ();
                            r229.ᲈᛵᲇᛶ = "isDissolved";
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r229.ᛶᛴᛵᲁ());
                            if (r5 != null) {
                                obj6 = r5.ᛶᲈᛸ(Arrays.copyOf(objArr5, 0));
                            } else {
                                obj6 = null;
                            }
                        } else {
                            obj6 = null;
                        }
                        if (!(obj6 instanceof Boolean)) {
                            obj6 = null;
                        }
                        bool6 = (Boolean) obj6;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool6, Boolean.TRUE)) {
                            if (z2) {
                                ᛳᛵᛵᛵ r21111111112 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                objArr4 = new Object[0];
                                if (next != null) {
                                    int i11116 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r21111111113 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r21111111113.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r21111111114 = r21111111113.ᛳᲈᲁᛲ();
                                    r21111111114.ᛸᛲᛵᲁ();
                                    r21111111114.ᲈᛵᲇᛶ = "isMember";
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                    r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21111111114.ᛶᛴᛵᲁ());
                                    if (r4 != null) {
                                        obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                                    } else {
                                        obj5 = null;
                                    }
                                } else {
                                    obj5 = null;
                                }
                                if (!(obj5 instanceof Boolean)) {
                                    obj5 = null;
                                }
                                bool5 = (Boolean) obj5;
                                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                                    ᛳᛵᛵᛵ r21111111115 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i11117 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r21111111116 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r21111111116.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r21111111117 = r21111111116.ᛳᲈᲁᛲ();
                                        r21111111117.ᛸᛲᛵᲁ();
                                        r21111111117.ᲈᛵᲇᛶ = "getConversationId";
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21111111117.ᛶᛴᛵᲁ());
                                        if (r3 != null) {
                                            obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                        } else {
                                            obj4 = null;
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                    if (!(obj4 instanceof String)) {
                                        obj4 = null;
                                    }
                                    str4 = (String) obj4;
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                                }
                            } else {
                                ᛳᛵᛵᛵ r21111111118 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i11118 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r21111111119 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r21111111119.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r211111111110 = r21111111119.ᛳᲈᲁᛲ();
                                    r211111111110.ᛸᛲᛵᲁ();
                                    r211111111110.ᲈᛵᲇᛶ = "getConversationId";
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                    r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r211111111110.ᛶᛴᛵᲁ());
                                    if (r3 != null) {
                                        obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                    } else {
                                        obj4 = null;
                                    }
                                } else {
                                    obj4 = null;
                                }
                                if (!(obj4 instanceof String)) {
                                    obj4 = null;
                                }
                                str4 = (String) obj4;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                            }
                        }
                    } else if (z2) {
                        ᛳᛵᛵᛵ r211111111111 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        objArr4 = new Object[0];
                        if (next != null) {
                            int i11119 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r211111111112 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                            ((ᛷᛵᲁᛶ) r211111111112.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r211111111113 = r211111111112.ᛳᲈᲁᛲ();
                            r211111111113.ᛸᛲᛵᲁ();
                            r211111111113.ᲈᛵᲇᛶ = "isMember";
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r211111111113.ᛶᛴᛵᲁ());
                            if (r4 != null) {
                                obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                            } else {
                                obj5 = null;
                            }
                        } else {
                            obj5 = null;
                        }
                        if (!(obj5 instanceof Boolean)) {
                            obj5 = null;
                        }
                        bool5 = (Boolean) obj5;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                            ᛳᛵᛵᛵ r211111111114 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr3 = new Object[0];
                            if (next != null) {
                                int i111110 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r211111111115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r211111111115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r211111111116 = r211111111115.ᛳᲈᲁᛲ();
                                r211111111116.ᛸᛲᛵᲁ();
                                r211111111116.ᲈᛵᲇᛶ = "getConversationId";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r211111111116.ᛶᛴᛵᲁ());
                                if (r3 != null) {
                                    obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                } else {
                                    obj4 = null;
                                }
                            } else {
                                obj4 = null;
                            }
                            if (!(obj4 instanceof String)) {
                                obj4 = null;
                            }
                            str4 = (String) obj4;
                            if (str4 == null) {
                                str4 = "";
                            }
                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                        }
                    } else {
                        ᛳᛵᛵᛵ r211111111117 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        objArr3 = new Object[0];
                        if (next != null) {
                            int i111111 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r211111111118 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                            ((ᛷᛵᲁᛶ) r211111111118.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r211111111119 = r211111111118.ᛳᲈᲁᛲ();
                            r211111111119.ᛸᛲᛵᲁ();
                            r211111111119.ᲈᛵᲇᛶ = "getConversationId";
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r211111111119.ᛶᛴᛵᲁ());
                            if (r3 != null) {
                                obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                            } else {
                                obj4 = null;
                            }
                        } else {
                            obj4 = null;
                        }
                        if (!(obj4 instanceof String)) {
                            obj4 = null;
                        }
                        str4 = (String) obj4;
                        if (str4 == null) {
                            str4 = "";
                        }
                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                    }
                }
            } else {
                ᛳᛵᛵᛵ r11112 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                objArr2 = new Object[0];
                if (next != null) {
                    int i111112 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r11113 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                    ((ᛷᛵᲁᛶ) r11113.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r11114 = r11113.ᛳᲈᲁᛲ();
                    r11114.ᛸᛲᛵᲁ();
                    r11114.ᲈᛵᲇᛶ = "isDeleted";
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                    r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r11114.ᛶᛴᛵᲁ());
                    if (r2 != null) {
                        obj3 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                    } else {
                        obj3 = null;
                    }
                } else {
                    obj3 = null;
                }
                if (!(obj3 instanceof Boolean)) {
                    obj3 = null;
                }
                bool4 = (Boolean) obj3;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool4, Boolean.TRUE)) {
                    if (z2) {
                        ᛳᛵᛵᛵ r11115 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        objArr5 = new Object[0];
                        if (next != null) {
                            int i111113 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r2210 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                            ((ᛷᛵᲁᛶ) r2210.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r2211 = r2210.ᛳᲈᲁᛲ();
                            r2211.ᛸᛲᛵᲁ();
                            r2211.ᲈᛵᲇᛶ = "isDissolved";
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2211.ᛶᛴᛵᲁ());
                            if (r5 != null) {
                                obj6 = r5.ᛶᲈᛸ(Arrays.copyOf(objArr5, 0));
                            } else {
                                obj6 = null;
                            }
                        } else {
                            obj6 = null;
                        }
                        if (!(obj6 instanceof Boolean)) {
                            obj6 = null;
                        }
                        bool6 = (Boolean) obj6;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool6, Boolean.TRUE)) {
                            if (z2) {
                                ᛳᛵᛵᛵ r2111111111110 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                objArr4 = new Object[0];
                                if (next != null) {
                                    int i111114 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r2111111111111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r2111111111111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r2111111111112 = r2111111111111.ᛳᲈᲁᛲ();
                                    r2111111111112.ᛸᛲᛵᲁ();
                                    r2111111111112.ᲈᛵᲇᛶ = "isMember";
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                    r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2111111111112.ᛶᛴᛵᲁ());
                                    if (r4 != null) {
                                        obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                                    } else {
                                        obj5 = null;
                                    }
                                } else {
                                    obj5 = null;
                                }
                                if (!(obj5 instanceof Boolean)) {
                                    obj5 = null;
                                }
                                bool5 = (Boolean) obj5;
                                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                                    ᛳᛵᛵᛵ r2111111111113 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i111115 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r2111111111114 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r2111111111114.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r2111111111115 = r2111111111114.ᛳᲈᲁᛲ();
                                        r2111111111115.ᛸᛲᛵᲁ();
                                        r2111111111115.ᲈᛵᲇᛶ = "getConversationId";
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2111111111115.ᛶᛴᛵᲁ());
                                        if (r3 != null) {
                                            obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                        } else {
                                            obj4 = null;
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                    if (!(obj4 instanceof String)) {
                                        obj4 = null;
                                    }
                                    str4 = (String) obj4;
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                                }
                            } else {
                                ᛳᛵᛵᛵ r2111111111116 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i111116 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r2111111111117 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r2111111111117.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r2111111111118 = r2111111111117.ᛳᲈᲁᛲ();
                                    r2111111111118.ᛸᛲᛵᲁ();
                                    r2111111111118.ᲈᛵᲇᛶ = "getConversationId";
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                    r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2111111111118.ᛶᛴᛵᲁ());
                                    if (r3 != null) {
                                        obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                    } else {
                                        obj4 = null;
                                    }
                                } else {
                                    obj4 = null;
                                }
                                if (!(obj4 instanceof String)) {
                                    obj4 = null;
                                }
                                str4 = (String) obj4;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                            }
                        }
                    } else if (z2) {
                        ᛳᛵᛵᛵ r2111111111119 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        objArr4 = new Object[0];
                        if (next != null) {
                            int i111117 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r21111111111110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                            ((ᛷᛵᲁᛶ) r21111111111110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r21111111111111 = r21111111111110.ᛳᲈᲁᛲ();
                            r21111111111111.ᛸᛲᛵᲁ();
                            r21111111111111.ᲈᛵᲇᛶ = "isMember";
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21111111111111.ᛶᛴᛵᲁ());
                            if (r4 != null) {
                                obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                            } else {
                                obj5 = null;
                            }
                        } else {
                            obj5 = null;
                        }
                        if (!(obj5 instanceof Boolean)) {
                            obj5 = null;
                        }
                        bool5 = (Boolean) obj5;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.FALSE)) {
                            ᛳᛵᛵᛵ r21111111111112 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            objArr3 = new Object[0];
                            if (next != null) {
                                int i111118 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r21111111111113 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r21111111111113.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r21111111111114 = r21111111111113.ᛳᲈᲁᛲ();
                                r21111111111114.ᛸᛲᛵᲁ();
                                r21111111111114.ᲈᛵᲇᛶ = "getConversationId";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21111111111114.ᛶᛴᛵᲁ());
                                if (r3 != null) {
                                    obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                } else {
                                    obj4 = null;
                                }
                            } else {
                                obj4 = null;
                            }
                            if (!(obj4 instanceof String)) {
                                obj4 = null;
                            }
                            str4 = (String) obj4;
                            if (str4 == null) {
                                str4 = "";
                            }
                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                        }
                    } else {
                        ᛳᛵᛵᛵ r21111111111115 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        objArr3 = new Object[0];
                        if (next != null) {
                            int i111119 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r21111111111116 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                            ((ᛷᛵᲁᛶ) r21111111111116.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r21111111111117 = r21111111111116.ᛳᲈᲁᛲ();
                            r21111111111117.ᛸᛲᛵᲁ();
                            r21111111111117.ᲈᛵᲇᛶ = "getConversationId";
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21111111111117.ᛶᛴᛵᲁ());
                            if (r3 != null) {
                                obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                            } else {
                                obj4 = null;
                            }
                        } else {
                            obj4 = null;
                        }
                        if (!(obj4 instanceof String)) {
                            obj4 = null;
                        }
                        str4 = (String) obj4;
                        if (str4 == null) {
                            str4 = "";
                        }
                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? 1 : 0;
                    }
                }
            }
            if (i != 0) {
                arrayList.add(next);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj10 : arrayList) {
            ᛳᛵᛵᛵ r30 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            Object[] objArr7 = new Object[0];
            if (obj10 != null) {
                try {
                    int i21 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r122 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj10);
                    ((ᛷᛵᲁᛶ) r122.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r123 = r122.ᛳᲈᲁᛲ();
                    r123.ᛸᛲᛵᲁ();
                    r123.ᲈᛵᲇᛶ = "getConversationId";
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                    ᛴᛳᲁᛳ r31 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r123.ᛶᛴᛵᲁ());
                    if (r31 != null) {
                        obj2 = r31.ᛶᲈᛸ(Arrays.copyOf(objArr7, 0));
                    } else {
                        obj2 = null;
                    }
                } catch (Exception e9) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e9);
                    str2 = null;
                }
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            str2 = (String) obj2;
            if (str2 == null) {
                str2 = "";
            }
            if (hashSet.add(str2)) {
                arrayList2.add(obj10);
            }
        }
        long j6 = -940568317792256L;
        long j7 = -940667102040064L;
        if (arrayList2.isEmpty()) {
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "buildChatConversationInfos empty", -940568317792256L) == 0) {
                return r6;
            }
            int length = "buildChatConversationInfos empty".length();
            while (i < length) {
                int i22 = i + 2000;
                if (i22 > length) {
                    i22 = length;
                }
                String strSubstring = "buildChatConversationInfos empty".substring(i, i22);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                i = i22;
            }
            return r6;
        }
        String str6 = ᲁᛱᲇᛳ();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = arrayList2.iterator();
        while (true) {
            j2 = j6;
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            ᛳᛵᛵᛵ r32 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-846834951524352L);
            Object[] objArr8 = new Object[0];
            if (next2 != null) {
                try {
                    int i23 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    j3 = j;
                    try {
                        ᛷᛲᛴᛵ r124 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next2);
                        ((ᛷᛵᲁᛶ) r124.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r125 = r124.ᛳᲈᲁᛲ();
                        r125.ᛸᛲᛵᲁ();
                        r125.ᲈᛵᲇᛶ = str7;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r33 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r125.ᛶᛴᛵᲁ());
                        obj = r33 != null ? r33.ᛶᲈᛸ(Arrays.copyOf(objArr8, 0)) : null;
                        if (!(obj instanceof Boolean)) {
                            obj = null;
                        }
                        bool = (Boolean) obj;
                    } catch (Exception e10) {
                        e = e10;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                        bool = null;
                    }
                } catch (Exception e11) {
                    e = e11;
                    j3 = j;
                }
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.TRUE)) {
                    r7.getClass();
                    for (ᲁᲈᛵᲀ r34 : ᲀᲈᛳᲁ(next2, str6)) {
                        str = r34.ᛶᛴᛵᲁ;
                        String str8 = r34.ᲈᛵᲇᛶ;
                        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                            linkedHashSet.add(str);
                        }
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str8)) {
                            linkedHashMap.put(str, str8);
                        }
                    }
                }
                j6 = j2;
                j = j3;
            } else {
                j3 = j;
            }
            if (!(obj instanceof Boolean)) {
                obj = null;
            }
            bool = (Boolean) obj;
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.TRUE)) {
                r7.getClass();
                while (r0.hasNext()) {
                    str = r34.ᛶᛴᛵᲁ;
                    String str9 = r34.ᲈᛵᲇᛶ;
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                        linkedHashSet.add(str);
                    }
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                    }
                }
            }
            j6 = j2;
            j = j3;
        }
        long j8 = j;
        List<String> list2 = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(linkedHashSet);
        ConcurrentHashMap concurrentHashMap = ᲇᛸᛵᛶ;
        boolean zIsEmpty2 = list2.isEmpty();
        ᛶᲇᛵᲈ r35 = ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
        Map map = r35;
        if (!zIsEmpty2) {
            try {
                Object obj11 = ᲁᲈᛳᛸ();
                map = r35;
                if (obj11 != null) {
                    Method method2 = ᲈᛵᛵᲇ.ᲇᛳᛸᛱ;
                    map = r35;
                    if (method2 != null) {
                        String str10 = ᲁᛱᲇᛳ();
                        ArrayList arrayList3 = new ArrayList();
                        for (String str11 : list2) {
                            String str12 = (String) linkedHashMap.get(str11);
                            if (str12 == null) {
                                str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850889400651776L);
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append(str10);
                            long j9 = j7;
                            sb.append(':');
                            sb.append(str11);
                            sb.append(':');
                            sb.append(str12);
                            String string = sb.toString();
                            Object obj12 = concurrentHashMap.get(string);
                            if (obj12 == null) {
                                try {
                                    objInvoke = method2.invoke(obj11, str11, str12, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850893695619072L), Boolean.FALSE);
                                } catch (Throwable th) {
                                    objInvoke = new ᛴᲇᛴᛶ(th);
                                }
                                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                                if (th2 != null) {
                                    String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850949530193920L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j8);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str13, th2);
                                }
                                if (objInvoke instanceof ᛴᲇᛴᛶ) {
                                    objInvoke = null;
                                }
                                if (objInvoke != null) {
                                    concurrentHashMap.put(string, objInvoke);
                                    obj12 = objInvoke;
                                } else {
                                    obj12 = null;
                                }
                                if (obj12 == null) {
                                    r1 = null;
                                } else {
                                    r1 = new ᲇᲀᛶᛲ(str11, obj12);
                                }
                            } else {
                                r1 = new ᲇᲀᛶᛲ(str11, obj12);
                            }
                            if (r1 != null) {
                                arrayList3.add(r1);
                            }
                            j7 = j9;
                        }
                        long j10 = j7;
                        r0 = ᛲᲈᛴᛵ.ᲈᛴᛱᲇ(arrayList3);
                        if (r0.size() < list2.size()) {
                            String str14 = "会话好友资料补全: requested=" + list2.size() + ", resolved=" + r0.size();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j10);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                            if (str14.length() != 0) {
                                int length2 = str14.length();
                                int i24 = 0;
                                while (i24 < length2) {
                                    int i25 = i24 + 2000;
                                    if (i25 > length2) {
                                        i25 = length2;
                                    }
                                    String strSubstring2 = str14.substring(i24, i25);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                    i24 = i25;
                                }
                            }
                        }
                        Throwable th3 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(r0);
                        if (th3 != null) {
                            String str15 = "queryIMUsersByUid error: " + th3.getMessage();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j8);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str15, th3);
                        }
                        ?? r36 = r35;
                        if (!(r0 instanceof ᛴᲇᛴᛶ)) {
                            r36 = r0;
                        }
                        map = (Map) r36;
                    }
                }
            } catch (Throwable th4) {
                r0 = new ᛴᲇᛴᛶ(th4);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj13 : arrayList2) {
            r7.getClass();
            ᛱᛴᛱᛱ r37 = ᲈᛵᲇᛶ(obj13, str6, map, linkedHashMap);
            if (r37 != null) {
                arrayList4.add(r37);
            }
        }
        return arrayList4;
    }

    public static ᛱᛴᛱᛱ ᲇᛲᛲᛳ(Object obj) {
        String str;
        String str2;
        String str3 = ᛶᲈᛸ(obj, "getUid");
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            str3 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, "uid");
            if (str3 == null) {
                str3 = "";
            }
        }
        String str4 = str3;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) || str4.equals("0") || str4.equals("-1")) {
            return null;
        }
        String str5 = ᛶᲈᛸ(obj, "getSecUid");
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5)) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            str5 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, "sec_uid");
            if (str5 == null) {
                str5 = "";
            }
        }
        String str6 = str5;
        String str7 = ᛶᲈᛸ(obj, "getRemarkName");
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str7)) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            str7 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, "remark_name");
            if (str7 == null) {
                str7 = "";
            }
        }
        String str8 = str7;
        String str9 = ᛶᲈᛸ(obj, "getNickname");
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            str9 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, "nickname");
            if (str9 == null) {
                str9 = "";
            }
        }
        String str10 = str9;
        String str11 = ᛶᲈᛸ(obj, "getDisplayName");
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        String str12 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, "unique_id");
        if (str12 == null) {
            str12 = "";
        }
        String str13 = str12;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str11)) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str8)) {
                str2 = str8;
            } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str10)) {
                str2 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13) ? "好友信息暂未加载" : str13;
            } else {
                str2 = str10;
            }
            str = str2;
        } else {
            str = str11;
        }
        return new ᛱᛴᛱᛱ("", 1, str, str4, str6, str13, str8, str10, str11, ᲁᛵᛵᛶ(obj), 0L, 0L, "", false, false, false, ᛷᲇᲁᛴ.ᛲᛲᛸᲈ, 491520);
    }

    public static Object ᲇᛵᲀᛷ(Object obj, String str) {
        Method method;
        Object objInvoke;
        for (Class<?> superclass = obj.getClass(); superclass != null && !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            } catch (Throwable unused) {
            }
        }
        int i = 0;
        if (str.length() > 0) {
            str = ((Object) String.valueOf(str.charAt(0)).toUpperCase(Locale.ROOT)) + str.substring(1);
        }
        String strConcat = "get".concat(str);
        Method[] methods = obj.getClass().getMethods();
        int length = methods.length;
        while (true) {
            if (i >= length) {
                method = null;
                break;
            }
            method = methods[i];
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method.getName(), strConcat) && method.getParameterCount() == 0) {
                break;
            }
            i++;
        }
        if (method == null) {
            return null;
        }
        try {
            objInvoke = method.invoke(obj, null);
        } catch (Throwable th) {
            objInvoke = new ᛴᲇᛴᛶ(th);
        }
        if (objInvoke instanceof ᛴᲇᛴᛶ) {
            return null;
        }
        return objInvoke;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:46:0x0108 A[Catch: Exception -> 0x0121, TryCatch #3 {Exception -> 0x0121, blocks: (B:44:0x00ea, B:46:0x0108, B:51:0x0118, B:54:0x011d), top: B:68:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0115  */
    /* JADX WARN: Code duplicated, block: B:53:0x011c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0134  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0047  */
    public static long ᲇᲀᛴᛸ(Object obj) {
        Object obj2;
        Long l;
        long j;
        Object obj3;
        Long l2;
        long jLongValue;
        String str;
        Object[] objArr;
        long j2;
        ᛴᛳᲁᛳ r0;
        Object obj4;
        ᛳᛵᛵᛵ r1 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        Object[] objArr2 = new Object[0];
        Long l3 = null;
        if (obj != null) {
            try {
                int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r11 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r11.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r12 = r11.ᛳᲈᲁᛲ();
                r12.ᛸᛲᛵᲁ();
                r12.ᲈᛵᲇᛶ = "getUpdatedTime";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                ᛴᛳᲁᛳ r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r12.ᛶᛴᛵᲁ());
                if (r2 != null) {
                    obj2 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                } else {
                    obj2 = null;
                }
                if (!(obj2 instanceof Long)) {
                    obj2 = null;
                }
                l = (Long) obj2;
            } catch (Exception e) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                l = null;
            }
        } else {
            obj2 = null;
            if (!(obj2 instanceof Long)) {
                obj2 = null;
            }
            l = (Long) obj2;
        }
        long jLongValue2 = l != null ? l.longValue() : 0L;
        ᛳᛵᛵᛵ r3 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852203660644352L);
        Object[] objArr3 = new Object[0];
        if (obj != null) {
            try {
                int i2 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r15 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                j = -940804540993536L;
                try {
                    ((ᛷᛵᲁᛶ) r15.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r4 = r15.ᛳᲈᲁᛲ();
                    r4.ᛸᛲᛵᲁ();
                    r4.ᲈᛵᲇᛶ = str2;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                    ᛴᛳᲁᛳ r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r4.ᛶᛴᛵᲁ());
                    if (r5 != null) {
                        obj3 = r5.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                    }
                    if (!(obj3 instanceof Long)) {
                        obj3 = null;
                    }
                    l2 = (Long) obj3;
                } catch (Exception e2) {
                    e = e2;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                    l2 = null;
                }
            } catch (Exception e3) {
                e = e3;
                j = -940804540993536L;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                l2 = null;
            }
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            ᛳᛵᛵᛵ r6 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852384049270784L);
            objArr = new Object[0];
            if (obj != null) {
                try {
                    int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r16 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                    j2 = -940770181255168L;
                    try {
                        ((ᛷᛵᲁᛶ) r16.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r7 = r16.ᛳᲈᲁᛲ();
                        r7.ᛸᛲᛵᲁ();
                        r7.ᲈᛵᲇᛶ = str;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        r0 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r7.ᛶᛴᛵᲁ());
                        if (r0 != null) {
                            obj4 = r0.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                        }
                        if (!(obj4 instanceof Long)) {
                            obj4 = null;
                        }
                        l3 = (Long) obj4;
                    } catch (Exception e4) {
                        e = e4;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                    }
                } catch (Exception e5) {
                    e = e5;
                    j2 = -940770181255168L;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                }
                return Math.max(jLongValue2, Math.max(jLongValue, l3 != null ? l3.longValue() : 0L));
            }
            j2 = -940770181255168L;
            obj4 = null;
            if (!(obj4 instanceof Long)) {
                obj4 = null;
            }
            l3 = (Long) obj4;
            return Math.max(jLongValue2, Math.max(jLongValue, l3 != null ? l3.longValue() : 0L));
        }
        j = -940804540993536L;
        obj3 = null;
        if (!(obj3 instanceof Long)) {
            obj3 = null;
        }
        l2 = (Long) obj3;
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        ᛳᛵᛵᛵ r8 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852384049270784L);
        objArr = new Object[0];
        if (obj != null) {
            int i4 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r17 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
            j2 = -940770181255168L;
            ((ᛷᛵᲁᛶ) r17.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᛱᛱᛷᛲ r9 = r17.ᛳᲈᲁᛲ();
            r9.ᛸᛲᛵᲁ();
            r9.ᲈᛵᲇᛶ = str;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
            r0 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r9.ᛶᛴᛵᲁ());
            if (r0 != null) {
                obj4 = r0.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
            }
            if (!(obj4 instanceof Long)) {
                obj4 = null;
            }
            l3 = (Long) obj4;
            return Math.max(jLongValue2, Math.max(jLongValue, l3 != null ? l3.longValue() : 0L));
        }
        j2 = -940770181255168L;
        obj4 = null;
        if (!(obj4 instanceof Long)) {
            obj4 = null;
        }
        l3 = (Long) obj4;
        return Math.max(jLongValue2, Math.max(jLongValue, l3 != null ? l3.longValue() : 0L));
    }

    public static List ᲇᲈᛷᲈ(Object obj, Method method) {
        Object obj2;
        ᛶᛳᛲᲇ r0 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (method == null) {
            return r0;
        }
        try {
            Object objInvoke = method.invoke(obj, null);
            List list = objInvoke instanceof List ? (List) objInvoke : null;
            obj2 = list != null ? ᲈᛴᛱᛵ.ᛷᲇᛲᛷ(list) : null;
            if (obj2 == null) {
                obj2 = r0;
            }
        } catch (Throwable th) {
            obj2 = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
        if (th2 != null) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("读取抖音会话列表失败", th2);
        }
        Object obj3 = r0;
        if (!(obj2 instanceof ᛴᲇᛴᛶ)) {
            obj3 = obj2;
        }
        return (List) obj3;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0235  */
    /* JADX WARN: Code duplicated, block: B:105:0x0261 A[Catch: Exception -> 0x0273, TryCatch #6 {Exception -> 0x0273, blocks: (B:103:0x023d, B:105:0x0261, B:107:0x026b, B:110:0x0270), top: B:298:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:106:0x026a  */
    /* JADX WARN: Code duplicated, block: B:109:0x026f  */
    /* JADX WARN: Code duplicated, block: B:10:0x004c  */
    /* JADX WARN: Code duplicated, block: B:116:0x028d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0290  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c2 A[Catch: Exception -> 0x02d4, TryCatch #5 {Exception -> 0x02d4, blocks: (B:120:0x029e, B:122:0x02c2, B:124:0x02cc, B:127:0x02d1), top: B:296:0x029e }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:132:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:139:0x031e A[Catch: Exception -> 0x0330, TryCatch #1 {Exception -> 0x0330, blocks: (B:137:0x02fa, B:139:0x031e, B:141:0x0328, B:144:0x032d), top: B:288:0x02fa }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0327  */
    /* JADX WARN: Code duplicated, block: B:143:0x032c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0344  */
    /* JADX WARN: Code duplicated, block: B:150:0x034d  */
    /* JADX WARN: Code duplicated, block: B:155:0x037d A[Catch: Exception -> 0x0386, TRY_LEAVE, TryCatch #12 {Exception -> 0x0386, blocks: (B:153:0x0359, B:155:0x037d), top: B:310:0x0359 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0399  */
    /* JADX WARN: Code duplicated, block: B:161:0x039c  */
    /* JADX WARN: Code duplicated, block: B:164:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:165:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:170:0x03d4 A[Catch: Exception -> 0x03e6, TryCatch #11 {Exception -> 0x03e6, blocks: (B:168:0x03b6, B:170:0x03d4, B:172:0x03de, B:175:0x03e3), top: B:308:0x03b6 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:174:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:183:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:186:0x0406  */
    /* JADX WARN: Code duplicated, block: B:188:0x0424  */
    /* JADX WARN: Code duplicated, block: B:190:0x0432  */
    /* JADX WARN: Code duplicated, block: B:193:0x045c A[Catch: Exception -> 0x046e, TryCatch #3 {Exception -> 0x046e, blocks: (B:191:0x0438, B:193:0x045c, B:195:0x0466, B:198:0x046b), top: B:292:0x0438 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x0465  */
    /* JADX WARN: Code duplicated, block: B:197:0x046a  */
    /* JADX WARN: Code duplicated, block: B:203:0x0482  */
    /* JADX WARN: Code duplicated, block: B:204:0x0495  */
    /* JADX WARN: Code duplicated, block: B:206:0x049b  */
    /* JADX WARN: Code duplicated, block: B:208:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:209:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:211:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:214:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:216:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:219:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:221:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:224:0x04eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:226:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:228:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:231:0x0503  */
    /* JADX WARN: Code duplicated, block: B:233:0x0512  */
    /* JADX WARN: Code duplicated, block: B:236:0x0522  */
    /* JADX WARN: Code duplicated, block: B:238:0x0531  */
    /* JADX WARN: Code duplicated, block: B:241:0x054a  */
    /* JADX WARN: Code duplicated, block: B:244:0x0558  */
    /* JADX WARN: Code duplicated, block: B:246:0x055e  */
    /* JADX WARN: Code duplicated, block: B:248:0x0564 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:249:0x0566  */
    /* JADX WARN: Code duplicated, block: B:251:0x056a  */
    /* JADX WARN: Code duplicated, block: B:254:0x0572  */
    /* JADX WARN: Code duplicated, block: B:256:0x0578  */
    /* JADX WARN: Code duplicated, block: B:257:0x057c  */
    /* JADX WARN: Code duplicated, block: B:258:0x057f  */
    /* JADX WARN: Code duplicated, block: B:259:0x0582  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:261:0x0586  */
    /* JADX WARN: Code duplicated, block: B:264:0x0599  */
    /* JADX WARN: Code duplicated, block: B:268:0x05c7 A[Catch: Exception -> 0x05d0, TRY_LEAVE, TryCatch #0 {Exception -> 0x05d0, blocks: (B:266:0x05a3, B:268:0x05c7), top: B:286:0x05a3 }] */
    /* JADX WARN: Code duplicated, block: B:272:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:274:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:277:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:279:0x0603  */
    /* JADX WARN: Code duplicated, block: B:283:0x0616  */
    /* JADX WARN: Code duplicated, block: B:286:0x05a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x02fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:296:0x029e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x023d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x0359 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:44:0x0101  */
    /* JADX WARN: Code duplicated, block: B:54:0x0152  */
    /* JADX WARN: Code duplicated, block: B:57:0x0157  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0047  */
    /* JADX WARN: Code duplicated, block: B:90:0x020e  */
    /* JADX WARN: Code duplicated, block: B:97:0x022c  */
    /* JADX WARN: Instruction removed from duplicated block: B:203:0x0482, please report this as an issue */
    public static ᛱᛴᛱᛱ ᲈᛵᲇᛶ(Object obj, String str, Map map, LinkedHashMap linkedHashMap) {
        Object obj2;
        String str2;
        Object obj3;
        Integer num;
        Object obj4;
        Boolean bool;
        Object obj5;
        Boolean bool2;
        Object obj6;
        Boolean bool3;
        long j;
        boolean z;
        boolean z2;
        long j2;
        Object[] objArr;
        ᛴᛳᲁᛳ r0;
        Object obj7;
        Long l;
        long jLongValue;
        long j3;
        Object[] objArr2;
        ᛴᛳᲁᛳ r1;
        Object obj8;
        Integer num2;
        int iIntValue;
        Object[] objArr3;
        Object obj9;
        ᛴᛳᲁᛳ r2;
        Object obj10;
        Object[] objArr4;
        long j4;
        String str3;
        Object[] objArr5;
        Integer num3;
        String string;
        ᛴᛳᲁᛳ r3;
        Object obj11;
        String str4;
        ᛴᛳᲁᛳ r4;
        Object obj12;
        Object[] objArr6;
        ᛴᛳᲁᛳ r5;
        Object obj13;
        String str5;
        boolean z3;
        ᛵᛸᛶᛳ r6;
        String str6;
        ᲁᲈᛵᲀ r7;
        String str7;
        String str8;
        Object obj14;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        Object[] objArr7;
        ᛴᛳᲁᛳ r8;
        Object obj15;
        Boolean bool4;
        Object obj16;
        Boolean bool5;
        ᛳᛵᛵᛵ r9 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        Object[] objArr8 = new Object[0];
        Object obj17 = null;
        obj17 = null;
        if (obj != null) {
            try {
                int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r11 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r11.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r12 = r11.ᛳᲈᲁᛲ();
                r12.ᛸᛲᛵᲁ();
                r12.ᲈᛵᲇᛶ = "getConversationId";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                ᛴᛳᲁᛳ r10 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r12.ᛶᛴᛵᲁ());
                if (r10 != null) {
                    obj2 = r10.ᛶᲈᛸ(Arrays.copyOf(objArr8, 0));
                } else {
                    obj2 = null;
                }
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                str2 = (String) obj2;
            } catch (Exception e) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                str2 = null;
            }
        } else {
            obj2 = null;
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            str2 = (String) obj2;
        }
        if (str2 == null) {
            str2 = "";
        }
        String str19 = str2;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str19)) {
            return null;
        }
        ᛳᛵᛵᛵ r13 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        Object[] objArr9 = new Object[0];
        if (obj != null) {
            try {
                int i2 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r14 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r14.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r15 = r14.ᛳᲈᲁᛲ();
                r15.ᛸᛲᛵᲁ();
                r15.ᲈᛵᲇᛶ = "getConversationType";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                ᛴᛳᲁᛳ r16 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r15.ᛶᛴᛵᲁ());
                if (r16 != null) {
                    obj3 = r16.ᛶᲈᛸ(Arrays.copyOf(objArr9, 0));
                } else {
                    obj3 = null;
                }
                if (!(obj3 instanceof Integer)) {
                    obj3 = null;
                }
                num = (Integer) obj3;
            } catch (Exception e2) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e2);
                num = null;
            }
        } else {
            obj3 = null;
            if (!(obj3 instanceof Integer)) {
                obj3 = null;
            }
            num = (Integer) obj3;
        }
        int iIntValue2 = num != null ? num.intValue() : 0;
        ᛳᛵᛵᛵ r17 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        Object[] objArr10 = new Object[0];
        if (obj != null) {
            try {
                int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r18 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r18.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r19 = r18.ᛳᲈᲁᛲ();
                r19.ᛸᛲᛵᲁ();
                r19.ᲈᛵᲇᛶ = "isSingleChat";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                ᛴᛳᲁᛳ r20 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r19.ᛶᛴᛵᲁ());
                if (r20 != null) {
                    obj4 = r20.ᛶᲈᛸ(Arrays.copyOf(objArr10, 0));
                } else {
                    obj4 = null;
                }
                if (!(obj4 instanceof Boolean)) {
                    obj4 = null;
                }
                bool = (Boolean) obj4;
            } catch (Exception e3) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e3);
                bool = null;
            }
        } else {
            obj4 = null;
            if (!(obj4 instanceof Boolean)) {
                obj4 = null;
            }
            bool = (Boolean) obj4;
        }
        boolean z4 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.TRUE);
        ᛳᛵᛵᛵ r21 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        Object[] objArr11 = new Object[0];
        if (obj != null) {
            try {
                int i4 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r111 = r110.ᛳᲈᲁᛲ();
                r111.ᛸᛲᛵᲁ();
                r111.ᲈᛵᲇᛶ = "isGroupChat";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                ᛴᛳᲁᛳ r22 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r111.ᛶᛴᛵᲁ());
                if (r22 != null) {
                    obj5 = r22.ᛶᲈᛸ(Arrays.copyOf(objArr11, 0));
                } else {
                    obj5 = null;
                }
                if (!(obj5 instanceof Boolean)) {
                    obj5 = null;
                }
                bool2 = (Boolean) obj5;
            } catch (Exception e4) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e4);
                bool2 = null;
            }
        } else {
            obj5 = null;
            if (!(obj5 instanceof Boolean)) {
                obj5 = null;
            }
            bool2 = (Boolean) obj5;
        }
        boolean z5 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool2, Boolean.TRUE);
        ᛳᛵᛵᛵ r23 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        Object[] objArr12 = new Object[0];
        if (obj != null) {
            try {
                int i5 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r112 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r112.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r113 = r112.ᛳᲈᲁᛲ();
                r113.ᛸᛲᛵᲁ();
                r113.ᲈᛵᲇᛶ = "isDeleted";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                ᛴᛳᲁᛳ r24 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r113.ᛶᛴᛵᲁ());
                if (r24 != null) {
                    obj6 = r24.ᛶᲈᛸ(Arrays.copyOf(objArr12, 0));
                } else {
                    obj6 = null;
                }
                if (!(obj6 instanceof Boolean)) {
                    obj6 = null;
                }
                bool3 = (Boolean) obj6;
            } catch (Exception e5) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e5);
                bool3 = null;
            }
        } else {
            obj6 = null;
            if (!(obj6 instanceof Boolean)) {
                obj6 = null;
            }
            bool3 = (Boolean) obj6;
        }
        boolean z6 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool3, Boolean.TRUE);
        if (z5) {
            ᛳᛵᛵᛵ r25 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            Object[] objArr13 = new Object[0];
            if (obj != null) {
                try {
                    int i6 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r114 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                    j = -940804540993536L;
                    try {
                        ((ᛷᛵᲁᛶ) r114.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r26 = r114.ᛳᲈᲁᛲ();
                        r26.ᛸᛲᛵᲁ();
                        r26.ᲈᛵᲇᛶ = "isDissolved";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r27 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r26.ᛶᛴᛵᲁ());
                        if (r27 != null) {
                            obj16 = r27.ᛶᲈᛸ(Arrays.copyOf(objArr13, 0));
                        }
                        if (!(obj16 instanceof Boolean)) {
                            obj16 = null;
                        }
                        bool5 = (Boolean) obj16;
                    } catch (Exception e6) {
                        e = e6;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                        bool5 = null;
                    }
                } catch (Exception e7) {
                    e = e7;
                    j = -940804540993536L;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                    bool5 = null;
                }
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.TRUE)) {
                    z = true;
                }
                if (z5) {
                    ᛳᛵᛵᛵ r28 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    objArr7 = new Object[0];
                    if (obj != null) {
                        try {
                            int i7 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r29 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                            ((ᛷᛵᲁᛶ) r29.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r30 = r29.ᛳᲈᲁᛲ();
                            r30.ᛸᛲᛵᲁ();
                            r30.ᲈᛵᲇᛶ = "isMember";
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                            r8 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r30.ᛶᛴᛵᲁ());
                            if (r8 != null) {
                                obj15 = r8.ᛶᲈᛸ(Arrays.copyOf(objArr7, 0));
                            } else {
                                obj15 = null;
                            }
                            if (!(obj15 instanceof Boolean)) {
                                obj15 = null;
                            }
                            bool4 = (Boolean) obj15;
                        } catch (Exception e8) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e8);
                            bool4 = null;
                        }
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool4, Boolean.FALSE)) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    } else {
                        obj15 = null;
                        if (!(obj15 instanceof Boolean)) {
                            obj15 = null;
                        }
                        bool4 = (Boolean) obj15;
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool4, Boolean.FALSE)) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = true;
                }
                j2 = ᲇᲀᛴᛸ(obj);
                ᛳᛵᛵᛵ r31 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                objArr = new Object[0];
                if (obj != null) {
                    try {
                        int i8 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r32 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                        ((ᛷᛵᲁᛶ) r32.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r33 = r32.ᛳᲈᲁᛲ();
                        r33.ᛸᛲᛵᲁ();
                        r33.ᲈᛵᲇᛶ = "getUnreadCount";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        r0 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r33.ᛶᛴᛵᲁ());
                        if (r0 != null) {
                            obj7 = r0.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                        } else {
                            obj7 = null;
                        }
                        if (!(obj7 instanceof Long)) {
                            obj7 = null;
                        }
                        l = (Long) obj7;
                    } catch (Exception e9) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e9);
                        l = null;
                    }
                } else {
                    obj7 = null;
                    if (!(obj7 instanceof Long)) {
                        obj7 = null;
                    }
                    l = (Long) obj7;
                }
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                j3 = jLongValue;
                ᛳᛵᛵᛵ r34 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                objArr2 = new Object[0];
                if (obj != null) {
                    try {
                        int i9 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r35 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                        ((ᛷᛵᲁᛶ) r35.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r36 = r35.ᛳᲈᲁᛲ();
                        r36.ᛸᛲᛵᲁ();
                        r36.ᲈᛵᲇᛶ = "getMemberCount";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        r1 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r36.ᛶᛴᛵᲁ());
                        if (r1 != null) {
                            obj8 = r1.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                        } else {
                            obj8 = null;
                        }
                        if (!(obj8 instanceof Integer)) {
                            obj8 = null;
                        }
                        num2 = (Integer) obj8;
                    } catch (Exception e10) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e10);
                        num2 = null;
                    }
                } else {
                    obj8 = null;
                    if (!(obj8 instanceof Integer)) {
                        obj8 = null;
                    }
                    num2 = (Integer) obj8;
                }
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                ᛳᛵᛵᛵ r37 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                objArr3 = new Object[0];
                if (obj != null) {
                    try {
                        int i10 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                        ((ᛷᛵᲁᛶ) r115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r116 = r115.ᛳᲈᲁᛲ();
                        r116.ᛸᛲᛵᲁ();
                        r116.ᲈᛵᲇᛶ = "getLastMessage";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r116.ᛶᛴᛵᲁ());
                        if (r2 != null) {
                            obj10 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                        } else {
                            obj10 = null;
                        }
                    } catch (Exception e11) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e11);
                        obj9 = null;
                    }
                } else {
                    obj10 = null;
                }
                if (obj10 == null) {
                    obj10 = null;
                }
                obj9 = obj10;
                if (obj9 == null) {
                    str4 = "";
                    j4 = -940770181255168L;
                } else {
                    ᛳᛵᛵᛵ r38 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    objArr4 = new Object[0];
                    try {
                        int i11 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r117 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj9);
                        j4 = -940770181255168L;
                        try {
                            ((ᛷᛵᲁᛶ) r117.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r39 = r117.ᛳᲈᲁᛲ();
                            r39.ᛸᛲᛵᲁ();
                            r39.ᲈᛵᲇᛶ = "getContent";
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                            r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r39.ᛶᛴᛵᲁ());
                            if (r4 != null) {
                                obj12 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                            } else {
                                obj12 = null;
                            }
                            if (!(obj12 instanceof String)) {
                                obj12 = null;
                            }
                            str3 = (String) obj12;
                        } catch (Exception e12) {
                            e = e12;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                            str3 = null;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        j4 = -940770181255168L;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
                        ᛳᛵᛵᛵ r40 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        objArr5 = new Object[0];
                        try {
                            int i12 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r41 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj9);
                            ((ᛷᛵᲁᛶ) r41.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r42 = r41.ᛳᲈᲁᛲ();
                            r42.ᛸᛲᛵᲁ();
                            r42.ᲈᛵᲇᛶ = "getMsgType";
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                            r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r42.ᛶᛴᛵᲁ());
                            if (r3 != null) {
                                obj11 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr5, 0));
                            } else {
                                obj11 = null;
                            }
                            if (!(obj11 instanceof Integer)) {
                                obj11 = null;
                            }
                            num3 = (Integer) obj11;
                        } catch (Exception e14) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e14);
                            num3 = null;
                        }
                        if (num3 != null) {
                            string = "消息类型 " + num3.intValue();
                        } else {
                            string = "";
                        }
                    } else {
                        string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3.replace('\n', ' ').replace('\r', ' ')).toString();
                        if (string.length() > 80) {
                            string = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(80, string).concat("...");
                        }
                    }
                    str4 = string;
                }
                if (!z4) {
                    ᛳᛵᛵᛵ r43 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    objArr6 = new Object[0];
                    if (obj != null) {
                        try {
                            int i13 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r44 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                            ((ᛷᛵᲁᛶ) r44.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r45 = r44.ᛳᲈᲁᛲ();
                            r45.ᛸᛲᛵᲁ();
                            r45.ᲈᛵᲇᛶ = "getCoreInfo";
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                            r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r45.ᛶᛴᛵᲁ());
                            if (r5 != null) {
                                obj13 = r5.ᛶᲈᛸ(Arrays.copyOf(objArr6, 0));
                            } else {
                                obj13 = null;
                            }
                            if (obj13 != null) {
                                obj17 = obj13;
                            }
                        } catch (Exception e15) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e15);
                        }
                    } else {
                        obj13 = null;
                        if (obj13 != null) {
                            obj17 = obj13;
                        }
                    }
                    str5 = ᛶᲈᛸ(obj17, "getName");
                    z3 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5);
                    r6 = ᛶᛴᛵᲁ;
                    if (z3) {
                        r6.getClass();
                        str5 = ᛶᲈᛸ(obj17, "getDesc");
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5)) {
                            str5 = str19;
                        }
                    }
                    String str20 = str5;
                    str6 = ᛶᲈᛸ(obj17, "getIcon");
                    if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str6, "http", false)) {
                        r6.getClass();
                        str6 = ᲇᛸᛵᛶ(str6);
                    }
                    return new ᛱᛴᛱᛱ(str19, iIntValue2, false, str20, "", "", "", "", "", str20, str6, iIntValue, j3, j2, str4, z5, z6, z, z2, ᛷᲇᲁᛴ.ᲁᲈᲁᛶ);
                }
                r7 = (ᲁᲈᛵᲀ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(ᲀᲈᛳᲁ(obj, str));
                if (r7 != null) {
                    str7 = r7.ᛶᛴᛵᲁ;
                } else {
                    str7 = null;
                }
                if (str7 == null) {
                    str7 = "";
                }
                str8 = str7;
                obj14 = map.get(str8);
                str9 = ᛶᲈᛸ(obj14, "getSecUid");
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    str9 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, "sec_uid");
                    if (str9 == null) {
                        str9 = "";
                    }
                }
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
                    str9 = (String) linkedHashMap.get(str8);
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
                        if (r7 != null) {
                            str9 = r7.ᲈᛵᲇᛶ;
                        } else {
                            str9 = null;
                        }
                        if (str9 == null) {
                            str9 = "";
                        }
                    }
                }
                String str21 = str9;
                str10 = ᛶᲈᛸ(obj14, "getRemarkName");
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str10)) {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    str10 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, "remark_name");
                    if (str10 == null) {
                        str10 = "";
                    }
                }
                str11 = str10;
                str12 = ᛶᲈᛸ(obj14, "getNickname");
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str12)) {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    str12 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, "nickname");
                    if (str12 == null) {
                        str12 = "";
                    }
                }
                str13 = str12;
                str14 = ᛶᲈᛸ(obj14, "getDisplayName");
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                str15 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, "unique_id");
                if (str15 == null) {
                    str15 = "";
                }
                str16 = str15;
                String str22 = ᲁᛵᛵᛶ(obj14);
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str14)) {
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str11)) {
                        str18 = str11;
                    } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13)) {
                        str18 = r7 != null ? r7.ᲇᛲᛲᛳ : null;
                        if (str18 == null) {
                            str18 = "";
                        }
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str18)) {
                            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str16)) {
                                str18 = "好友信息暂未加载";
                            } else {
                                str18 = str16;
                            }
                        }
                    } else {
                        str18 = str13;
                    }
                    str17 = str18;
                } else {
                    str17 = str14;
                }
                return new ᛱᛴᛱᛱ(str19, iIntValue2, str17, str8, str21, str16, str11, str13, str14, str22, j3, j2, str4, z6, z, z2, ᛷᲇᲁᛴ.ᛴᛱᛲᛵ, 32768);
            }
            j = -940804540993536L;
            obj16 = null;
            if (!(obj16 instanceof Boolean)) {
                obj16 = null;
            }
            bool5 = (Boolean) obj16;
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.TRUE)) {
                z = true;
            }
            if (z5) {
                ᛳᛵᛵᛵ r210 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                objArr7 = new Object[0];
                if (obj != null) {
                    int i14 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r211 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                    ((ᛷᛵᲁᛶ) r211.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r310 = r211.ᛳᲈᲁᛲ();
                    r310.ᛸᛲᛵᲁ();
                    r310.ᲈᛵᲇᛶ = "isMember";
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                    r8 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r310.ᛶᛴᛵᲁ());
                    if (r8 != null) {
                        obj15 = r8.ᛶᲈᛸ(Arrays.copyOf(objArr7, 0));
                    } else {
                        obj15 = null;
                    }
                    if (!(obj15 instanceof Boolean)) {
                        obj15 = null;
                    }
                    bool4 = (Boolean) obj15;
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool4, Boolean.FALSE)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                } else {
                    obj15 = null;
                    if (!(obj15 instanceof Boolean)) {
                        obj15 = null;
                    }
                    bool4 = (Boolean) obj15;
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool4, Boolean.FALSE)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                }
            } else {
                z2 = true;
            }
            j2 = ᲇᲀᛴᛸ(obj);
            ᛳᛵᛵᛵ r311 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            objArr = new Object[0];
            if (obj != null) {
                int i15 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r312 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r312.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r313 = r312.ᛳᲈᲁᛲ();
                r313.ᛸᛲᛵᲁ();
                r313.ᲈᛵᲇᛶ = "getUnreadCount";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                r0 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r313.ᛶᛴᛵᲁ());
                if (r0 != null) {
                    obj7 = r0.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                } else {
                    obj7 = null;
                }
                if (!(obj7 instanceof Long)) {
                    obj7 = null;
                }
                l = (Long) obj7;
            } else {
                obj7 = null;
                if (!(obj7 instanceof Long)) {
                    obj7 = null;
                }
                l = (Long) obj7;
            }
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            j3 = jLongValue;
            ᛳᛵᛵᛵ r314 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            objArr2 = new Object[0];
            if (obj != null) {
                int i16 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r315 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r315.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r316 = r315.ᛳᲈᲁᛲ();
                r316.ᛸᛲᛵᲁ();
                r316.ᲈᛵᲇᛶ = "getMemberCount";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                r1 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r316.ᛶᛴᛵᲁ());
                if (r1 != null) {
                    obj8 = r1.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                } else {
                    obj8 = null;
                }
                if (!(obj8 instanceof Integer)) {
                    obj8 = null;
                }
                num2 = (Integer) obj8;
            } else {
                obj8 = null;
                if (!(obj8 instanceof Integer)) {
                    obj8 = null;
                }
                num2 = (Integer) obj8;
            }
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            ᛳᛵᛵᛵ r317 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            objArr3 = new Object[0];
            if (obj != null) {
                int i17 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r118 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r118.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r119 = r118.ᛳᲈᲁᛲ();
                r119.ᛸᛲᛵᲁ();
                r119.ᲈᛵᲇᛶ = "getLastMessage";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r119.ᛶᛴᛵᲁ());
                if (r2 != null) {
                    obj10 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                } else {
                    obj10 = null;
                }
            } else {
                obj10 = null;
            }
            if (obj10 == null) {
                obj10 = null;
            }
            obj9 = obj10;
            if (obj9 == null) {
                str4 = "";
                j4 = -940770181255168L;
            } else {
                ᛳᛵᛵᛵ r318 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                objArr4 = new Object[0];
                int i18 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r1110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj9);
                j4 = -940770181255168L;
                ((ᛷᛵᲁᛶ) r1110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r319 = r1110.ᛳᲈᲁᛲ();
                r319.ᛸᛲᛵᲁ();
                r319.ᲈᛵᲇᛶ = "getContent";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r319.ᛶᛴᛵᲁ());
                if (r4 != null) {
                    obj12 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                } else {
                    obj12 = null;
                }
                if (!(obj12 instanceof String)) {
                    obj12 = null;
                }
                str3 = (String) obj12;
                if (str3 == null) {
                    str3 = "";
                }
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
                    string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3.replace('\n', ' ').replace('\r', ' ')).toString();
                    if (string.length() > 80) {
                        string = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(80, string).concat("...");
                    }
                } else {
                    ᛳᛵᛵᛵ r46 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    objArr5 = new Object[0];
                    int i19 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r47 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj9);
                    ((ᛷᛵᲁᛶ) r47.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r48 = r47.ᛳᲈᲁᛲ();
                    r48.ᛸᛲᛵᲁ();
                    r48.ᲈᛵᲇᛶ = "getMsgType";
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                    r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r48.ᛶᛴᛵᲁ());
                    if (r3 != null) {
                        obj11 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr5, 0));
                    } else {
                        obj11 = null;
                    }
                    if (!(obj11 instanceof Integer)) {
                        obj11 = null;
                    }
                    num3 = (Integer) obj11;
                    if (num3 != null) {
                        string = "消息类型 " + num3.intValue();
                    } else {
                        string = "";
                    }
                }
                str4 = string;
            }
            if (!z4) {
                ᛳᛵᛵᛵ r49 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                objArr6 = new Object[0];
                if (obj != null) {
                    int i110 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r410 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                    ((ᛷᛵᲁᛶ) r410.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r411 = r410.ᛳᲈᲁᛲ();
                    r411.ᛸᛲᛵᲁ();
                    r411.ᲈᛵᲇᛶ = "getCoreInfo";
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                    r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r411.ᛶᛴᛵᲁ());
                    if (r5 != null) {
                        obj13 = r5.ᛶᲈᛸ(Arrays.copyOf(objArr6, 0));
                    } else {
                        obj13 = null;
                    }
                    if (obj13 != null) {
                        obj17 = obj13;
                    }
                } else {
                    obj13 = null;
                    if (obj13 != null) {
                        obj17 = obj13;
                    }
                }
                str5 = ᛶᲈᛸ(obj17, "getName");
                z3 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5);
                r6 = ᛶᛴᛵᲁ;
                if (z3) {
                    r6.getClass();
                    str5 = ᛶᲈᛸ(obj17, "getDesc");
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5)) {
                        str5 = str19;
                    }
                }
                String str23 = str5;
                str6 = ᛶᲈᛸ(obj17, "getIcon");
                if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str6, "http", false)) {
                    r6.getClass();
                    str6 = ᲇᛸᛵᛶ(str6);
                }
                return new ᛱᛴᛱᛱ(str19, iIntValue2, false, str23, "", "", "", "", "", str23, str6, iIntValue, j3, j2, str4, z5, z6, z, z2, ᛷᲇᲁᛴ.ᲁᲈᲁᛶ);
            }
            r7 = (ᲁᲈᛵᲀ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(ᲀᲈᛳᲁ(obj, str));
            if (r7 != null) {
                str7 = r7.ᛶᛴᛵᲁ;
            } else {
                str7 = null;
            }
            if (str7 == null) {
                str7 = "";
            }
            str8 = str7;
            obj14 = map.get(str8);
            str9 = ᛶᲈᛸ(obj14, "getSecUid");
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                str9 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, "sec_uid");
                if (str9 == null) {
                    str9 = "";
                }
            }
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
                str9 = (String) linkedHashMap.get(str8);
                if (str9 == null) {
                    str9 = "";
                }
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
                    if (r7 != null) {
                        str9 = r7.ᲈᛵᲇᛶ;
                    } else {
                        str9 = null;
                    }
                    if (str9 == null) {
                        str9 = "";
                    }
                }
            }
            String str24 = str9;
            str10 = ᛶᲈᛸ(obj14, "getRemarkName");
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str10)) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                str10 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, "remark_name");
                if (str10 == null) {
                    str10 = "";
                }
            }
            str11 = str10;
            str12 = ᛶᲈᛸ(obj14, "getNickname");
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str12)) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                str12 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, "nickname");
                if (str12 == null) {
                    str12 = "";
                }
            }
            str13 = str12;
            str14 = ᛶᲈᛸ(obj14, "getDisplayName");
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            str15 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, "unique_id");
            if (str15 == null) {
                str15 = "";
            }
            str16 = str15;
            String str25 = ᲁᛵᛵᛶ(obj14);
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str14)) {
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str11)) {
                    str18 = str11;
                } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13)) {
                    if (r7 != null) {
                    }
                    if (str18 == null) {
                        str18 = "";
                    }
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str18)) {
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str16)) {
                            str18 = "好友信息暂未加载";
                        } else {
                            str18 = str16;
                        }
                    }
                } else {
                    str18 = str13;
                }
                str17 = str18;
            } else {
                str17 = str14;
            }
            return new ᛱᛴᛱᛱ(str19, iIntValue2, str17, str8, str24, str16, str11, str13, str14, str25, j3, j2, str4, z6, z, z2, ᛷᲇᲁᛴ.ᛴᛱᛲᛵ, 32768);
        }
        j = -940804540993536L;
        z = false;
        if (z5) {
            ᛳᛵᛵᛵ r212 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            objArr7 = new Object[0];
            if (obj != null) {
                int i111 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r213 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r213.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r3110 = r213.ᛳᲈᲁᛲ();
                r3110.ᛸᛲᛵᲁ();
                r3110.ᲈᛵᲇᛶ = "isMember";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                r8 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r3110.ᛶᛴᛵᲁ());
                if (r8 != null) {
                    obj15 = r8.ᛶᲈᛸ(Arrays.copyOf(objArr7, 0));
                } else {
                    obj15 = null;
                }
                if (!(obj15 instanceof Boolean)) {
                    obj15 = null;
                }
                bool4 = (Boolean) obj15;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool4, Boolean.FALSE)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                obj15 = null;
                if (!(obj15 instanceof Boolean)) {
                    obj15 = null;
                }
                bool4 = (Boolean) obj15;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool4, Boolean.FALSE)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
        } else {
            z2 = true;
        }
        j2 = ᲇᲀᛴᛸ(obj);
        ᛳᛵᛵᛵ r3111 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        objArr = new Object[0];
        if (obj != null) {
            int i112 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r3112 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
            ((ᛷᛵᲁᛶ) r3112.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᛱᛱᛷᛲ r3113 = r3112.ᛳᲈᲁᛲ();
            r3113.ᛸᛲᛵᲁ();
            r3113.ᲈᛵᲇᛶ = "getUnreadCount";
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
            r0 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r3113.ᛶᛴᛵᲁ());
            if (r0 != null) {
                obj7 = r0.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
            } else {
                obj7 = null;
            }
            if (!(obj7 instanceof Long)) {
                obj7 = null;
            }
            l = (Long) obj7;
        } else {
            obj7 = null;
            if (!(obj7 instanceof Long)) {
                obj7 = null;
            }
            l = (Long) obj7;
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        j3 = jLongValue;
        ᛳᛵᛵᛵ r3114 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        objArr2 = new Object[0];
        if (obj != null) {
            int i113 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r3115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
            ((ᛷᛵᲁᛶ) r3115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᛱᛱᛷᛲ r3116 = r3115.ᛳᲈᲁᛲ();
            r3116.ᛸᛲᛵᲁ();
            r3116.ᲈᛵᲇᛶ = "getMemberCount";
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
            r1 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r3116.ᛶᛴᛵᲁ());
            if (r1 != null) {
                obj8 = r1.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
            } else {
                obj8 = null;
            }
            if (!(obj8 instanceof Integer)) {
                obj8 = null;
            }
            num2 = (Integer) obj8;
        } else {
            obj8 = null;
            if (!(obj8 instanceof Integer)) {
                obj8 = null;
            }
            num2 = (Integer) obj8;
        }
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        ᛳᛵᛵᛵ r3117 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        objArr3 = new Object[0];
        if (obj != null) {
            int i114 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r1111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
            ((ᛷᛵᲁᛶ) r1111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᛱᛱᛷᛲ r1112 = r1111.ᛳᲈᲁᛲ();
            r1112.ᛸᛲᛵᲁ();
            r1112.ᲈᛵᲇᛶ = "getLastMessage";
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
            r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r1112.ᛶᛴᛵᲁ());
            if (r2 != null) {
                obj10 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
            } else {
                obj10 = null;
            }
        } else {
            obj10 = null;
        }
        if (obj10 == null) {
            obj10 = null;
        }
        obj9 = obj10;
        if (obj9 == null) {
            str4 = "";
            j4 = -940770181255168L;
        } else {
            ᛳᛵᛵᛵ r3118 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            objArr4 = new Object[0];
            int i115 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r1113 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj9);
            j4 = -940770181255168L;
            ((ᛷᛵᲁᛶ) r1113.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᛱᛱᛷᛲ r3119 = r1113.ᛳᲈᲁᛲ();
            r3119.ᛸᛲᛵᲁ();
            r3119.ᲈᛵᲇᛶ = "getContent";
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
            r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r3119.ᛶᛴᛵᲁ());
            if (r4 != null) {
                obj12 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
            } else {
                obj12 = null;
            }
            if (!(obj12 instanceof String)) {
                obj12 = null;
            }
            str3 = (String) obj12;
            if (str3 == null) {
                str3 = "";
            }
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
                string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3.replace('\n', ' ').replace('\r', ' ')).toString();
                if (string.length() > 80) {
                    string = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(80, string).concat("...");
                }
            } else {
                ᛳᛵᛵᛵ r412 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                objArr5 = new Object[0];
                int i116 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r413 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj9);
                ((ᛷᛵᲁᛶ) r413.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r414 = r413.ᛳᲈᲁᛲ();
                r414.ᛸᛲᛵᲁ();
                r414.ᲈᛵᲇᛶ = "getMsgType";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r414.ᛶᛴᛵᲁ());
                if (r3 != null) {
                    obj11 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr5, 0));
                } else {
                    obj11 = null;
                }
                if (!(obj11 instanceof Integer)) {
                    obj11 = null;
                }
                num3 = (Integer) obj11;
                if (num3 != null) {
                    string = "消息类型 " + num3.intValue();
                } else {
                    string = "";
                }
            }
            str4 = string;
        }
        if (!z4) {
            ᛳᛵᛵᛵ r415 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            objArr6 = new Object[0];
            if (obj != null) {
                int i117 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r416 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r416.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r417 = r416.ᛳᲈᲁᛲ();
                r417.ᛸᛲᛵᲁ();
                r417.ᲈᛵᲇᛶ = "getCoreInfo";
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r417.ᛶᛴᛵᲁ());
                if (r5 != null) {
                    obj13 = r5.ᛶᲈᛸ(Arrays.copyOf(objArr6, 0));
                } else {
                    obj13 = null;
                }
                if (obj13 != null) {
                    obj17 = obj13;
                }
            } else {
                obj13 = null;
                if (obj13 != null) {
                    obj17 = obj13;
                }
            }
            str5 = ᛶᲈᛸ(obj17, "getName");
            z3 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5);
            r6 = ᛶᛴᛵᲁ;
            if (z3) {
                r6.getClass();
                str5 = ᛶᲈᛸ(obj17, "getDesc");
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5)) {
                    str5 = str19;
                }
            }
            String str26 = str5;
            str6 = ᛶᲈᛸ(obj17, "getIcon");
            if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str6, "http", false)) {
                r6.getClass();
                str6 = ᲇᛸᛵᛶ(str6);
            }
            return new ᛱᛴᛱᛱ(str19, iIntValue2, false, str26, "", "", "", "", "", str26, str6, iIntValue, j3, j2, str4, z5, z6, z, z2, ᛷᲇᲁᛴ.ᲁᲈᲁᛶ);
        }
        r7 = (ᲁᲈᛵᲀ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(ᲀᲈᛳᲁ(obj, str));
        if (r7 != null) {
            str7 = r7.ᛶᛴᛵᲁ;
        } else {
            str7 = null;
        }
        if (str7 == null) {
            str7 = "";
        }
        str8 = str7;
        obj14 = map.get(str8);
        str9 = ᛶᲈᛸ(obj14, "getSecUid");
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            str9 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, "sec_uid");
            if (str9 == null) {
                str9 = "";
            }
        }
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
            str9 = (String) linkedHashMap.get(str8);
            if (str9 == null) {
                str9 = "";
            }
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
                if (r7 != null) {
                    str9 = r7.ᲈᛵᲇᛶ;
                } else {
                    str9 = null;
                }
                if (str9 == null) {
                    str9 = "";
                }
            }
        }
        String str27 = str9;
        str10 = ᛶᲈᛸ(obj14, "getRemarkName");
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str10)) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            str10 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, "remark_name");
            if (str10 == null) {
                str10 = "";
            }
        }
        str11 = str10;
        str12 = ᛶᲈᛸ(obj14, "getNickname");
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str12)) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            str12 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, "nickname");
            if (str12 == null) {
                str12 = "";
            }
        }
        str13 = str12;
        str14 = ᛶᲈᛸ(obj14, "getDisplayName");
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        str15 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, "unique_id");
        if (str15 == null) {
            str15 = "";
        }
        str16 = str15;
        String str28 = ᲁᛵᛵᛶ(obj14);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str14)) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str11)) {
                str18 = str11;
            } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13)) {
                if (r7 != null) {
                }
                if (str18 == null) {
                    str18 = "";
                }
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str18)) {
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str16)) {
                        str18 = "好友信息暂未加载";
                    } else {
                        str18 = str16;
                    }
                }
            } else {
                str18 = str13;
            }
            str17 = str18;
        } else {
            str17 = str14;
        }
        return new ᛱᛴᛱᛱ(str19, iIntValue2, str17, str8, str27, str16, str11, str13, str14, str28, j3, j2, str4, z6, z, z2, ᛷᲇᲁᛴ.ᛴᛱᛲᛵ, 32768);
    }

    public static List ᲈᛶᛱᛳ() {
        List listSingletonList;
        Method method = ᲈᛵᛵᲇ.ᛵᲇᛴᲇ;
        int i = 0;
        int i2 = 0;
        if (method == null) {
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "读取全部收藏表情失败: method is null", -940568317792256L) != 0) {
                int length = "读取全部收藏表情失败: method is null".length();
                while (i2 < length) {
                    int i3 = i2 + 2000;
                    if (i3 > length) {
                        i3 = length;
                    }
                    String strSubstring = "读取全部收藏表情失败: method is null".substring(i2, i3);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i2 = i3;
                }
            }
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        try {
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, Boolean.TRUE);
            List list = objInvoke instanceof List ? (List) objInvoke : null;
            if (list == null) {
                list = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
            }
            String str = ᲁᛱᲇᛳ();
            LinkedHashMap linkedHashMap = ᲇᛲᛲᛳ;
            synchronized (linkedHashMap) {
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛸᛲᛵᲁ, str)) {
                    linkedHashMap.clear();
                    ᛸᛲᛵᲁ = str;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ᛷᲁᲁᛷ r10 = new ᛷᲁᲁᛷ(new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲇᛸᛴᲇ.ᛴᛸᲁᛷ(new ᛵᛴᛲᛷ(list, (byte) 1)), new ᛳᛵᛳᛳ(linkedHashSet, str, i == true ? (byte) 1 : (byte) 0))), new ᛳᲇᲇᲀ((byte) 20));
                if (r10.hasNext()) {
                    Object next = r10.next();
                    if (r10.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (r10.hasNext()) {
                            arrayList.add(r10.next());
                        }
                        listSingletonList = arrayList;
                    } else {
                        listSingletonList = Collections.singletonList(next);
                    }
                } else {
                    listSingletonList = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                }
                linkedHashMap.keySet().retainAll(linkedHashSet);
            }
            String str2 = "读取当前账号收藏表情: " + listSingletonList.size() + " 个";
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (str2.length() != 0) {
                int length2 = str2.length();
                while (i < length2) {
                    int i4 = i + 2000;
                    if (i4 > length2) {
                        i4 = length2;
                    }
                    String strSubstring2 = str2.substring(i, i4);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                    i = i4;
                }
            }
            return listSingletonList;
        } catch (Throwable th) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("读取当前账号收藏表情失败", th);
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0215 A[Catch: all -> 0x02a9, CancellationException -> 0x02e8, TryCatch #2 {CancellationException -> 0x02e8, all -> 0x02a9, blocks: (B:12:0x0029, B:20:0x004a, B:22:0x0050, B:24:0x005a, B:27:0x0071, B:29:0x0078, B:30:0x0087, B:32:0x008d, B:33:0x00a7, B:38:0x00e4, B:39:0x00eb, B:40:0x00ec, B:42:0x00f0, B:44:0x00fa, B:46:0x0109, B:48:0x0113, B:49:0x0120, B:51:0x0126, B:53:0x0137, B:54:0x013b, B:55:0x013f, B:57:0x0145, B:58:0x014f, B:59:0x0153, B:62:0x015b, B:64:0x016c, B:66:0x0176, B:70:0x0182, B:72:0x0186, B:74:0x0190, B:76:0x01a4, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:87:0x01d0, B:89:0x01da, B:91:0x01e9, B:93:0x01ed, B:95:0x01f3, B:98:0x01fa, B:100:0x0200, B:102:0x020f, B:125:0x024d, B:126:0x0259, B:128:0x025f, B:133:0x0276, B:134:0x027a, B:136:0x0284, B:138:0x028c, B:139:0x0290, B:105:0x0215, B:107:0x021b, B:109:0x021f, B:111:0x0225, B:114:0x022c, B:116:0x0232, B:118:0x023a, B:122:0x0242, B:84:0x01ca), top: B:157:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x021b A[Catch: all -> 0x02a9, CancellationException -> 0x02e8, TryCatch #2 {CancellationException -> 0x02e8, all -> 0x02a9, blocks: (B:12:0x0029, B:20:0x004a, B:22:0x0050, B:24:0x005a, B:27:0x0071, B:29:0x0078, B:30:0x0087, B:32:0x008d, B:33:0x00a7, B:38:0x00e4, B:39:0x00eb, B:40:0x00ec, B:42:0x00f0, B:44:0x00fa, B:46:0x0109, B:48:0x0113, B:49:0x0120, B:51:0x0126, B:53:0x0137, B:54:0x013b, B:55:0x013f, B:57:0x0145, B:58:0x014f, B:59:0x0153, B:62:0x015b, B:64:0x016c, B:66:0x0176, B:70:0x0182, B:72:0x0186, B:74:0x0190, B:76:0x01a4, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:87:0x01d0, B:89:0x01da, B:91:0x01e9, B:93:0x01ed, B:95:0x01f3, B:98:0x01fa, B:100:0x0200, B:102:0x020f, B:125:0x024d, B:126:0x0259, B:128:0x025f, B:133:0x0276, B:134:0x027a, B:136:0x0284, B:138:0x028c, B:139:0x0290, B:105:0x0215, B:107:0x021b, B:109:0x021f, B:111:0x0225, B:114:0x022c, B:116:0x0232, B:118:0x023a, B:122:0x0242, B:84:0x01ca), top: B:157:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x021f A[Catch: all -> 0x02a9, CancellationException -> 0x02e8, TryCatch #2 {CancellationException -> 0x02e8, all -> 0x02a9, blocks: (B:12:0x0029, B:20:0x004a, B:22:0x0050, B:24:0x005a, B:27:0x0071, B:29:0x0078, B:30:0x0087, B:32:0x008d, B:33:0x00a7, B:38:0x00e4, B:39:0x00eb, B:40:0x00ec, B:42:0x00f0, B:44:0x00fa, B:46:0x0109, B:48:0x0113, B:49:0x0120, B:51:0x0126, B:53:0x0137, B:54:0x013b, B:55:0x013f, B:57:0x0145, B:58:0x014f, B:59:0x0153, B:62:0x015b, B:64:0x016c, B:66:0x0176, B:70:0x0182, B:72:0x0186, B:74:0x0190, B:76:0x01a4, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:87:0x01d0, B:89:0x01da, B:91:0x01e9, B:93:0x01ed, B:95:0x01f3, B:98:0x01fa, B:100:0x0200, B:102:0x020f, B:125:0x024d, B:126:0x0259, B:128:0x025f, B:133:0x0276, B:134:0x027a, B:136:0x0284, B:138:0x028c, B:139:0x0290, B:105:0x0215, B:107:0x021b, B:109:0x021f, B:111:0x0225, B:114:0x022c, B:116:0x0232, B:118:0x023a, B:122:0x0242, B:84:0x01ca), top: B:157:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0225 A[Catch: all -> 0x02a9, CancellationException -> 0x02e8, TryCatch #2 {CancellationException -> 0x02e8, all -> 0x02a9, blocks: (B:12:0x0029, B:20:0x004a, B:22:0x0050, B:24:0x005a, B:27:0x0071, B:29:0x0078, B:30:0x0087, B:32:0x008d, B:33:0x00a7, B:38:0x00e4, B:39:0x00eb, B:40:0x00ec, B:42:0x00f0, B:44:0x00fa, B:46:0x0109, B:48:0x0113, B:49:0x0120, B:51:0x0126, B:53:0x0137, B:54:0x013b, B:55:0x013f, B:57:0x0145, B:58:0x014f, B:59:0x0153, B:62:0x015b, B:64:0x016c, B:66:0x0176, B:70:0x0182, B:72:0x0186, B:74:0x0190, B:76:0x01a4, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:87:0x01d0, B:89:0x01da, B:91:0x01e9, B:93:0x01ed, B:95:0x01f3, B:98:0x01fa, B:100:0x0200, B:102:0x020f, B:125:0x024d, B:126:0x0259, B:128:0x025f, B:133:0x0276, B:134:0x027a, B:136:0x0284, B:138:0x028c, B:139:0x0290, B:105:0x0215, B:107:0x021b, B:109:0x021f, B:111:0x0225, B:114:0x022c, B:116:0x0232, B:118:0x023a, B:122:0x0242, B:84:0x01ca), top: B:157:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0229  */
    /* JADX WARN: Code duplicated, block: B:120:0x023f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0242 A[Catch: all -> 0x02a9, CancellationException -> 0x02e8, TryCatch #2 {CancellationException -> 0x02e8, all -> 0x02a9, blocks: (B:12:0x0029, B:20:0x004a, B:22:0x0050, B:24:0x005a, B:27:0x0071, B:29:0x0078, B:30:0x0087, B:32:0x008d, B:33:0x00a7, B:38:0x00e4, B:39:0x00eb, B:40:0x00ec, B:42:0x00f0, B:44:0x00fa, B:46:0x0109, B:48:0x0113, B:49:0x0120, B:51:0x0126, B:53:0x0137, B:54:0x013b, B:55:0x013f, B:57:0x0145, B:58:0x014f, B:59:0x0153, B:62:0x015b, B:64:0x016c, B:66:0x0176, B:70:0x0182, B:72:0x0186, B:74:0x0190, B:76:0x01a4, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:87:0x01d0, B:89:0x01da, B:91:0x01e9, B:93:0x01ed, B:95:0x01f3, B:98:0x01fa, B:100:0x0200, B:102:0x020f, B:125:0x024d, B:126:0x0259, B:128:0x025f, B:133:0x0276, B:134:0x027a, B:136:0x0284, B:138:0x028c, B:139:0x0290, B:105:0x0215, B:107:0x021b, B:109:0x021f, B:111:0x0225, B:114:0x022c, B:116:0x0232, B:118:0x023a, B:122:0x0242, B:84:0x01ca), top: B:157:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x024c  */
    /* JADX WARN: Code duplicated, block: B:193:0x023f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object ᛵᛱᛲᛴ(String str, ᛳᛵᛳ r20, boolean z, ᲀᛶᛲᲀ r22) {
        ᛴᛵᛳᛳ r1;
        Object next;
        Constructor<?> constructor;
        Object[] enumConstants;
        Object obj;
        Object obj2;
        int length;
        int i;
        Object obj3;
        Enum r12;
        String strName;
        if (r22 instanceof ᛴᛵᛳᛳ) {
            r1 = (ᛴᛵᛳᛳ) r22;
            int i2 = r1.ᛷᲈᛸᲀ;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r1.ᛷᲈᛸᲀ = i2 - Integer.MIN_VALUE;
            } else {
                r1 = new ᛴᛵᛳᛳ(this, r22);
            }
        } else {
            r1 = new ᛴᛵᛳᛳ(this, r22);
        }
        ᛴᛵᛳᛳ r10 = r1;
        Object obj4 = r10.ᛸᛳᛱᛷ;
        int i3 = r10.ᛷᲈᛸᲀ;
        int i4 = 0;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj4);
                    return obj4;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj4);
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(r20.ᲈᛵᲇᛶ())) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: 表情数据为空");
            }
            Object obj5 = ᛵᛷᛶ();
            if (obj5 == null) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: messageService is null");
            }
            ᛸᛳᛱ r2 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
            ᛴᲈᛵᛷ r3 = ᛴᲈᛵᛷ.ᛱᲇᛱᲈ;
            List<ᲁᛷᲁᛳ> list = ᛶᲀᲇᛶ.ᲁᲈᛳᛸ(r3.ᛴᛱᛲᛵ, r3.ᛲᛲᛸᲈ, r3.ᲁᲈᲁᛶ);
            boolean zIsEmpty = list.isEmpty();
            ᛷᲀᛲᛶ r5 = ᲈᛵᲇᛶ;
            if (!zIsEmpty) {
                if (list.size() != 4) {
                    throw new IllegalStateException("Check failed.");
                }
                ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
                for (ᲁᛷᲁᛳ r7 : list) {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    Method method = r7.ᲈᛵᲇᛶ(ᛴᲁᲀᛱ.ᲁᛱᲇᛳ(), null);
                    method.setAccessible(true);
                    arrayList.add(method);
                }
                ᛶᛴᛲᲀ r4 = new ᛶᛴᛲᲀ((Method) arrayList.get(0), (Method) arrayList.get(1), (Method) arrayList.get(2), (Method) arrayList.get(3));
                String str2 = r20.ᲈᛵᲇᛶ();
                ᛷᛷᛶᛶ r8 = (ᛷᛷᛶᛶ) r5.getValue();
                r10.ᛷᲈᛸᲀ = 1;
                Serializable serializable = r4.ᲈᛶᛱᛳ(obj5, str, z, str2, r8, 30000L, r10);
                ᛱᲇᛶ r6 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                return serializable == r6 ? r6 : serializable;
            }
            Method method2 = ᲈᛵᛵᲇ.ᛵᛷᛶ;
            if (method2 == null) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, "未找到表情发送入口");
            }
            method2.setAccessible(true);
            Class cls = (Class) ᲁᲇᲁᲈ.ᛷᲀᛸᛶ(method2.getParameterTypes());
            if (cls == null) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: request class is null");
            }
            ArrayList arrayList2 = ᛶᛴᛵᲁ(cls);
            ArrayList<Field> arrayList3 = new ArrayList();
            for (Object obj6 : arrayList2) {
                if (!Modifier.isStatic(((Field) obj6).getModifiers())) {
                    arrayList3.add(obj6);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                ((Field) it.next()).setAccessible(true);
            }
            Iterator it2 = arrayList3.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                Field field = (Field) next;
                if (!field.getType().isPrimitive() && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field.getType(), String.class) && !field.getType().isEnum()) {
                    break;
                }
            }
            Field field2 = (Field) next;
            if (field2 == null) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: emoji field is null");
            }
            Object obj7 = ((ᛷᛷᛶᛶ) r5.getValue()).ᛶᛴᛵᲁ(field2.getType(), r20.ᲈᛵᲇᛶ());
            if (obj7 == null) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: 表情数据无法恢复");
            }
            Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
            int length2 = declaredConstructors.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length2) {
                    constructor = null;
                    break;
                }
                constructor = declaredConstructors[i5];
                if (constructor.getParameterCount() == 1 && constructor.getParameterTypes()[0].isEnum()) {
                    break;
                }
                i5++;
            }
            if (constructor == null) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: request constructor is null");
            }
            constructor.setAccessible(true);
            Class<?> cls2 = constructor.getParameterTypes()[0];
            Object[] enumConstants2 = cls2.getEnumConstants();
            if (enumConstants2 != null) {
                int length3 = enumConstants2.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length3) {
                        obj2 = null;
                        break;
                    }
                    obj2 = enumConstants2[i6];
                    Enum r9 = obj2 instanceof Enum ? (Enum) obj2 : null;
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9 != null ? r9.name() : null, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-842518509391872L))) {
                        break;
                    }
                    i6++;
                }
                if (obj2 == null) {
                    enumConstants = cls2.getEnumConstants();
                    if (enumConstants != null) {
                        length = enumConstants.length;
                        i = 0;
                        while (true) {
                            if (i < length) {
                                obj3 = enumConstants[i];
                                if (obj3 instanceof Enum) {
                                    r12 = (Enum) obj3;
                                } else {
                                    r12 = null;
                                }
                                if (r12 == null && (strName = r12.name()) != null && ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(strName, "HUOSHAN", false)) {
                                    i++;
                                } else {
                                    obj = obj3;
                                }
                            } else {
                                obj = null;
                            }
                        }
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: scene is null");
                    }
                    obj2 = obj;
                }
            } else {
                enumConstants = cls2.getEnumConstants();
                if (enumConstants != null) {
                    length = enumConstants.length;
                    i = 0;
                    while (true) {
                        if (i < length) {
                            obj3 = enumConstants[i];
                            if (obj3 instanceof Enum) {
                                r12 = (Enum) obj3;
                            } else {
                                r12 = null;
                            }
                            if (r12 == null) {
                            }
                            obj = obj3;
                        } else {
                            obj = null;
                        }
                        i++;
                    }
                } else {
                    obj = null;
                }
                if (obj == null) {
                    return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: scene is null");
                }
                obj2 = obj;
            }
            Object objNewInstance = constructor.newInstance(obj2);
            for (Field field3 : arrayList3) {
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field3.getType(), Integer.TYPE)) {
                    field3.setInt(objNewInstance, z ? 1 : 2);
                } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field3.getType(), String.class)) {
                    field3.set(objNewInstance, str);
                } else if (field3 == field2) {
                    field3.set(objNewInstance, obj7);
                }
            }
            int parameterCount = method2.getParameterCount();
            Object[] objArr = new Object[parameterCount];
            objArr[0] = objNewInstance;
            method2.invoke(obj5, Arrays.copyOf(objArr, parameterCount));
            return new ᲇᲀᛶᛲ(Boolean.TRUE, "已提交发送");
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            th = th;
            Throwable cause = th.getCause();
            if (cause != null) {
                th = cause;
            }
            String strConcat = "发送收藏表情失败：".concat(th.getClass().getSimpleName());
            if (strConcat.length() != 0) {
                int length4 = strConcat.length();
                while (i4 < length4) {
                    int i7 = i4 + 2000;
                    if (i7 > length4) {
                        i7 = length4;
                    }
                    String strSubstring = strConcat.substring(i4, i7);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i4 = i7;
                }
            }
            return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送收藏表情失败");
        }
    }

    public final List ᲁᛵᲀᛵ() {
        Object objInvoke;
        Method method;
        Method method2 = ᲈᛵᛵᲇ.ᲁᛵᲀᛵ;
        int i = 0;
        ᛶᛳᛲᲇ r8 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (method2 != null) {
            try {
                method2.setAccessible(true);
                if (Modifier.isStatic(method2.getModifiers()) || (method = ᲈᛵᛵᲇ.ᲈᛶᛱᛳ) == null) {
                    objInvoke = null;
                } else {
                    method.setAccessible(true);
                    objInvoke = method.invoke(null, null);
                }
                if (Modifier.isStatic(method2.getModifiers()) || objInvoke != null) {
                    Object objInvoke2 = method2.invoke(objInvoke, null);
                    List list = objInvoke2 instanceof List ? (List) objInvoke2 : null;
                    if (list == null) {
                        list = r8;
                    }
                    List list2 = ᲇᛸᛴᲇ.ᛷᲇᛲᛷ(ᲇᛸᛴᲇ.ᲇᛳᛸᛱ(new ᲇᲈᲇᛴ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲇᛸᛴᲇ.ᛴᛸᲁᛷ(new ᛵᛴᛲᛷ(list, (byte) 1)), new ᛶᛲᲈᲈ(1, this, ᛵᛸᛶᛳ.class, "createFireEmojiMessage", "createFireEmojiMessage(Ljava/lang/Object;)Lcom/ss/android/ugc/awemes/model/FireEmojiMessage;", 0, (byte) 26)), new ᛳᲇᲇᲀ((byte) 23), (byte) 0), 80));
                    String str = "读取最近收藏/大图表情: " + list2.size() + " 个";
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (str.length() != 0) {
                        int length = str.length();
                        while (i < length) {
                            int i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring = str.substring(i, i2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i = i2;
                        }
                    }
                    return list2;
                }
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if ("读取最近表情失败: singleton is null".length() != 0) {
                    int length2 = "读取最近表情失败: singleton is null".length();
                    while (i < length2) {
                        int i3 = i + 2000;
                        if (i3 > length2) {
                            i3 = length2;
                        }
                        String strSubstring2 = "读取最近表情失败: singleton is null".substring(i, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                        i = i3;
                    }
                }
            } catch (Throwable th) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("读取最近收藏/大图表情失败", th);
                return r8;
            }
        } else if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "读取最近表情失败: method is null", -940568317792256L) != 0) {
            int length3 = "读取最近表情失败: method is null".length();
            while (i < length3) {
                int i4 = i + 2000;
                if (i4 > length3) {
                    i4 = length3;
                }
                String strSubstring3 = "读取最近表情失败: method is null".substring(i, i4);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                i = i4;
            }
        }
        return r8;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x000b, B:9:0x001a, B:11:0x0020, B:13:0x0024, B:15:0x002e, B:17:0x0034), top: B:26:0x0001 }] */
    public static Object ᛲᛴᲁᛷ(ᲀᛸᲁᛱ r4) {
        Object objInvoke;
        Object obj;
        Method method;
        try {
            ᛸᛵᲇᛲ r1 = ᛸᛵᲇᛲ.ᛶᛴᛵᲁ;
            objInvoke = ᛸᛵᲇᛲ.ᲈᛵᲇᛶ.get();
            if (objInvoke != null) {
                if (!((Boolean) r4.ᲁᲈᲁᛶ(objInvoke)).booleanValue()) {
                    objInvoke = null;
                }
                if (objInvoke == null) {
                    obj = ᛷᲈᛸᲀ();
                    if (obj != null) {
                        objInvoke = null;
                    } else {
                        objInvoke = null;
                    }
                }
            } else {
                obj = ᛷᲈᛸᲀ();
                if (obj != null || (method = ᲈᛵᛵᲇ.ᛲᛲᛸᲈ) == null || !method.getDeclaringClass().isInstance(obj) || (objInvoke = method.invoke(obj, null)) == null || !((Boolean) r4.ᲁᲈᲁᛶ(objInvoke)).booleanValue()) {
                    objInvoke = null;
                }
            }
        } catch (Throwable th) {
            objInvoke = new ᛴᲇᛴᛶ(th);
        }
        if (objInvoke instanceof ᛴᲇᛴᛶ) {
            return null;
        }
        return objInvoke;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
    public static ᲀᛸᛵ ᛵᛸᛵᛴ(ᛷᛲᲁᛶ r9) {
        Object obj;
        String name;
        boolean z;
        Class<?> cls;
        String name2;
        Class<?>[] parameterTypes;
        Class cls2;
        Class<?>[] parameterTypes2;
        Class cls3;
        Field field = ᲈᛵᛵᲇ.ᲇᲈᛷᲈ;
        Object obj2 = null;
        if (field == null) {
            return null;
        }
        Method method = ᲈᛵᛵᲇ.ᲈᛴᛱᲇ;
        Method method2 = ᲈᛵᛵᲇ.ᛶᛱᛳᛸ;
        try {
            field.setAccessible(true);
            Object obj3 = field.get(null);
            if (obj3 != null) {
                if (method != null && (parameterTypes2 = method.getParameterTypes()) != null && (cls3 = (Class) ᲁᲇᲁᲈ.ᛸᛲᛱᲀ(parameterTypes2)) != null) {
                    name = cls3.getName();
                } else {
                    name = null;
                }
                byte b = 0;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(name, "com.ss.android.ugc.aweme.emoji.selfemoji.ISelfEmojiObserver")) {
                    if (method2 != null && (parameterTypes = method2.getParameterTypes()) != null && (cls2 = (Class) ᲁᲇᲁᲈ.ᛸᛲᛱᲀ(parameterTypes)) != null) {
                        name2 = cls2.getName();
                    } else {
                        name2 = null;
                    }
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(name2, "com.ss.android.ugc.aweme.emoji.selfemoji.ISelfEmojiObserver")) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    cls = (Class) ᲁᲇᲁᲈ.ᲈᛴᛸᲀ(method.getParameterTypes());
                } else {
                    cls = Class.forName("com.ss.android.ugc.aweme.emoji.selfemoji.ISelfEmojiObserver", false, obj3.getClass().getClassLoader());
                }
                Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new ᲁᲇᲀᛲ(r9, b));
                if (z) {
                    if (method != null) {
                        method.setAccessible(true);
                        method.invoke(obj3, objNewProxyInstance);
                        obj = new ᲀᛸᛵ(obj3, objNewProxyInstance, null);
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                } else {
                    Collection collection = ᛴᛱᛲᛵ(obj3);
                    if (collection == null) {
                        obj = null;
                    } else {
                        synchronized (collection) {
                            if (!collection.contains(objNewProxyInstance)) {
                                collection.add(objNewProxyInstance);
                            }
                        }
                        obj = new ᲀᛸᛵ(obj3, objNewProxyInstance, collection);
                    }
                }
            } else {
                obj = null;
            }
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th2 != null) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("注册抖音收藏表情监听失败", th2);
        }
        if (!(obj instanceof ᛴᲇᛴᛶ)) {
            obj2 = obj;
        }
        return (ᲀᛸᛵ) obj2;
    }

    public static String ᛵᲇᛴᲇ(String str) {
        switch (ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(str, '.', "").toLowerCase(Locale.ROOT)) {
            case "bmp":
                return "image/bmp";
            case "gif":
                return "image/gif";
            case "png":
                return "image/png";
            case "heic":
                return "image/heic";
            case "heif":
                return "image/heic";
            case "webp":
                return "image/webp";
            default:
                return "image/jpeg";
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0051  */
    public static String ᲁᛱᲇᛳ() {
        String str;
        Object obj = null;
        Class cls = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ("com.ss.android.ugc.aweme.account.AccountProxyService", null, 3);
        if (cls != null) {
            int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛱᛱᛷᛲ r0 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(cls).ᛳᲈᲁᛲ();
            r0.ᲈᛵᲇᛶ = "userService";
            ᛴᛳᲁᛳ r1 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r0.ᛶᛴᛵᲁ());
            if (r1 != null) {
                obj = r1.ᛵᛸᛵᛴ(new Object[0]);
            }
        }
        if (obj != null) {
            int i2 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛱᛱᛷᛲ r2 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj).ᛳᲈᲁᛲ();
            r2.ᲈᛵᲇᛶ = "getCurUserId";
            ᛴᛳᲁᛳ r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r2.ᛶᛴᛵᲁ());
            if (r3 == null || (str = (String) r3.ᲁᛱᲀᲈ(new Object[0])) == null) {
                str = "0";
            }
        } else {
            str = "0";
        }
        if (!str.equals("0")) {
            try {
                ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().putString("uid", str);
            } catch (Throwable unused) {
            }
        }
        return str;
    }

    public static String ᲇᛸᛵᛶ(String str) {
        int length;
        int i = ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(str, "http", 0, false, 6);
        if (i < 0) {
            return "";
        }
        List list = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(Integer.valueOf(ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, '\"', i, 4)), Integer.valueOf(ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, '\\', i, 4)), Integer.valueOf(ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, ',', i, 4)), Integer.valueOf(ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, ']', i, 4)), Integer.valueOf(ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, '}', i, 4)));
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) obj).intValue() > i) {
                arrayList.add(obj);
            }
        }
        Integer num = (Integer) ᲈᛴᛱᛵ.ᛵᛵᛴ(arrayList);
        if (num != null) {
            length = num.intValue();
        } else {
            length = str.length();
        }
        return ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str.substring(i, length), "\\/", "/");
    }

    public static ᲀᲁᲀᲁ ᲇᲈᛱᛵ(ᛳᛵᛳ r16) {
        Object obj;
        try {
            obj = ᛲᲈᛴᛵ.ᲇᲈᛱᛵ(r16.ᲈᛵᲇᛶ()).ᲈᛵᲇᛶ();
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        if (obj instanceof ᛴᲇᛴᛶ) {
            obj = null;
        }
        ᛱᛷᲇᛲ r0 = (ᛱᛷᲇᛲ) obj;
        if (r0 == null) {
            r0 = new ᛱᛷᲇᛲ();
        }
        ᲇᲀᛶᛲ r1 = ᛱᛸᛷᛸ(r0, "staticUrl");
        ᲇᲀᛶᛲ r2 = ᛱᛸᛷᛸ(r0, "animateUrl");
        String str = ᛲᲀᛳᛶ(r0, "idStr");
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            ᛶᛴᛵᲁ.getClass();
            str = ᛲᲀᛳᛶ(r0, Name.MARK);
        }
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            str = r16.ᲇᛲᛲᛳ();
        }
        String str2 = str;
        String str3 = ᛲᲀᛳᛶ(r0, "displayName");
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
            str3 = r16.ᛶᛴᛵᲁ();
        }
        return new ᲀᲁᲀᲁ(str2, str3, ᛳᲈᲁᛲ(r0, "width"), ᛳᲈᲁᛲ(r0, "height"), ᛲᲀᛳᛶ(r0, "md5"), ᛲᲀᛳᛶ(r0, "stickerType"), ᛲᲀᛳᛶ(r0, "resourceType"), (String) r1.ᛴᛱᛲᛵ, (List) r1.ᛲᛲᛸᲈ, (String) r2.ᛴᛱᛲᛵ, (List) r2.ᛲᛲᛸᲈ);
    }

    public static String ᲈᛴᛱᲇ(Object obj) {
        String string;
        String string2;
        Object obj2 = ᲇᛵᲀᛷ(obj, "idStr");
        if (obj2 != null && (string2 = obj2.toString()) != null) {
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string2) || string2.equals("0")) {
                string2 = null;
            }
            if (string2 != null) {
                return string2;
            }
        }
        Object obj3 = ᲇᛵᲀᛷ(obj, Name.MARK);
        if (obj3 == null || (string = obj3.toString()) == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string) || string.equals("0")) {
            string = null;
        }
        if (string == null) {
            Object obj4 = ᲇᛵᲀᛷ(obj, "resourcesId");
            if (obj4 == null || (string = obj4.toString()) == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string) || string.equals("0")) {
                string = null;
            }
            if (string == null) {
                Object obj5 = ᲇᛵᲀᛷ(obj, "md5");
                if (obj5 == null || (string = obj5.toString()) == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
                    string = null;
                }
                if (string == null) {
                    String str = (String) ᲇᛸᛴᲇ.ᛳᲁᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(new String[]{"staticUrl", "animateUrl"}), new ᛸᛵᛳᛲ(obj, (byte) 3)));
                    if (str == null) {
                        return null;
                    }
                    return "url:" + Integer.toHexString(str.hashCode());
                }
            }
        }
        return string;
    }

    public static ᲇᲀᛶᛲ ᛶᛲᲈᲈ(String str, String str2, boolean z) {
        String string;
        StringBuilder sb;
        Method method = ᲈᛵᛵᲇ.ᛸᛳᛶᲁ;
        if (method == null) {
            return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: picture method is null");
        }
        File file = new File(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString());
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) && file.isFile()) {
            try {
                Class cls = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836230677270528L), null, 3);
                if (cls == null) {
                    return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: PhotoParam class is null");
                }
                Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                cls.getField("path").set(objNewInstance, file.getAbsolutePath());
                cls.getField("relativePath").set(objNewInstance, file.getAbsolutePath());
                String str3 = ᛵᲇᛴᲇ(file.getName());
                cls.getField("mime").set(objNewInstance, str3);
                if (str3.equals("image/gif")) {
                    cls.getField("isGif").setBoolean(objNewInstance, true);
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                if (options.outWidth > 0 && options.outHeight > 0) {
                    cls.getField("width").setInt(objNewInstance, options.outWidth);
                    cls.getField("height").setInt(objNewInstance, options.outHeight);
                }
                if (z) {
                    Long l = ᲇᛱᛴᛱ.ᛶᛵ(10, ᲁᛱᲇᛳ());
                    Long l2 = ᲇᛱᛴᛱ.ᛶᛵ(10, str);
                    if (l != null && l2 != null && l.longValue() != 0) {
                        if (l.longValue() < l2.longValue()) {
                            sb = new StringBuilder();
                            sb.append("0:1:");
                            sb.append(l);
                            sb.append(':');
                            sb.append(l2);
                        } else {
                            sb = new StringBuilder();
                            sb.append("0:1:");
                            sb.append(l2);
                            sb.append(':');
                            sb.append(l);
                        }
                        string = sb.toString();
                    } else {
                        return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: 无法解析单聊会话");
                    }
                } else {
                    string = str;
                }
                method.setAccessible(true);
                method.invoke(null, string, Collections.singletonList(objNewInstance), Boolean.FALSE, Long.valueOf(System.currentTimeMillis()), null, null, null);
                return new ᲇᲀᛶᛲ(Boolean.TRUE, "发送成功");
            } catch (Throwable th) {
                Throwable th2 = th;
                Throwable cause = th2.getCause();
                if (cause != null) {
                    th2 = cause;
                }
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("发送图片消息失败 id=" + str + ", path=" + str2, th2);
                return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: " + th2.getMessage());
            }
        }
        return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: 图片文件不存在");
    }

    public static ᲇᲀᛶᛲ ᲇᛱᲈᛵ(String str, String str2, boolean z) {
        Method method;
        try {
            Object obj = ᛵᛷᛶ();
            int i = 0;
            if (obj == null) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if ("发送失败: messageService is null".length() != 0) {
                    int length = "发送失败: messageService is null".length();
                    while (i < length) {
                        int i2 = i + 2000;
                        if (i2 > length) {
                            i2 = length;
                        }
                        String strSubstring = "发送失败: messageService is null".substring(i, i2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i = i2;
                    }
                }
                return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: messageService is null");
            }
            if (z) {
                method = ᲈᛵᛵᲇ.ᲇᲈᛱᛵ;
            } else {
                method = ᲈᛵᛵᲇ.ᛲᲀᛳᛶ;
            }
            if (method == null) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if ("发送失败: method is null".length() != 0) {
                    int length2 = "发送失败: method is null".length();
                    while (i < length2) {
                        int i3 = i + 2000;
                        if (i3 > length2) {
                            i3 = length2;
                        }
                        String strSubstring2 = "发送失败: method is null".substring(i, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                        i = i3;
                    }
                }
                return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: method is null");
            }
            method.invoke(obj, str, str2);
            return new ᲇᲀᛶᛲ(Boolean.TRUE, "发送成功");
        } catch (Exception e) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("发送消息失败 id = " + str + ", text = " + str2, e);
            return new ᲇᲀᛶᛲ(Boolean.FALSE, "发送失败: " + e.getMessage());
        }
    }
}
