package yyds;

import android.os.Handler;
import android.os.Looper;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᛲᲁᛳ {
    public static volatile ᛳᲀᲈᲀ ᛲᛲᛸᲈ;
    public static volatile Method ᛲᛴᲁᛷ;
    public static volatile Field ᛳᲈᲁᛲ;
    public static volatile Field ᛵᛷᛶ;
    public static volatile Method ᛵᲇᛴᲇ;
    public static volatile Constructor ᛶᛱᛳᛸ;
    public static volatile Class ᛶᛲᲁᲀ;
    public static volatile Method ᛷᲈᛸᲀ;
    public static volatile Field ᛸᛳᛱᛷ;
    public static volatile Field ᛸᛳᛶᲁ;
    public static volatile Method ᛸᛴᲈᛳ;
    public static volatile Class ᲀᛵᛵᲁ;
    public static volatile Field ᲁᛱᲇᛳ;
    public static volatile Field ᲁᛵᲀᛵ;
    public static volatile Method ᲁᲈᛳᛸ;
    public static volatile Field ᲁᲈᲁᛶ;
    public static volatile Field ᲇᲈᛱᛵ;
    public static volatile Field ᲇᲈᛷᲈ;
    public static volatile Field ᲈᛴᛱᲇ;
    public static volatile Method ᲈᛶᛱᛳ;
    public static final ᛴᛲᲁᛳ ᛶᛴᛵᲁ = new ᛴᛲᲁᛳ();
    public static final Handler ᲈᛵᲇᛶ = new Handler(Looper.getMainLooper());
    public static final Object ᲇᛲᛲᛳ = new Object();
    public static final ᛸᛱᛷᲈ ᛸᛲᛵᲁ = new ᛸᛱᛷᲈ(128, 0.75f, true);
    public static final Map ᲇᛸᛵᛶ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
    public static final Map ᛴᛱᛲᛵ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();

    public static void ᛲᛲᛸᲈ(Object obj, ᛴᛲᛸᛶ r6, Object obj2, String str) {
        Field field;
        Class cls;
        Object obj3;
        Object objValueOf;
        Integer num;
        int iIntValue;
        Object obj4;
        Object obj5;
        if (ᲁᲈᲁᛶ(obj, r6, obj2, str)) {
            Method method = ᛵᲇᛴᲇ;
            Method method2 = ᛸᛴᲈᛳ;
            if (method2 == null || (field = ᲈᛴᛱᲇ) == null) {
                return;
            }
            Class<?> declaringClass = method2.getDeclaringClass();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-946856149913600L);
            Object obj6 = ᛴᛱᛲᛵ(obj, declaringClass);
            if (obj6 == null || (cls = ᛶᛲᲁᲀ) == null || (obj3 = ᛴᛱᛲᛵ(obj6, cls)) == null) {
                return;
            }
            Comment comment = ᲁᛱᲇᛳ(obj3);
            String str2 = comment != null ? ᛷᲈᛸᲀ(comment.cid) : null;
            if (obj3 == obj2 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str2, str)) {
                if (method != null) {
                    try {
                        Object objInvoke = method.invoke(obj6, null);
                        obj5 = objInvoke instanceof Integer ? (Integer) objInvoke : null;
                    } catch (Throwable th) {
                        obj5 = new ᛴᲇᛴᛶ(th);
                    }
                    num = (Integer) (obj5 instanceof ᛴᲇᛴᛶ ? null : obj5);
                } else {
                    try {
                        objValueOf = Integer.valueOf(field.getInt(obj2));
                    } catch (Throwable th2) {
                        objValueOf = new ᛴᲇᛴᛶ(th2);
                    }
                    num = (Integer) (objValueOf instanceof ᛴᲇᛴᛶ ? null : objValueOf);
                }
                if (num == null || (iIntValue = num.intValue()) == 4) {
                    return;
                }
                try {
                    method2.invoke(obj6, 4);
                    Map map = ᛴᛱᛲᛵ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-946954934161408L);
                    map.put(obj2, new ᛷᛶᲁᛶ(str, iIntValue, new WeakReference(obj6)));
                    obj4 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                } catch (Throwable th3) {
                    obj4 = new ᛴᲇᛴᛶ(th3);
                }
                Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj4);
                if (th4 != null) {
                    String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-947036538540032L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, th4);
                }
            }
        }
    }

    public static void ᛲᛴᲁᛷ(ᛴᛲᛸᛶ r4, boolean z) {
        synchronized (r4) {
            r4.ᲇᛸᛵᛶ = false;
            r4.ᛴᛱᛲᛵ = 3;
            r4.ᛲᛲᛸᲈ = false;
            r4.ᲁᲈᲁᛶ = false;
            if (z) {
                r4.ᛸᛳᛱᛷ = false;
            }
            r4.ᲀᛵᛵᲁ++;
        }
    }

    public static Object ᛴᛱᛲᛵ(Object obj, Class cls) {
        Object obj2;
        ᛴᛸᲇᛶ r1 = new ᛴᛸᲇᛶ(ᲇᛸᛴᲇ.ᛶᛱᛸᛲ(new ᲇᲈᲇᛴ(ᲇᛸᛴᲇ.ᛸᛲᲁᲀ(obj.getClass(), new ᛲᛲᛲᛳ((byte) 14)), new ᛲᛲᛲᛳ((byte) 15), (byte) 2), new ᛲᛲᛲᛳ((byte) 16)));
        while (r1.hasNext()) {
            Field field = (Field) r1.next();
            if (!Modifier.isStatic(field.getModifiers()) && (obj2 = ᛶᛲᲁᲀ(field, obj)) != null && cls.isInstance(obj2)) {
                return obj2;
            }
        }
        return null;
    }

    public static Object ᛶᛲᲁᲀ(Field field, Object obj) {
        Object obj2;
        if (field == null) {
            return null;
        }
        try {
            field.setAccessible(true);
            obj2 = field.get(obj);
        } catch (Throwable th) {
            obj2 = new ᛴᲇᛴᛶ(th);
        }
        if (obj2 instanceof ᛴᲇᛴᛶ) {
            return null;
        }
        return obj2;
    }

    public static void ᛶᛴᛵᲁ(Object obj) {
        ᛴᛲᛸᛶ r3;
        Map map = ᲇᛸᛵᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-947199747297280L);
        synchronized (map) {
            r3 = (ᛴᛲᛸᛶ) map.remove(obj);
        }
        if (r3 != null) {
            ᛲᛴᲁᛷ(r3, false);
        }
    }

    public static String ᛷᲈᛸᲀ(String str) {
        String string;
        if (str == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString()) == null || string.length() <= 0 || string.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-947590589321216L)) || string.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-947599179255808L))) {
            return null;
        }
        return string;
    }

    public static void ᛸᛲᛵᲁ(ᛳᲀᲈᲀ r2) {
        boolean z;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛲᛲᛸᲈ, r2)) {
            return;
        }
        synchronized (ᲇᛲᛲᛳ) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛲᛲᛸᲈ, r2)) {
                z = false;
            } else {
                ᛲᛲᛸᲈ = r2;
                ᛸᛲᛵᲁ.clear();
                z = true;
            }
        }
        if (z) {
            Map map = ᲇᛸᛵᛶ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-947268466774016L);
            synchronized (map) {
                map.clear();
            }
            ᲇᲈᛱᛵ(null);
        }
    }

    public static boolean ᛸᛳᛱᛷ(String str) {
        boolean z;
        synchronized (ᲇᛲᛲᛳ) {
            ᲈᛷᛶᛳ r3 = (ᲈᛷᛶᛳ) ᛸᛲᛵᲁ.get(str);
            z = false;
            if (r3 != null && r3.ᛶᛴᛵᲁ) {
                z = true;
            }
        }
        return z;
    }

    public static boolean ᲀᛵᛵᲁ(Comment comment, ᛳᲀᲈᲀ r4) {
        if (r4.ᲈᛵᲇᛶ && comment.getClass().getName().equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-947337186250752L))) {
            return true;
        }
        String str = comment.text;
        if (str != null) {
            Set set = r4.ᛶᛴᛵᲁ;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, (String) it.next(), false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static Comment ᲁᛱᲇᛳ(Object obj) {
        Comment comment;
        Class cls = ᛶᛲᲁᲀ;
        if (cls == null || !cls.isInstance(obj)) {
            return null;
        }
        try {
            Field field = ᲁᛱᲇᛳ;
            Object obj2 = field != null ? field.get(obj) : null;
            comment = obj2 instanceof Comment ? (Comment) obj2 : null;
        } catch (Throwable th) {
            comment = new ᛴᲇᛴᛶ(th);
        }
        return comment instanceof ᛴᲇᛴᛶ ? null : comment;
    }

    public static boolean ᲁᲈᲁᛶ(Object obj, ᛴᛲᛸᛶ r4, Object obj2, String str) {
        ᛴᛲᛸᛶ r1;
        boolean z;
        Method method;
        Object obj3;
        Map map = ᲇᛸᛵᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-947612064157696L);
        synchronized (map) {
            r1 = (ᛴᛲᛸᛶ) map.get(obj);
        }
        if (r1 == r4) {
            synchronized (r4) {
                z = r4.ᲈᛵᲇᛶ.equals(str) && r4.ᲇᛲᛲᛳ.get() == obj2;
            }
            if (z && (method = ᛲᛴᲁᛷ) != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-947680783634432L);
                Class cls = (Class) ᲁᲇᲁᲈ.ᛷᲀᛸᛶ(parameterTypes);
                if (cls != null && (obj3 = ᛴᛱᛲᛵ(obj, cls)) != null && obj3 == obj2) {
                    Comment comment = ᲁᛱᲇᛳ(obj3);
                    return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(comment != null ? ᛷᲈᛸᲀ(comment.cid) : null, str);
                }
            }
        }
        return false;
    }

    public static ᛳᲀᲈᲀ ᲇᛲᛲᛳ() {
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        return new ᛳᲀᲈᲀ(ᲇᛸᛴᲇ.ᲀᛷᛲᲈ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(new ᛶᲁᛵᛷ(new ᛵᛴᛲᛷ((Set) ᛷᛸᛵᛴ.ᛶᛴᛵᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[85]), (byte) 1), ᛶᛸᛳᲀ.ᛶᛲᲁᲀ), ᛸᛳᲈᲇ.ᛶᛲᲁᲀ)), ᛷᛸᛵᛴ.ᲁᛳᛵᲀ());
    }

    public static List ᲇᛸᛵᛶ(List list) {
        Comment comment;
        Integer num;
        Object obj;
        Comment comment2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-946216199786496L);
        if (!list.isEmpty()) {
            ᛳᲀᲈᲀ r0 = ᲇᛲᛲᛳ();
            ᛸᛲᛵᲁ(r0);
            if (r0.ᛶᛴᛵᲁ()) {
                ArrayList arrayList = new ArrayList(list.size());
                int i = 0;
                boolean z = false;
                for (Object obj2 : list) {
                    Comment comment3 = ᲁᛱᲇᛳ(obj2);
                    if (comment3 != null) {
                        String str = ᛷᲈᛸᲀ(comment3.cid);
                        if (ᲀᛵᛵᲁ(comment3, r0) || (str != null && ᛸᛳᛱᛷ(str))) {
                            z = true;
                        } else {
                            arrayList.add(obj2);
                        }
                    } else {
                        Class cls = ᲀᛵᛵᲁ;
                        if (cls == null || !cls.isInstance(obj2)) {
                            comment = null;
                        } else {
                            try {
                                Method method = ᛷᲈᛸᲀ;
                                Object objInvoke = method != null ? method.invoke(obj2, null) : null;
                                comment2 = objInvoke instanceof Comment ? (Comment) objInvoke : null;
                            } catch (Throwable th) {
                                comment2 = new ᛴᲇᛴᛶ(th);
                            }
                            if (comment2 instanceof ᛴᲇᛴᛶ) {
                                comment2 = null;
                            }
                            comment = comment2;
                        }
                        if (comment == null) {
                            arrayList.add(obj2);
                        } else {
                            Class cls2 = ᲀᛵᛵᲁ;
                            if (cls2 == null || !cls2.isInstance(obj2)) {
                                num = null;
                            } else {
                                try {
                                    Method method2 = ᲁᲈᛳᛸ;
                                    Object objInvoke2 = method2 != null ? method2.invoke(obj2, null) : null;
                                    obj = objInvoke2 instanceof Integer ? (Integer) objInvoke2 : null;
                                } catch (Throwable th2) {
                                    obj = new ᛴᲇᛴᛶ(th2);
                                }
                                if (obj instanceof ᛴᲇᛴᛶ) {
                                    obj = null;
                                }
                                num = (Integer) obj;
                            }
                            ᛴᛲᲁᛳ r10 = ᛶᛴᛵᲁ;
                            if ((num == null || num.intValue() != 1) && ((num != null && num.intValue() == 2) || ((num != null && num.intValue() == 306) || r10.ᲁᲈᛳᛸ(comment) != null))) {
                                String str2 = r10.ᲁᲈᛳᛸ(comment);
                                if (!ᲀᛵᛵᲁ(comment, r0)) {
                                    if (str2 != null) {
                                        if (!ᛸᛳᛱᛷ(str2)) {
                                            synchronized (ᲇᛲᛲᛳ) {
                                                ᛸᛱᛷᲈ r7 = ᛸᛲᛵᲁ;
                                                ᲈᛷᛶᛳ r9 = (ᲈᛷᛶᛳ) r7.get(str2);
                                                r7.put(str2, new ᲈᛷᛶᛳ(r9 != null ? r9.ᛶᛴᛵᲁ : false, Boolean.TRUE));
                                            }
                                            ᲇᲈᛱᛵ(str2);
                                        }
                                    }
                                    arrayList.add(obj2);
                                }
                                z = true;
                            } else {
                                String str3 = ᛷᲈᛸᲀ(comment.cid);
                                boolean z2 = ᲀᛵᛵᲁ(comment, r0);
                                if (str3 != null) {
                                    synchronized (ᲇᛲᛲᛳ) {
                                        ᛸᛱᛷᲈ r11 = ᛸᛲᛵᲁ;
                                        ᲈᛷᛶᛳ r12 = (ᲈᛷᛶᛳ) r11.get(str3);
                                        r11.put(str3, new ᲈᛷᛶᛳ(z2, r12 != null ? r12.ᲈᛵᲇᛶ : null));
                                    }
                                }
                                if (z2) {
                                    z = true;
                                } else {
                                    arrayList.add(obj2);
                                }
                            }
                        }
                    }
                }
                if (z) {
                    String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-946237674622976L) + list.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-946336458870784L) + arrayList.size();
                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str4, -940568317792256L) != 0) {
                        int length = str4.length();
                        while (i < length) {
                            int i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring = str4.substring(i, i2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i = i2;
                        }
                    }
                    return arrayList;
                }
            }
        }
        return list;
    }

    public static void ᲇᲈᛱᛵ(String str) {
        ArrayList arrayList;
        Map map = ᛴᛱᛲᛵ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-947779567882240L);
        synchronized (map) {
            Set setEntrySet = map.entrySet();
            ArrayList<Map.Entry> arrayList2 = new ArrayList();
            for (Object obj : setEntrySet) {
                Map.Entry entry = (Map.Entry) obj;
                if (str == null || ((ᛷᛶᲁᛶ) entry.getValue()).ᛶᛴᛵᲁ.equals(str)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList2, 10));
            for (Map.Entry entry2 : arrayList2) {
                arrayList.add(new ᲇᲀᛶᛲ(entry2.getKey(), entry2.getValue()));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ᛴᛱᛲᛵ.remove(((ᲇᲀᛶᛲ) it.next()).ᛴᛱᛲᛵ);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ᲀᛱᛶ r0 = new ᲀᛱᛶ(arrayList, (byte) 5);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), Looper.getMainLooper())) {
            r0.run();
        } else {
            ᲈᛵᲇᛶ.post(r0);
        }
    }

    public static void ᲈᛵᲇᛶ(Field field, Field field2, Class cls, Method method, Method method2, Class cls2, Field field3, Method method3, Field field4, Field field5, Field field6, Field field7, Method method4, Method method5, Method method6, Field field8, Constructor constructor, Field field9, Field field10) {
        Field field11;
        Field field12 = field;
        Field field13 = field2;
        Method method7 = method;
        Method method8 = method2;
        Field field14 = field3;
        Method method9 = method3;
        Field field15 = field4;
        Field field16 = field5;
        Field field17 = field6;
        Field field18 = field7;
        Method method10 = method4;
        Method method11 = method5;
        Method method12 = method6;
        Field field19 = field8;
        Constructor constructor2 = constructor;
        if (field12 != null) {
            field12.setAccessible(true);
        } else {
            field12 = null;
        }
        ᲁᲈᲁᛶ = field12;
        if (field13 != null) {
            field13.setAccessible(true);
        } else {
            field13 = null;
        }
        ᛸᛳᛱᛷ = field13;
        ᲀᛵᛵᲁ = cls;
        if (method7 != null) {
            method7.setAccessible(true);
        } else {
            method7 = null;
        }
        ᛷᲈᛸᲀ = method7;
        if (method8 != null) {
            method8.setAccessible(true);
        } else {
            method8 = null;
        }
        ᲁᲈᛳᛸ = method8;
        ᛶᛲᲁᲀ = cls2;
        if (field14 != null) {
            field14.setAccessible(true);
        } else {
            field14 = null;
        }
        ᲁᛱᲇᛳ = field14;
        if (method9 != null) {
            method9.setAccessible(true);
        } else {
            method9 = null;
        }
        ᛲᛴᲁᛷ = method9;
        if (field15 != null) {
            field15.setAccessible(true);
        } else {
            field15 = null;
        }
        ᲇᲈᛱᛵ = field15;
        if (field16 != null) {
            field16.setAccessible(true);
        } else {
            field16 = null;
        }
        ᛵᛷᛶ = field16;
        if (field17 != null) {
            field17.setAccessible(true);
        } else {
            field17 = null;
        }
        ᛸᛳᛶᲁ = field17;
        if (field18 != null) {
            field18.setAccessible(true);
        } else {
            field18 = null;
        }
        ᲁᛵᲀᛵ = field18;
        if (method10 != null) {
            method10.setAccessible(true);
        } else {
            method10 = null;
        }
        ᲈᛶᛱᛳ = method10;
        if (method11 != null) {
            method11.setAccessible(true);
        } else {
            method11 = null;
        }
        ᛵᲇᛴᲇ = method11;
        if (method12 != null) {
            method12.setAccessible(true);
        } else {
            method12 = null;
        }
        ᛸᛴᲈᛳ = method12;
        if (field19 != null) {
            field19.setAccessible(true);
        } else {
            field19 = null;
        }
        ᲈᛴᛱᲇ = field19;
        if (constructor2 != null) {
            constructor2.setAccessible(true);
        } else {
            constructor2 = null;
        }
        ᛶᛱᛳᛸ = constructor2;
        if (field9 != null) {
            field11 = field9;
            field11.setAccessible(true);
        } else {
            field11 = null;
        }
        ᲇᲈᛷᲈ = field11;
        Field field20 = field10;
        if (field20 != null) {
            field20.setAccessible(true);
        } else {
            field20 = null;
        }
        ᛳᲈᲁᛲ = field20;
    }

    public final String ᲁᲈᛳᛸ(Comment comment) {
        Object next;
        String str = ᛷᲈᛸᲀ(comment.cid);
        ᛵᛱᲇᲇ r10 = new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(new String[]{comment.replyId, comment.rootCommentId}), new ᛶᛲᲈᲈ(1, this, ᛴᛲᲁᛳ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-718089011859456L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-718174911205376L), 0, (byte) 25)));
        while (r10.hasNext()) {
            next = r10.next();
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((String) next, str)) {
                return (String) next;
            }
        }
        next = null;
        return (String) next;
    }
}
