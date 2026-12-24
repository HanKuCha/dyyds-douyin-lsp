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

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛸᛶᛳ {
    public static final ᛷᲀᛲᛶ ᛴᛱᛲᛵ;
    public static final ᛵᛸᛶᛳ ᛶᛴᛵᲁ;
    public static String ᛸᛲᛵᲁ;
    public static final LinkedHashMap ᲇᛲᛲᛳ;
    public static final ConcurrentHashMap ᲇᛸᛵᛶ;
    public static final ᛷᲀᛲᛶ ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-854033316712448L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-854089151287296L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-854205115404288L);
        ᛶᛴᛵᲁ = new ᛵᛸᛶᛳ();
        ᲈᛵᲇᛶ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 4));
        ᲇᛲᛲᛳ = new LinkedHashMap();
        ᛸᛲᛵᲁ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-854462813442048L);
        ᲇᛸᛵᛶ = new ConcurrentHashMap();
        ᛴᛱᛲᛵ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 5));
    }

    public static ᲇᲀᛶᛲ ᛱᛸᛷᛸ(ᛱᛷᲇᛲ r5, String str) {
        Object obj;
        ᛷᛳᲈᛲ r6 = (ᛷᛳᲈᛲ) r5.ᛴᛱᛲᛵ.get(str);
        Object obj2 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (r6 == null) {
            return new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-839026700980224L), obj2);
        }
        if (!(r6 instanceof ᛱᛷᲇᛲ)) {
            return new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-839030995947520L), obj2);
        }
        ᛱᛷᲇᛲ r7 = r6.ᲈᛵᲇᛶ();
        ᛱᛳᛱᛶ r0 = r7.ᛴᛱᛲᛵ;
        String str2 = ᛲᲀᛳᛶ(r7, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-839035290914816L));
        try {
            ᲁᛴᛵᲇ r1 = (ᲁᛴᛵᲇ) r0.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-839052470784000L));
            if (r1 == null) {
                r1 = (ᲁᛴᛵᲇ) r0.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-839086830522368L));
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

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:3:0x0009, B:5:0x0013, B:9:0x0022, B:11:0x0028, B:13:0x002c, B:15:0x0036, B:17:0x003c), top: B:26:0x0009 }] */
    public static Object ᛲᛴᲁᛷ(ᲀᛸᲁᛱ r4) {
        Object objInvoke;
        Object obj;
        Method method;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-833584977416192L);
        try {
            ᛸᛵᲇᛲ r1 = ᛸᛵᲇᛲ.ᛶᛴᛵᲁ;
            objInvoke = ᛸᛵᲇᛲ.ᲈᛵᲇᛶ.get();
            if (objInvoke == null) {
                obj = ᛷᲈᛸᲀ();
                if (obj != null || (method = ᲈᛵᛵᲇ.ᛲᛲᛸᲈ) == null || !method.getDeclaringClass().isInstance(obj) || (objInvoke = method.invoke(obj, null)) == null || !((Boolean) r4.ᲁᲈᲁᛶ(objInvoke)).booleanValue()) {
                    objInvoke = null;
                }
            } else {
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
            }
        } catch (Throwable th) {
            objInvoke = new ᛴᲇᛴᛶ(th);
        }
        if (objInvoke instanceof ᛴᲇᛴᛶ) {
            return null;
        }
        return objInvoke;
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
                obj = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-839018111045632L);
            }
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        Object obj2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-839022406012928L);
        if (obj instanceof ᛴᲇᛴᛶ) {
            obj = obj2;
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
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841148414824448L);
        Field field = (Field) ᲇᛸᛴᲇ.ᛷᲀᛸᛶ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(declaredFields), new ᛳᲇᲇᲀ((byte) 21)), new ᛳᲇᲇᲀ((byte) 22)));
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

    /* JADX WARN: Code duplicated, block: B:25:0x00ae  */
    public static Object ᛵᛷᛶ() {
        Object obj;
        ᛳᛵᛵᛵ r0 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        Method method = ᲈᛵᛵᲇ.ᲁᛵᛵᛶ;
        Object objInvoke = method != null ? method.invoke(null, null) : null;
        if (objInvoke == null) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835101100871680L);
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str, -940568317792256L) != 0) {
                int length = str.length();
                int i = 0;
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
        }
        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835225654923264L);
        Object[] objArr = new Object[0];
        if (objInvoke != null) {
            try {
                int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r1 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(objInvoke);
                ((ᛷᛵᲁᛶ) r1.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r2 = r1.ᛳᲈᲁᛲ();
                r2.ᛸᛲᛵᲁ();
                r2.ᲈᛵᲇᛶ = str2;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                ᛴᛳᲁᛳ r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2.ᛶᛴᛵᲁ());
                if (r3 != null) {
                    obj = r3.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                } else {
                    obj = null;
                }
            } catch (Exception e) {
                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835302964334592L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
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

    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
    public static ᲀᛸᛵ ᛵᛸᛵᛴ(ᛷᛲᲁᛶ r9) {
        Object obj;
        boolean z;
        Class<?> cls;
        Class<?>[] parameterTypes;
        Class cls2;
        Class<?>[] parameterTypes2;
        Class cls3;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-840070378033152L);
        Field field = ᲈᛵᛵᲇ.ᲇᲈᛷᲈ;
        if (field == null) {
            return null;
        }
        Method method = ᲈᛵᛵᲇ.ᲈᛴᛱᲇ;
        Method method2 = ᲈᛵᛵᲇ.ᛶᛱᛳᛸ;
        try {
            field.setAccessible(true);
            Object obj2 = field.get(null);
            if (obj2 == null) {
                obj = null;
            } else {
                byte b = 0;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((method == null || (parameterTypes2 = method.getParameterTypes()) == null || (cls3 = (Class) ᲁᲇᲁᲈ.ᛸᛲᛱᲀ(parameterTypes2)) == null) ? null : cls3.getName(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-840113327706112L))) {
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((method2 == null || (parameterTypes = method2.getParameterTypes()) == null || (cls2 = (Class) ᲁᲇᲁᲈ.ᛸᛲᛱᲀ(parameterTypes)) == null) ? null : cls2.getName(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-840371025743872L))) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    Class<?>[] parameterTypes3 = method.getParameterTypes();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-840628723781632L);
                    cls = (Class) ᲁᲇᲁᲈ.ᲈᛴᛸᲀ(parameterTypes3);
                } else {
                    cls = Class.forName(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-840727508029440L), false, obj2.getClass().getClassLoader());
                }
                Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new ᲁᲇᲀᛲ(r9, b));
                if (!z) {
                    Collection collection = ᛴᛱᛲᛵ(obj2);
                    if (collection == null) {
                        obj = null;
                    } else {
                        synchronized (collection) {
                            if (!collection.contains(objNewProxyInstance)) {
                                collection.add(objNewProxyInstance);
                            }
                        }
                        obj = new ᲀᛸᛵ(obj2, objNewProxyInstance, collection);
                    }
                } else {
                    if (method == null) {
                        throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-840985206067200L).toString());
                    }
                    method.setAccessible(true);
                    method.invoke(obj2, objNewProxyInstance);
                    obj = new ᲀᛸᛵ(obj2, objNewProxyInstance, null);
                }
            }
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th2 != null) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841092580249600L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
        }
        return (ᲀᛸᛵ) (obj instanceof ᛴᲇᛴᛶ ? null : obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0054, code lost:
    
        if (r3.equals(yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837291534192640L)) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0064, code lost:
    
        if (r3.equals(yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837252879486976L)) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006f, code lost:
    
        return yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837467627851776L);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String ᛵᲇᛴᲇ(String str) {
        String str2 = ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(str, '.', ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837119735500800L));
        Locale locale = Locale.ROOT;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837124030468096L);
        String lowerCase = str2.toLowerCase(locale);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837145505304576L);
        switch (lowerCase.hashCode()) {
            case 97669:
                if (lowerCase.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837218519748608L))) {
                    return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837514872492032L);
                }
                return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837557822164992L);
            case 102340:
                if (lowerCase.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837235699617792L))) {
                    return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837377433538560L);
                }
                return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837557822164992L);
            case 111145:
                if (lowerCase.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837274354323456L))) {
                    return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837334483865600L);
                }
                return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837557822164992L);
            case 3198679:
                break;
            case 3198682:
                break;
            case 3645340:
                if (lowerCase.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837313009029120L))) {
                    return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837420383211520L);
                }
                return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837557822164992L);
            default:
                return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837557822164992L);
        }
    }

    public static String ᛶᛱᛳᛸ(Object obj, String str) {
        String string;
        Object obj2 = ᲇᛵᲀᛷ(obj, str);
        if (obj2 == null) {
            return null;
        }
        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838326621310976L);
        ᛶᛴᛵᲁ.getClass();
        Object obj3 = ᲇᛵᲀᛷ(obj2, str2);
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
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-846169231593472L) + e.getMessage();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
            return null;
        }
    }

    public static ᲇᲀᛶᛲ ᛶᛲᲈᲈ(String str, String str2, boolean z) {
        String string;
        StringBuilder sb;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835990159101952L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836003044003840L);
        Method method = ᲈᛵᛵᲇ.ᛸᛳᛶᲁ;
        if (method == null) {
            return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836045993676800L));
        }
        File file = new File(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString());
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) || !file.isFile()) {
            return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836170547728384L));
        }
        try {
            Class cls = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836230677270528L), null, 3);
            if (cls == null) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836458310537216L));
            }
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            cls.getField(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836591454523392L)).set(objNewInstance, file.getAbsolutePath());
            cls.getField(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836612929359872L)).set(objNewInstance, file.getAbsolutePath());
            String name = file.getName();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836668763934720L);
            String str3 = ᛵᲇᛴᲇ(name);
            cls.getField(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836724598509568L)).set(objNewInstance, str3);
            if (str3.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836746073346048L))) {
                cls.getField(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836789023019008L)).setBoolean(objNewInstance, true);
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            if (options.outWidth > 0 && options.outHeight > 0) {
                cls.getField(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836814792822784L)).setInt(objNewInstance, options.outWidth);
                cls.getField(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836840562626560L)).setInt(objNewInstance, options.outHeight);
            }
            if (z) {
                Long l = ᲇᛱᛴᛱ.ᛶᛵ(10, ᲁᛱᲇᛳ());
                Long l2 = ᲇᛱᛴᛱ.ᛶᛵ(10, str);
                if (l == null || l2 == null || l.longValue() == 0) {
                    return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836870627397632L));
                }
                if (l.longValue() < l2.longValue()) {
                    sb = new StringBuilder();
                    sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836935051907072L));
                    sb.append(l);
                    sb.append(':');
                    sb.append(l2);
                } else {
                    sb = new StringBuilder();
                    sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836956526743552L));
                    sb.append(l2);
                    sb.append(':');
                    sb.append(l);
                }
                string = sb.toString();
            } else {
                string = str;
            }
            method.setAccessible(true);
            method.invoke(null, string, Collections.singletonList(objNewInstance), Boolean.FALSE, Long.valueOf(System.currentTimeMillis()), null, null, null);
            return new ᲇᲀᛶᛲ(Boolean.TRUE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836978001580032L));
        } catch (Throwable th) {
            Throwable th2 = th;
            Throwable cause = th2.getCause();
            if (cause != null) {
                th2 = cause;
            }
            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-836999476416512L) + str + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837055310991360L) + str2;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, th2);
            return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837089670729728L) + th2.getMessage());
        }
    }

    public static ArrayList ᛶᛴᛵᲁ(Class cls) {
        ArrayList arrayList = new ArrayList();
        while (cls != null && !cls.equals(Object.class)) {
            Field[] declaredFields = cls.getDeclaredFields();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-842982365859840L);
            ᲁᛱᛶᛶ.ᛶᛱᛸᛲ(arrayList, declaredFields);
            cls = cls.getSuperclass();
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0040  */
    /* JADX WARN: Code duplicated, block: B:7:0x003b  */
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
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
                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852929510117376L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
            }
        } else {
            obj2 = null;
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            str2 = (String) obj2;
        }
        return str2 == null ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853002524561408L) : str2;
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
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-839125485228032L) + z;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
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
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) || str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841350278287360L))) {
                return null;
            }
            String hexString = ᲈᛴᛱᲇ(obj);
            if (hexString == null) {
                hexString = Integer.toHexString(str2.hashCode());
            }
            String str3 = hexString;
            Object obj2 = ᲇᛵᲀᛷ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841363163189248L));
            String string = obj2 != null ? obj2.toString() : null;
            if (string == null) {
                string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841414702796800L);
            }
            String str4 = string;
            String str5 = (String) ᲇᛸᛴᲇ.ᛳᲁᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841418997764096L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841461947437056L)}), new ᛸᛵᛳᛲ(obj, (byte) 4)), new ᛳᲇᲇᲀ((byte) 25)));
            if (str5 == null) {
                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841509192077312L);
            }
            return new ᛳᛵᛳ(str3, str4, str5, str2, !str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841513487044608L)) ? str : null);
        } catch (Throwable th) {
            String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841522076979200L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str6, th);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [yyds.ᛶᛳᛲᲇ] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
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
            ᛶᲀᲁᛲ.ᲇᛸᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-846963800543232L));
            return null;
        }
        Method method = ᲈᛵᛵᲇ.ᛷᲇᛲᛷ;
        if (method == null) {
            ᛶᲀᲁᛲ.ᲇᛸᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-847006750216192L));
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
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-847157074071552L) + ((List) arrayList).size();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (str2.length() != 0) {
                int length = str2.length();
                int i = 0;
                while (i < length) {
                    int i2 = i + 2000;
                    if (i2 > length) {
                        i2 = length;
                    }
                    String strSubstring = str2.substring(i, i2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i = i2;
                }
            }
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(arrayList);
        if (th2 != null) {
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-847230088515584L) + th2.getMessage();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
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
            String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-844395410100224L).concat(th2.getClass().getSimpleName());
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
        if (obj == null) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-844434064805888L);
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str, -940568317792256L) != 0) {
                int length2 = str.length();
                int i4 = 0;
                while (i4 < length2) {
                    int i5 = i4 + 2000;
                    if (i5 > length2) {
                        i5 = length2;
                    }
                    String strSubstring2 = str.substring(i4, i5);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                    i4 = i5;
                }
            }
        } else {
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
                    String strConcat2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-844571503759360L).concat(th4.getClass().getSimpleName());
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (strConcat2.length() != 0) {
                        int length3 = strConcat2.length();
                        while (i < length3) {
                            int i6 = i + 2000;
                            if (i6 > length3) {
                                i6 = length3;
                            }
                            String strSubstring3 = strConcat2.substring(i, i6);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                            i = i6;
                        }
                    }
                }
                Boolean bool = Boolean.FALSE;
                if (obj2 instanceof ᛴᲇᛴᛶ) {
                    obj2 = bool;
                }
                return ((Boolean) obj2).booleanValue();
            }
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-844507079249920L);
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str2, -940568317792256L) != 0) {
                int length4 = str2.length();
                int i7 = 0;
                while (i7 < length4) {
                    int i8 = i7 + 2000;
                    if (i8 > length4) {
                        i8 = length4;
                    }
                    String strSubstring4 = str2.substring(i7, i8);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                    i7 = i8;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01da  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ff  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r2v0, types: [yyds.ᛴᲇᛴᛶ] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList] */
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
            ᛱᛳᛳᛵ r3 = (ᛱᛳᛳᛵ) ᛶᲀᲇᛶ.ᛲᛴᲁᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-764779601334272L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-764882680549376L), true);
            if (r3 == null) {
                return r1;
            }
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ClassLoader classLoader = ᛴᲁᲀᛱ.ᲁᛱᲇᛳ();
            ᛶᛴᛲᲀ r4 = ᲇᲀᲀᛲ.ᛶᛴᛵᲁ;
            Class cls = ᲇᲀᲀᛲ.ᛶᛴᛵᲁ(classLoader, r3.ᛶᛴᛵᲁ);
            List list = ᛶᲀᲇᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-764921335255040L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-765045889306624L), true);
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
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832803293368320L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th);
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
                    String strName = r9.name();
                    Locale locale = Locale.ROOT;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832708804087808L);
                    String lowerCase = strName.toLowerCase(locale);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832730278924288L);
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
                        String str2 = (String) obj;
                        if (str2 != null) {
                            arrayList4.add(str2);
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
                        String str3 = (String) next;
                        for (int i = 0; i < str3.length(); i++) {
                            char cCharAt = str3.charAt(i);
                            if ((13312 <= cCharAt && cCharAt < 19904) || ((19968 <= cCharAt && cCharAt < 40960) || (63744 <= cCharAt && cCharAt < 64256))) {
                                break;
                            }
                        }
                    }
                    String str4 = (String) next;
                    if (str4 == null) {
                        Iterator it5 = arrayList6.iterator();
                        do {
                            if (!it5.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it5.next();
                        } while (ᲇᛱᛴᛱ.ᛷᲀᛴᛱ((String) next2, lowerCase));
                        str4 = (String) next2;
                        if (str4 == null) {
                            str4 = lowerCase;
                        }
                    }
                    r8 = new ᛵᲈᛲᲀ(lowerCase, str4);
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
                String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832803293368320L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, th);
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

    /* JADX WARN: Code duplicated, block: B:10:0x0055  */
    /* JADX WARN: Code duplicated, block: B:127:0x0193 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:59:0x015b  */
    /* JADX WARN: Code duplicated, block: B:65:0x017a  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b7 A[Catch: Exception -> 0x01c9, TryCatch #2 {Exception -> 0x01c9, blocks: (B:68:0x0193, B:70:0x01b7, B:72:0x01c1, B:75:0x01c6), top: B:127:0x0193 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0050  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:94:0x0248  */
    /* JADX WARN: Code duplicated, block: B:97:0x024d  */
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
        String str3;
        Object[] objArr;
        String str4;
        ᛴᛳᲁᛳ r0;
        Object obj4;
        Object obj5;
        Object obj6;
        ᛳᛵᛵᛵ r1 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850219385753600L);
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
                r13.ᲈᛵᲇᛶ = str5;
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
                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850309580066816L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str6, e);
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
            String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850382594510848L);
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
                        r6.ᲈᛵᲇᛶ = str7;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r6.ᛶᛴᛵᲁ());
                        obj6 = r4 != null ? r4.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0)) : null;
                        if (!(obj6 instanceof Long)) {
                            obj6 = null;
                        }
                        l = (Long) obj6;
                    } catch (Exception e2) {
                        e = e2;
                        String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850412659281920L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str8, e);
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
                    String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850494263660544L);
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
                                r9.ᲈᛵᲇᛶ = str9;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                                ᛴᛳᲁᛳ r10 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r9.ᛶᛴᛵᲁ());
                                obj5 = r10 != null ? r10.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0)) : null;
                                if (!(obj5 instanceof String)) {
                                    obj5 = null;
                                }
                                str2 = (String) obj5;
                            } catch (Exception e4) {
                                e = e4;
                                String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850537213333504L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str10, e);
                                str2 = null;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            j2 = j4;
                        }
                        if (str2 == null) {
                            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850610227777536L);
                        }
                        String str11 = str2;
                        ᛳᛵᛵᛵ r11 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850614522744832L);
                        objArr = new Object[0];
                        if (obj7 != null) {
                            try {
                                int i4 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r14 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj7);
                                ((ᛷᛵᲁᛶ) r14.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r16 = r14.ᛳᲈᲁᛲ();
                                r16.ᛸᛲᛵᲁ();
                                r16.ᲈᛵᲇᛶ = str3;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                                r0 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r16.ᛶᛴᛵᲁ());
                                if (r0 != null) {
                                    obj4 = r0.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                                } else {
                                    obj4 = null;
                                }
                            } catch (Exception e6) {
                                String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850653177450496L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str12, e6);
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
                            str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850726191894528L);
                        }
                        r7 = new ᲁᲈᛵᲀ(strValueOf, str11, str4);
                    } else {
                        j2 = j4;
                    }
                    if (!(obj5 instanceof String)) {
                        obj5 = null;
                    }
                    str2 = (String) obj5;
                    if (str2 == null) {
                        str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850610227777536L);
                    }
                    String str13 = str2;
                    ᛳᛵᛵᛵ r17 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850614522744832L);
                    objArr = new Object[0];
                    if (obj7 != null) {
                        int i5 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r18 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj7);
                        ((ᛷᛵᲁᛶ) r18.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r19 = r18.ᛳᲈᲁᛲ();
                        r19.ᛸᛲᛵᲁ();
                        r19.ᲈᛵᲇᛶ = str3;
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
                    str4 = (String) obj4;
                    if (str4 == null) {
                        str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850726191894528L);
                    }
                    r7 = new ᲁᲈᛵᲀ(strValueOf, str13, str4);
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
        String str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850730486861824L);
        Object[] objArr5 = new Object[0];
        if (obj != null) {
            try {
                int i6 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r21 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r21.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r22 = r21.ᛳᲈᲁᛲ();
                r22.ᛸᛲᛵᲁ();
                r22.ᲈᛵᲇᛶ = str14;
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
                String str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850786321436672L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j6);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str15, e7);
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
            String str16 = (String) obj8;
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str16, str) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str16, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850859335880704L)) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str16, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850867925815296L))) {
                arrayList3.add(obj8);
            }
        }
        ArrayList arrayList4 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(new ᲁᲈᛵᲀ((String) it2.next(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850880810717184L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850885105684480L)));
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
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-847294513025024L) + th2.getMessage();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0066  */
    public static String ᲁᛱᲇᛳ() {
        String str;
        Object obj = null;
        Class cls = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832322257031168L), null, 3);
        if (cls != null) {
            int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛱᛱᛷᛲ r0 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(cls).ᛳᲈᲁᛲ();
            r0.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832549890297856L);
            ᛴᛳᲁᛳ r1 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r0.ᛶᛴᛵᲁ());
            if (r1 != null) {
                obj = r1.ᛵᛸᛵᛴ(new Object[0]);
            }
        }
        if (obj != null) {
            int i2 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛱᛱᛷᛲ r2 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj).ᛳᲈᲁᛲ();
            r2.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832601429905408L);
            ᛴᛳᲁᛳ r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r2.ᛶᛴᛵᲁ());
            if (r3 == null || (str = (String) r3.ᲁᛱᲀᲈ(new Object[0])) == null) {
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832657264480256L);
            }
        } else {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832657264480256L);
        }
        if (!str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832665854414848L))) {
            try {
                ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().putString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832674444349440L), str);
            } catch (Throwable unused) {
            }
        }
        return str;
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
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841247199072256L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0068  */
    public static String ᲁᛵᛵᛶ(Object obj) {
        Object obj2;
        ᛳᛵᛵᛵ r0 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853006819528704L);
        Object[] objArr = new Object[0];
        Object obj3 = null;
        if (obj != null) {
            try {
                int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r4 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r4.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r5 = r4.ᛳᲈᲁᛲ();
                r5.ᛸᛲᛵᲁ();
                r5.ᲈᛵᲇᛶ = str;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                ᛴᛳᲁᛳ r1 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r5.ᛶᛴᛵᲁ());
                if (r1 != null) {
                    obj2 = r1.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                } else {
                    obj2 = null;
                }
            } catch (Exception e) {
                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853079833972736L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, e);
            }
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            obj2 = null;
        }
        ᛴᲁᲀᛱ r2 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853152848416768L);
        r2.getClass();
        ᲈᛶᛴᲁ r7 = ᲇᛸᛴᲇ.ᛴᛸᲁᛷ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(new Object[]{obj2, ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, str3), ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853208682991616L))}));
        ᛳᲇᲇᲀ r3 = new ᛳᲇᲇᲀ((byte) 19);
        ᛵᛱᲇᲇ r6 = new ᛵᛱᲇᲇ(r7);
        while (r6.hasNext()) {
            Object obj4 = r3.ᲁᲈᲁᛶ(r6.next());
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj4)) {
                obj3 = obj4;
                break;
            }
        }
        String str4 = (String) obj3;
        return str4 == null ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853268812533760L) : str4;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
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
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-843536416641024L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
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
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-843618021019648L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, th4);
        }
        if (objInvoke2 instanceof ᛴᲇᛴᛶ) {
            return null;
        }
        return objInvoke2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a2 A[Catch: Exception -> 0x02b5, TryCatch #6 {Exception -> 0x02b5, blocks: (B:99:0x027e, B:101:0x02a2, B:103:0x02ac, B:106:0x02b1), top: B:255:0x027e }] */
    /* JADX WARN: Code duplicated, block: B:102:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:123:0x0341  */
    /* JADX WARN: Code duplicated, block: B:162:0x0421  */
    /* JADX WARN: Code duplicated, block: B:169:0x0446  */
    /* JADX WARN: Code duplicated, block: B:172:0x0457  */
    /* JADX WARN: Code duplicated, block: B:174:0x0467  */
    /* JADX WARN: Code duplicated, block: B:211:0x0530 A[Catch: all -> 0x05a6, PHI: r14
  0x0530: PHI (r14v4 java.lang.Object) = (r14v3 java.lang.Object), (r14v11 java.lang.Object) binds: [B:194:0x04e5, B:209:0x052c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x05a6, blocks: (B:183:0x0490, B:185:0x0496, B:187:0x049a, B:188:0x04a7, B:190:0x04ad, B:192:0x04bc, B:193:0x04c5, B:200:0x0502, B:202:0x0508, B:203:0x051f, B:207:0x0526, B:213:0x0537, B:199:0x04fc, B:211:0x0530, B:215:0x053e, B:217:0x054e, B:219:0x0589, B:221:0x0590, B:224:0x0595, B:196:0x04ec), top: B:245:0x0490, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x0218 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:255:0x027e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x003b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x047a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00fe A[Catch: Exception -> 0x0116, TryCatch #5 {Exception -> 0x0116, blocks: (B:33:0x00e0, B:35:0x00fe, B:40:0x010e, B:43:0x0113), top: B:253:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x010b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0112  */
    /* JADX WARN: Code duplicated, block: B:49:0x0137 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x0139  */
    /* JADX WARN: Code duplicated, block: B:54:0x016c A[Catch: Exception -> 0x017e, TryCatch #8 {Exception -> 0x017e, blocks: (B:52:0x0148, B:54:0x016c, B:56:0x0176, B:59:0x017b), top: B:259:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0175  */
    /* JADX WARN: Code duplicated, block: B:58:0x017a  */
    /* JADX WARN: Code duplicated, block: B:65:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d4 A[Catch: Exception -> 0x01e6, TryCatch #10 {Exception -> 0x01e6, blocks: (B:68:0x01b0, B:70:0x01d4, B:72:0x01de, B:75:0x01e3), top: B:263:0x01b0 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x0207 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0209  */
    /* JADX WARN: Code duplicated, block: B:86:0x023c A[Catch: Exception -> 0x024e, TryCatch #0 {Exception -> 0x024e, blocks: (B:84:0x0218, B:86:0x023c, B:88:0x0246, B:91:0x024b), top: B:243:0x0218 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0245  */
    /* JADX WARN: Code duplicated, block: B:90:0x024a  */
    /* JADX WARN: Code duplicated, block: B:97:0x026f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v34 */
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
        String str4;
        Object[] objArr2;
        Boolean bool4;
        ᛴᛳᲁᛳ r2;
        Object obj3;
        String str5;
        Object[] objArr3;
        String str6;
        ᛴᛳᲁᛳ r3;
        Object obj4;
        String str7;
        Object[] objArr4;
        Boolean bool5;
        ᛴᛳᲁᛳ r4;
        Object obj5;
        String str8;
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
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-846310965514240L);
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
            String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851258767839232L);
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
                        r10.ᲈᛵᲇᛶ = str9;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r11 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r10.ᛶᛴᛵᲁ());
                        obj8 = r11 != null ? r11.ᛶᲈᛸ(Arrays.copyOf(objArr6, 0)) : null;
                        if (!(obj8 instanceof Boolean)) {
                            obj8 = null;
                        }
                        bool2 = (Boolean) obj8;
                    } catch (Exception e) {
                        e = e;
                        String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851314602414080L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str10, e);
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
                            String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851439156465664L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str11, e);
                            bool3 = null;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        j5 = -940804540993536L;
                    }
                    z2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool3, Boolean.TRUE);
                    if (z || z2) {
                        ᛳᛵᛵᛵ r16 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851512170909696L);
                        objArr2 = new Object[0];
                        if (next != null) {
                            try {
                                int i4 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r17 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r17.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r18 = r17.ᛳᲈᲁᛲ();
                                r18.ᛸᛲᛵᲁ();
                                r18.ᲈᛵᲇᛶ = str4;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r18.ᛶᛴᛵᲁ());
                                if (r2 != null) {
                                    obj3 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                                } else {
                                    obj3 = null;
                                }
                            } catch (Exception e5) {
                                String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851555120582656L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str12, e5);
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
                                str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851628135026688L);
                                objArr5 = new Object[0];
                                if (next != null) {
                                    try {
                                        int i5 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r20 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r20.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r21 = r20.ᛳᲈᲁᛲ();
                                        r21.ᛸᛲᛵᲁ();
                                        r21.ᲈᛵᲇᛶ = str8;
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r21.ᛶᛴᛵᲁ());
                                        if (r5 != null) {
                                            obj6 = r5.ᛶᲈᛸ(Arrays.copyOf(objArr5, 0));
                                        } else {
                                            obj6 = null;
                                        }
                                    } catch (Exception e6) {
                                        String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851679674634240L);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str13, e6);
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
                                        str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                                        objArr4 = new Object[0];
                                        if (next != null) {
                                            try {
                                                int i6 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                                ᛷᛲᛴᛵ r23 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                                ((ᛷᛵᲁᛶ) r23.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                                ᛱᛱᛷᛲ r24 = r23.ᛳᲈᲁᛲ();
                                                r24.ᛸᛲᛵᲁ();
                                                r24.ᲈᛵᲇᛶ = str7;
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                                r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r24.ᛶᛴᛵᲁ());
                                                if (r4 != null) {
                                                    obj5 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                                                } else {
                                                    obj5 = null;
                                                }
                                            } catch (Exception e7) {
                                                String str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851791343783936L);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str14, e7);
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
                                            str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                            objArr3 = new Object[0];
                                            if (next != null) {
                                                try {
                                                    int i7 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                                    ᛷᛲᛴᛵ r26 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                                    ((ᛷᛵᲁᛶ) r26.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                                    ᛱᛱᛷᛲ r27 = r26.ᛳᲈᲁᛲ();
                                                    r27.ᛸᛲᛵᲁ();
                                                    r27.ᲈᛵᲇᛶ = str5;
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                                    r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r27.ᛶᛴᛵᲁ());
                                                    if (r3 != null) {
                                                        obj4 = r3.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                                                    } else {
                                                        obj4 = null;
                                                    }
                                                } catch (Exception e8) {
                                                    String str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851941667639296L);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str15, e8);
                                                    str6 = null;
                                                }
                                            } else {
                                                obj4 = null;
                                            }
                                            if (!(obj4 instanceof String)) {
                                                obj4 = null;
                                            }
                                            str6 = (String) obj4;
                                            if (str6 == null) {
                                                str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                            }
                                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                                        }
                                    } else {
                                        ᛳᛵᛵᛵ r28 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                        str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                        objArr3 = new Object[0];
                                        if (next != null) {
                                            int i8 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                            ᛷᛲᛴᛵ r29 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                            ((ᛷᛵᲁᛶ) r29.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                            ᛱᛱᛷᛲ r210 = r29.ᛳᲈᲁᛲ();
                                            r210.ᛸᛲᛵᲁ();
                                            r210.ᲈᛵᲇᛶ = str5;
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
                                        str6 = (String) obj4;
                                        if (str6 == null) {
                                            str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                        }
                                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                                    }
                                }
                            } else if (z2) {
                                ᛳᛵᛵᛵ r211 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                                objArr4 = new Object[0];
                                if (next != null) {
                                    int i9 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r212 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r212.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r213 = r212.ᛳᲈᲁᛲ();
                                    r213.ᛸᛲᛵᲁ();
                                    r213.ᲈᛵᲇᛶ = str7;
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
                                    str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i10 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r215 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r215.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r216 = r215.ᛳᲈᲁᛲ();
                                        r216.ᛸᛲᛵᲁ();
                                        r216.ᲈᛵᲇᛶ = str5;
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
                                    str6 = (String) obj4;
                                    if (str6 == null) {
                                        str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                                }
                            } else {
                                ᛳᛵᛵᛵ r217 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i11 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r218 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r218.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r219 = r218.ᛳᲈᲁᛲ();
                                    r219.ᛸᛲᛵᲁ();
                                    r219.ᲈᛵᲇᛶ = str5;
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
                                str6 = (String) obj4;
                                if (str6 == null) {
                                    str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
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
                    str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851512170909696L);
                    objArr2 = new Object[0];
                    if (next != null) {
                        int i12 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                        ((ᛷᛵᲁᛶ) r111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r112 = r111.ᛳᲈᲁᛲ();
                        r112.ᛸᛲᛵᲁ();
                        r112.ᲈᛵᲇᛶ = str4;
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
                            str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851628135026688L);
                            objArr5 = new Object[0];
                            if (next != null) {
                                int i13 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r220 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r220.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r221 = r220.ᛳᲈᲁᛲ();
                                r221.ᛸᛲᛵᲁ();
                                r221.ᲈᛵᲇᛶ = str8;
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
                                    str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                                    objArr4 = new Object[0];
                                    if (next != null) {
                                        int i14 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r2111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r2111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r2112 = r2111.ᛳᲈᲁᛲ();
                                        r2112.ᛸᛲᛵᲁ();
                                        r2112.ᲈᛵᲇᛶ = str7;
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
                                        str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                        objArr3 = new Object[0];
                                        if (next != null) {
                                            int i15 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                            ᛷᛲᛴᛵ r2114 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                            ((ᛷᛵᲁᛶ) r2114.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                            ᛱᛱᛷᛲ r2115 = r2114.ᛳᲈᲁᛲ();
                                            r2115.ᛸᛲᛵᲁ();
                                            r2115.ᲈᛵᲇᛶ = str5;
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
                                        str6 = (String) obj4;
                                        if (str6 == null) {
                                            str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                        }
                                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                                    }
                                } else {
                                    ᛳᛵᛵᛵ r2116 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i16 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r2117 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r2117.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r2118 = r2117.ᛳᲈᲁᛲ();
                                        r2118.ᛸᛲᛵᲁ();
                                        r2118.ᲈᛵᲇᛶ = str5;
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
                                    str6 = (String) obj4;
                                    if (str6 == null) {
                                        str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                                }
                            }
                        } else if (z2) {
                            ᛳᛵᛵᛵ r2119 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                            objArr4 = new Object[0];
                            if (next != null) {
                                int i17 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r21110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r21110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r21111 = r21110.ᛳᲈᲁᛲ();
                                r21111.ᛸᛲᛵᲁ();
                                r21111.ᲈᛵᲇᛶ = str7;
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
                                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i18 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r21113 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r21113.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r21114 = r21113.ᛳᲈᲁᛲ();
                                    r21114.ᛸᛲᛵᲁ();
                                    r21114.ᲈᛵᲇᛶ = str5;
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
                                str6 = (String) obj4;
                                if (str6 == null) {
                                    str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                            }
                        } else {
                            ᛳᛵᛵᛵ r21115 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                            objArr3 = new Object[0];
                            if (next != null) {
                                int i19 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r21116 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r21116.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r21117 = r21116.ᛳᲈᲁᛲ();
                                r21117.ᛸᛲᛵᲁ();
                                r21117.ᲈᛵᲇᛶ = str5;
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
                            str6 = (String) obj4;
                            if (str6 == null) {
                                str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                            }
                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                        }
                    }
                } else {
                    ᛳᛵᛵᛵ r114 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851512170909696L);
                    objArr2 = new Object[0];
                    if (next != null) {
                        int i110 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                        ((ᛷᛵᲁᛶ) r115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r116 = r115.ᛳᲈᲁᛲ();
                        r116.ᛸᛲᛵᲁ();
                        r116.ᲈᛵᲇᛶ = str4;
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
                            str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851628135026688L);
                            objArr5 = new Object[0];
                            if (next != null) {
                                int i111 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r222 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r222.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r223 = r222.ᛳᲈᲁᛲ();
                                r223.ᛸᛲᛵᲁ();
                                r223.ᲈᛵᲇᛶ = str8;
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
                                    str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                                    objArr4 = new Object[0];
                                    if (next != null) {
                                        int i112 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r21119 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r21119.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r211110 = r21119.ᛳᲈᲁᛲ();
                                        r211110.ᛸᛲᛵᲁ();
                                        r211110.ᲈᛵᲇᛶ = str7;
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
                                        str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                        objArr3 = new Object[0];
                                        if (next != null) {
                                            int i113 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                            ᛷᛲᛴᛵ r211112 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                            ((ᛷᛵᲁᛶ) r211112.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                            ᛱᛱᛷᛲ r211113 = r211112.ᛳᲈᲁᛲ();
                                            r211113.ᛸᛲᛵᲁ();
                                            r211113.ᲈᛵᲇᛶ = str5;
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
                                        str6 = (String) obj4;
                                        if (str6 == null) {
                                            str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                        }
                                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                                    }
                                } else {
                                    ᛳᛵᛵᛵ r211114 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i114 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r211115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r211115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r211116 = r211115.ᛳᲈᲁᛲ();
                                        r211116.ᛸᛲᛵᲁ();
                                        r211116.ᲈᛵᲇᛶ = str5;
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
                                    str6 = (String) obj4;
                                    if (str6 == null) {
                                        str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                                }
                            }
                        } else if (z2) {
                            ᛳᛵᛵᛵ r211117 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                            objArr4 = new Object[0];
                            if (next != null) {
                                int i115 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r211118 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r211118.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r211119 = r211118.ᛳᲈᲁᛲ();
                                r211119.ᛸᛲᛵᲁ();
                                r211119.ᲈᛵᲇᛶ = str7;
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
                                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i116 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r2111111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r2111111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r2111112 = r2111111.ᛳᲈᲁᛲ();
                                    r2111112.ᛸᛲᛵᲁ();
                                    r2111112.ᲈᛵᲇᛶ = str5;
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
                                str6 = (String) obj4;
                                if (str6 == null) {
                                    str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                            }
                        } else {
                            ᛳᛵᛵᛵ r2111113 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                            objArr3 = new Object[0];
                            if (next != null) {
                                int i117 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r2111114 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r2111114.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r2111115 = r2111114.ᛳᲈᲁᛲ();
                                r2111115.ᛸᛲᛵᲁ();
                                r2111115.ᲈᛵᲇᛶ = str5;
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
                            str6 = (String) obj4;
                            if (str6 == null) {
                                str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                            }
                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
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
                    str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851512170909696L);
                    objArr2 = new Object[0];
                    if (next != null) {
                        int i118 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r1111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                        ((ᛷᛵᲁᛶ) r1111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r1112 = r1111.ᛳᲈᲁᛲ();
                        r1112.ᛸᛲᛵᲁ();
                        r1112.ᲈᛵᲇᛶ = str4;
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
                            str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851628135026688L);
                            objArr5 = new Object[0];
                            if (next != null) {
                                int i119 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r224 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r224.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r225 = r224.ᛳᲈᲁᛲ();
                                r225.ᛸᛲᛵᲁ();
                                r225.ᲈᛵᲇᛶ = str8;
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
                                    str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                                    objArr4 = new Object[0];
                                    if (next != null) {
                                        int i1110 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r2111117 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r2111117.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r2111118 = r2111117.ᛳᲈᲁᛲ();
                                        r2111118.ᛸᛲᛵᲁ();
                                        r2111118.ᲈᛵᲇᛶ = str7;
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
                                        str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                        objArr3 = new Object[0];
                                        if (next != null) {
                                            int i1111 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                            ᛷᛲᛴᛵ r21111110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                            ((ᛷᛵᲁᛶ) r21111110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                            ᛱᛱᛷᛲ r21111111 = r21111110.ᛳᲈᲁᛲ();
                                            r21111111.ᛸᛲᛵᲁ();
                                            r21111111.ᲈᛵᲇᛶ = str5;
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
                                        str6 = (String) obj4;
                                        if (str6 == null) {
                                            str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                        }
                                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                                    }
                                } else {
                                    ᛳᛵᛵᛵ r21111112 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i1112 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r21111113 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r21111113.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r21111114 = r21111113.ᛳᲈᲁᛲ();
                                        r21111114.ᛸᛲᛵᲁ();
                                        r21111114.ᲈᛵᲇᛶ = str5;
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
                                    str6 = (String) obj4;
                                    if (str6 == null) {
                                        str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                                }
                            }
                        } else if (z2) {
                            ᛳᛵᛵᛵ r21111115 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                            objArr4 = new Object[0];
                            if (next != null) {
                                int i1113 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r21111116 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r21111116.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r21111117 = r21111116.ᛳᲈᲁᛲ();
                                r21111117.ᛸᛲᛵᲁ();
                                r21111117.ᲈᛵᲇᛶ = str7;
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
                                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i1114 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r21111119 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r21111119.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r211111110 = r21111119.ᛳᲈᲁᛲ();
                                    r211111110.ᛸᛲᛵᲁ();
                                    r211111110.ᲈᛵᲇᛶ = str5;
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
                                str6 = (String) obj4;
                                if (str6 == null) {
                                    str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                            }
                        } else {
                            ᛳᛵᛵᛵ r211111111 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                            objArr3 = new Object[0];
                            if (next != null) {
                                int i1115 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r211111112 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r211111112.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r211111113 = r211111112.ᛳᲈᲁᛲ();
                                r211111113.ᛸᛲᛵᲁ();
                                r211111113.ᲈᛵᲇᛶ = str5;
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
                            str6 = (String) obj4;
                            if (str6 == null) {
                                str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                            }
                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                        }
                    }
                } else {
                    ᛳᛵᛵᛵ r1114 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851512170909696L);
                    objArr2 = new Object[0];
                    if (next != null) {
                        int i1116 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r1115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                        ((ᛷᛵᲁᛶ) r1115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r1116 = r1115.ᛳᲈᲁᛲ();
                        r1116.ᛸᛲᛵᲁ();
                        r1116.ᲈᛵᲇᛶ = str4;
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
                            str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851628135026688L);
                            objArr5 = new Object[0];
                            if (next != null) {
                                int i1117 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r226 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r226.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r227 = r226.ᛳᲈᲁᛲ();
                                r227.ᛸᛲᛵᲁ();
                                r227.ᲈᛵᲇᛶ = str8;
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
                                    str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                                    objArr4 = new Object[0];
                                    if (next != null) {
                                        int i1118 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r211111115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r211111115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r211111116 = r211111115.ᛳᲈᲁᛲ();
                                        r211111116.ᛸᛲᛵᲁ();
                                        r211111116.ᲈᛵᲇᛶ = str7;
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
                                        str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                        objArr3 = new Object[0];
                                        if (next != null) {
                                            int i1119 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                            ᛷᛲᛴᛵ r211111118 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                            ((ᛷᛵᲁᛶ) r211111118.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                            ᛱᛱᛷᛲ r211111119 = r211111118.ᛳᲈᲁᛲ();
                                            r211111119.ᛸᛲᛵᲁ();
                                            r211111119.ᲈᛵᲇᛶ = str5;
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
                                        str6 = (String) obj4;
                                        if (str6 == null) {
                                            str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                        }
                                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                                    }
                                } else {
                                    ᛳᛵᛵᛵ r2111111110 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                    str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i11110 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r2111111111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r2111111111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r2111111112 = r2111111111.ᛳᲈᲁᛲ();
                                        r2111111112.ᛸᛲᛵᲁ();
                                        r2111111112.ᲈᛵᲇᛶ = str5;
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
                                    str6 = (String) obj4;
                                    if (str6 == null) {
                                        str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                                }
                            }
                        } else if (z2) {
                            ᛳᛵᛵᛵ r2111111113 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                            objArr4 = new Object[0];
                            if (next != null) {
                                int i11111 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r2111111114 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r2111111114.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r2111111115 = r2111111114.ᛳᲈᲁᛲ();
                                r2111111115.ᛸᛲᛵᲁ();
                                r2111111115.ᲈᛵᲇᛶ = str7;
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
                                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i11112 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r2111111117 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r2111111117.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r2111111118 = r2111111117.ᛳᲈᲁᛲ();
                                    r2111111118.ᛸᛲᛵᲁ();
                                    r2111111118.ᲈᛵᲇᛶ = str5;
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
                                str6 = (String) obj4;
                                if (str6 == null) {
                                    str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                            }
                        } else {
                            ᛳᛵᛵᛵ r2111111119 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                            str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                            objArr3 = new Object[0];
                            if (next != null) {
                                int i11113 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r21111111110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r21111111110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r21111111111 = r21111111110.ᛳᲈᲁᛲ();
                                r21111111111.ᛸᛲᛵᲁ();
                                r21111111111.ᲈᛵᲇᛶ = str5;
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
                            str6 = (String) obj4;
                            if (str6 == null) {
                                str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                            }
                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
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
                str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851512170909696L);
                objArr2 = new Object[0];
                if (next != null) {
                    int i11114 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r1119 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                    ((ᛷᛵᲁᛶ) r1119.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r11110 = r1119.ᛳᲈᲁᛲ();
                    r11110.ᛸᛲᛵᲁ();
                    r11110.ᲈᛵᲇᛶ = str4;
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
                        str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851628135026688L);
                        objArr5 = new Object[0];
                        if (next != null) {
                            int i11115 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r228 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                            ((ᛷᛵᲁᛶ) r228.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r229 = r228.ᛳᲈᲁᛲ();
                            r229.ᛸᛲᛵᲁ();
                            r229.ᲈᛵᲇᛶ = str8;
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
                                str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                                objArr4 = new Object[0];
                                if (next != null) {
                                    int i11116 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r21111111113 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r21111111113.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r21111111114 = r21111111113.ᛳᲈᲁᛲ();
                                    r21111111114.ᛸᛲᛵᲁ();
                                    r21111111114.ᲈᛵᲇᛶ = str7;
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
                                    str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i11117 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r21111111116 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r21111111116.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r21111111117 = r21111111116.ᛳᲈᲁᛲ();
                                        r21111111117.ᛸᛲᛵᲁ();
                                        r21111111117.ᲈᛵᲇᛶ = str5;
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
                                    str6 = (String) obj4;
                                    if (str6 == null) {
                                        str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                                }
                            } else {
                                ᛳᛵᛵᛵ r21111111118 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i11118 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r21111111119 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r21111111119.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r211111111110 = r21111111119.ᛳᲈᲁᛲ();
                                    r211111111110.ᛸᛲᛵᲁ();
                                    r211111111110.ᲈᛵᲇᛶ = str5;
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
                                str6 = (String) obj4;
                                if (str6 == null) {
                                    str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                            }
                        }
                    } else if (z2) {
                        ᛳᛵᛵᛵ r211111111111 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                        objArr4 = new Object[0];
                        if (next != null) {
                            int i11119 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r211111111112 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                            ((ᛷᛵᲁᛶ) r211111111112.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r211111111113 = r211111111112.ᛳᲈᲁᛲ();
                            r211111111113.ᛸᛲᛵᲁ();
                            r211111111113.ᲈᛵᲇᛶ = str7;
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
                            str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                            objArr3 = new Object[0];
                            if (next != null) {
                                int i111110 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r211111111115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r211111111115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r211111111116 = r211111111115.ᛳᲈᲁᛲ();
                                r211111111116.ᛸᛲᛵᲁ();
                                r211111111116.ᲈᛵᲇᛶ = str5;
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
                            str6 = (String) obj4;
                            if (str6 == null) {
                                str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                            }
                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                        }
                    } else {
                        ᛳᛵᛵᛵ r211111111117 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                        objArr3 = new Object[0];
                        if (next != null) {
                            int i111111 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r211111111118 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                            ((ᛷᛵᲁᛶ) r211111111118.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r211111111119 = r211111111118.ᛳᲈᲁᛲ();
                            r211111111119.ᛸᛲᛵᲁ();
                            r211111111119.ᲈᛵᲇᛶ = str5;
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
                        str6 = (String) obj4;
                        if (str6 == null) {
                            str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                        }
                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                    }
                }
            } else {
                ᛳᛵᛵᛵ r11112 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851512170909696L);
                objArr2 = new Object[0];
                if (next != null) {
                    int i111112 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r11113 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                    ((ᛷᛵᲁᛶ) r11113.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r11114 = r11113.ᛳᲈᲁᛲ();
                    r11114.ᛸᛲᛵᲁ();
                    r11114.ᲈᛵᲇᛶ = str4;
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
                        str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851628135026688L);
                        objArr5 = new Object[0];
                        if (next != null) {
                            int i111113 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r2210 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                            ((ᛷᛵᲁᛶ) r2210.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r2211 = r2210.ᛳᲈᲁᛲ();
                            r2211.ᛸᛲᛵᲁ();
                            r2211.ᲈᛵᲇᛶ = str8;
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
                                str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                                objArr4 = new Object[0];
                                if (next != null) {
                                    int i111114 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r2111111111111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r2111111111111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r2111111111112 = r2111111111111.ᛳᲈᲁᛲ();
                                    r2111111111112.ᛸᛲᛵᲁ();
                                    r2111111111112.ᲈᛵᲇᛶ = str7;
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
                                    str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                    objArr3 = new Object[0];
                                    if (next != null) {
                                        int i111115 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        ᛷᛲᛴᛵ r2111111111114 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                        ((ᛷᛵᲁᛶ) r2111111111114.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                        ᛱᛱᛷᛲ r2111111111115 = r2111111111114.ᛳᲈᲁᛲ();
                                        r2111111111115.ᛸᛲᛵᲁ();
                                        r2111111111115.ᲈᛵᲇᛶ = str5;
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
                                    str6 = (String) obj4;
                                    if (str6 == null) {
                                        str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                    }
                                    i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                                }
                            } else {
                                ᛳᛵᛵᛵ r2111111111116 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                                objArr3 = new Object[0];
                                if (next != null) {
                                    int i111116 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r2111111111117 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                    ((ᛷᛵᲁᛶ) r2111111111117.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r2111111111118 = r2111111111117.ᛳᲈᲁᛲ();
                                    r2111111111118.ᛸᛲᛵᲁ();
                                    r2111111111118.ᲈᛵᲇᛶ = str5;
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
                                str6 = (String) obj4;
                                if (str6 == null) {
                                    str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                                }
                                i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                            }
                        }
                    } else if (z2) {
                        ᛳᛵᛵᛵ r2111111111119 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851752689078272L);
                        objArr4 = new Object[0];
                        if (next != null) {
                            int i111117 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r21111111111110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                            ((ᛷᛵᲁᛶ) r21111111111110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r21111111111111 = r21111111111110.ᛳᲈᲁᛲ();
                            r21111111111111.ᛸᛲᛵᲁ();
                            r21111111111111.ᲈᛵᲇᛶ = str7;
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
                            str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                            objArr3 = new Object[0];
                            if (next != null) {
                                int i111118 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r21111111111113 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                ((ᛷᛵᲁᛶ) r21111111111113.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r21111111111114 = r21111111111113.ᛳᲈᲁᛲ();
                                r21111111111114.ᛸᛲᛵᲁ();
                                r21111111111114.ᲈᛵᲇᛶ = str5;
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
                            str6 = (String) obj4;
                            if (str6 == null) {
                                str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                            }
                            i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
                        }
                    } else {
                        ᛳᛵᛵᛵ r21111111111115 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851864358227968L);
                        objArr3 = new Object[0];
                        if (next != null) {
                            int i111119 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r21111111111116 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                            ((ᛷᛵᲁᛶ) r21111111111116.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r21111111111117 = r21111111111116.ᛳᲈᲁᛲ();
                            r21111111111117.ᛸᛲᛵᲁ();
                            r21111111111117.ᲈᛵᲇᛶ = str5;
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
                        str6 = (String) obj4;
                        if (str6 == null) {
                            str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852014682083328L);
                        }
                        i = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) ? 1 : 0;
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
            String str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-846538598780928L);
            Object[] objArr7 = new Object[0];
            if (obj10 != null) {
                try {
                    int i21 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r122 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj10);
                    ((ᛷᛵᲁᛶ) r122.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r123 = r122.ᛳᲈᲁᛲ();
                    r123.ᛸᛲᛵᲁ();
                    r123.ᲈᛵᲇᛶ = str16;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                    ᛴᛳᲁᛳ r31 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r123.ᛶᛴᛵᲁ());
                    if (r31 != null) {
                        obj2 = r31.ᛶᲈᛸ(Arrays.copyOf(objArr7, 0));
                    } else {
                        obj2 = null;
                    }
                } catch (Exception e9) {
                    String str17 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-846615908192256L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str17, e9);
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
                str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-846688922636288L);
            }
            if (hashSet.add(str2)) {
                arrayList2.add(obj10);
            }
        }
        long j6 = -940568317792256L;
        long j7 = -940667102040064L;
        if (arrayList2.isEmpty()) {
            String str18 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-846693217603584L);
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str18, -940568317792256L) == 0) {
                return r6;
            }
            int length = str18.length();
            while (i < length) {
                int i22 = i + 2000;
                if (i22 > length) {
                    i22 = length;
                }
                String strSubstring = str18.substring(i, i22);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                i = i22;
            }
            return r6;
        }
        String str19 = ᲁᛱᲇᛳ();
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
            String str20 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-846834951524352L);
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
                        r125.ᲈᛵᲇᛶ = str20;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r33 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r125.ᛶᛴᛵᲁ());
                        obj = r33 != null ? r33.ᛶᲈᛸ(Arrays.copyOf(objArr8, 0)) : null;
                        if (!(obj instanceof Boolean)) {
                            obj = null;
                        }
                        bool = (Boolean) obj;
                    } catch (Exception e10) {
                        e = e10;
                        String str21 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-846890786099200L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str21, e);
                        bool = null;
                    }
                } catch (Exception e11) {
                    e = e11;
                    j3 = j;
                }
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.TRUE)) {
                    r7.getClass();
                    for (ᲁᲈᛵᲀ r34 : ᲀᲈᛳᲁ(next2, str19)) {
                        str = r34.ᛶᛴᛵᲁ;
                        String str22 = r34.ᲈᛵᲇᛶ;
                        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                            linkedHashSet.add(str);
                        }
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str22)) {
                            linkedHashMap.put(str, str22);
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
                    String str23 = r34.ᲈᛵᲇᛶ;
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
                        String str24 = ᲁᛱᲇᛳ();
                        ArrayList arrayList3 = new ArrayList();
                        for (String str25 : list2) {
                            String str26 = (String) linkedHashMap.get(str25);
                            if (str26 == null) {
                                str26 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850889400651776L);
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append(str24);
                            long j9 = j7;
                            sb.append(':');
                            sb.append(str25);
                            sb.append(':');
                            sb.append(str26);
                            String string = sb.toString();
                            Object obj12 = concurrentHashMap.get(string);
                            if (obj12 == null) {
                                try {
                                    objInvoke = method2.invoke(obj11, str25, str26, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850893695619072L), Boolean.FALSE);
                                } catch (Throwable th) {
                                    objInvoke = new ᛴᲇᛴᛶ(th);
                                }
                                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                                if (th2 != null) {
                                    String str27 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850949530193920L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j8);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str27, th2);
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
                                    r1 = new ᲇᲀᛶᛲ(str25, obj12);
                                }
                            } else {
                                r1 = new ᲇᲀᛶᛲ(str25, obj12);
                            }
                            if (r1 != null) {
                                arrayList3.add(r1);
                            }
                            j7 = j9;
                        }
                        long j10 = j7;
                        r0 = ᛲᲈᛴᛵ.ᲈᛴᛱᲇ(arrayList3);
                        if (r0.size() < list2.size()) {
                            String str28 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851005364768768L) + list2.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851095559081984L) + r0.size();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j10);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                            if (str28.length() != 0) {
                                int length2 = str28.length();
                                int i24 = 0;
                                while (i24 < length2) {
                                    int i25 = i24 + 2000;
                                    if (i25 > length2) {
                                        i25 = length2;
                                    }
                                    String strSubstring2 = str28.substring(i24, i25);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                    i24 = i25;
                                }
                            }
                        }
                        Throwable th3 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(r0);
                        if (th3 != null) {
                            String str29 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-851147098689536L) + th3.getMessage();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j8);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str29, th3);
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
            ᛱᛴᛱᛱ r37 = ᲈᛵᲇᛶ(obj13, str19, map, linkedHashMap);
            if (r37 != null) {
                arrayList4.add(r37);
            }
        }
        return arrayList4;
    }

    public static ᲇᲀᛶᛲ ᲇᛱᲈᛵ(String str, String str2, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835375978778624L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835388863680512L);
        try {
            Object obj = ᛵᛷᛶ();
            int i = 0;
            if (obj == null) {
                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835410338516992L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str3.length() != 0) {
                    int length = str3.length();
                    while (i < length) {
                        int i2 = i + 2000;
                        if (i2 > length) {
                            i2 = length;
                        }
                        String strSubstring = str3.substring(i, i2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i = i2;
                    }
                }
                return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835534892568576L));
            }
            Method method = z ? ᲈᛵᛵᲇ.ᲇᲈᛱᛵ : ᲈᛵᛵᲇ.ᛲᲀᛳᛶ;
            if (method != null) {
                method.invoke(obj, str, str2);
                return new ᲇᲀᛶᛲ(Boolean.TRUE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835839835246592L));
            }
            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835659446620160L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (str4.length() != 0) {
                int length2 = str4.length();
                while (i < length2) {
                    int i3 = i + 2000;
                    if (i3 > length2) {
                        i3 = length2;
                    }
                    String strSubstring2 = str4.substring(i, i3);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                    i = i3;
                }
            }
            return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835749640933376L));
        } catch (Exception e) {
            String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835861310083072L) + str + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835917144657920L) + str2;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, e);
            return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-835960094330880L) + e.getMessage());
        }
    }

    public static ᛱᛴᛱᛱ ᲇᛲᛲᛳ(Object obj) {
        String str;
        String str2;
        String str3 = ᛶᲈᛸ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849695399743488L));
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
            ᛴᲁᲀᛱ r1 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849725464514560L);
            r1.getClass();
            str3 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, str4);
            if (str3 == null) {
                str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849742644383744L);
            }
        }
        String str5 = str3;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5) || str5.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849746939351040L)) || str5.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849755529285632L))) {
            return null;
        }
        String str6 = ᛶᲈᛸ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849768414187520L));
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6)) {
            ᛴᲁᲀᛱ r2 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849811363860480L);
            r2.getClass();
            str6 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, str7);
            if (str6 == null) {
                str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849845723598848L);
            }
        }
        String str8 = str6;
        String str9 = ᛶᲈᛸ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849850018566144L));
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
            ᛴᲁᲀᛱ r3 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849910148108288L);
            r3.getClass();
            str9 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, str10);
            if (str9 == null) {
                str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849961687715840L);
            }
        }
        String str11 = str9;
        String str12 = ᛶᲈᛸ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849965982683136L));
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str12)) {
            ᛴᲁᲀᛱ r4 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850017522290688L);
            r4.getClass();
            str12 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, str13);
            if (str12 == null) {
                str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850056176996352L);
            }
        }
        String str14 = str12;
        String str15 = ᛶᲈᛸ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850060471963648L));
        ᛴᲁᲀᛱ r5 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
        String str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850124896473088L);
        r5.getClass();
        String str17 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj, str16);
        if (str17 == null) {
            str17 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850167846146048L);
        }
        String str18 = str17;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str15)) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str11)) {
                str2 = str11;
            } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str14)) {
                str2 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str18) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850172141113344L) : str18;
            } else {
                str2 = str14;
            }
            str = str2;
        } else {
            str = str15;
        }
        return new ᛱᛴᛱᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850210795819008L), 1, str, str5, str8, str18, str11, str14, str15, ᲁᛵᛵᛶ(obj), 0L, 0L, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-850215090786304L), false, false, false, ᛷᲇᲁᛴ.ᛲᛲᛸᲈ, 491520);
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
        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-843081150107648L);
        int i = 0;
        if (str.length() > 0) {
            StringBuilder sb = new StringBuilder();
            String strValueOf = String.valueOf(str.charAt(0));
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-843098329976832L);
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-843330258210816L);
            sb.append((Object) upperCase);
            String strSubstring = str.substring(1);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-843403272654848L);
            sb.append(strSubstring);
            str = sb.toString();
        }
        String strConcat = str2.concat(str);
        Method[] methods = obj.getClass().getMethods();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-843467697164288L);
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

    public static String ᲇᛸᛵᛶ(String str) {
        int i = ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853436316258304L), 0, false, 6);
        if (i < 0) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853457791094784L);
        }
        List list = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(Integer.valueOf(ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, '\"', i, 4)), Integer.valueOf(ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, '\\', i, 4)), Integer.valueOf(ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, ',', i, 4)), Integer.valueOf(ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, ']', i, 4)), Integer.valueOf(ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, '}', i, 4)));
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) obj).intValue() > i) {
                arrayList.add(obj);
            }
        }
        Integer num = (Integer) ᲈᛴᛱᛵ.ᛵᛵᛴ(arrayList);
        String strSubstring = str.substring(i, num != null ? num.intValue() : str.length());
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853462086062080L);
        return ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(strSubstring, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853526510571520L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853539395473408L));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:46:0x011d A[Catch: Exception -> 0x0136, TryCatch #3 {Exception -> 0x0136, blocks: (B:44:0x00ff, B:46:0x011d, B:51:0x012d, B:54:0x0132), top: B:68:0x00ff }] */
    /* JADX WARN: Code duplicated, block: B:49:0x012a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0131  */
    /* JADX WARN: Code duplicated, block: B:59:0x0150  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x004e  */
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
        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852066221690880L);
        Object[] objArr2 = new Object[0];
        Long l3 = null;
        if (obj != null) {
            try {
                int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r11 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r11.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r12 = r11.ᛳᲈᲁᛲ();
                r12.ᛸᛲᛵᲁ();
                r12.ᲈᛵᲇᛶ = str2;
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
                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852130646200320L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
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
        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852203660644352L);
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
                    r4.ᲈᛵᲇᛶ = str4;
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
                    String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852311034826752L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, e);
                    l2 = null;
                }
            } catch (Exception e3) {
                e = e3;
                j = -940804540993536L;
                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852311034826752L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str6, e);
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
                        String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852439883845632L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str7, e);
                    }
                } catch (Exception e5) {
                    e = e5;
                    j2 = -940770181255168L;
                    String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852439883845632L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str8, e);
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

    public static ᲀᲁᲀᲁ ᲇᲈᛱᛵ(ᛳᛵᛳ r16) {
        Object obj;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838588614316032L);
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
        ᲇᲀᛶᛲ r1 = ᛱᛸᛷᛸ(r0, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838622974054400L));
        ᲇᲀᛶᛲ r2 = ᛱᛸᛷᛸ(r0, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838665923727360L));
        String str = ᛲᲀᛳᛶ(r0, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838713168367616L));
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838738938171392L);
            ᛶᛴᛵᲁ.getClass();
            str = ᛲᲀᛳᛶ(r0, str2);
        }
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            str = r16.ᲇᛲᛲᛳ();
        }
        String str3 = str;
        String str4 = ᛲᲀᛳᛶ(r0, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838751823073280L));
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
            str4 = r16.ᛶᛴᛵᲁ();
        }
        return new ᲀᲁᲀᲁ(str3, str4, ᛳᲈᲁᛲ(r0, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838803362680832L)), ᛳᲈᲁᛲ(r0, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838829132484608L)), ᛲᲀᛳᛶ(r0, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838859197255680L)), ᛲᲀᛳᛶ(r0, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838876377124864L)), ᛲᲀᛳᛶ(r0, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838927916732416L)), (String) r1.ᛴᛱᛲᛵ, (List) r1.ᛲᛲᛸᲈ, (String) r2.ᛴᛱᛲᛵ, (List) r2.ᛲᛲᛸᲈ);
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
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852018977050624L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
        }
        Object obj3 = r0;
        if (!(obj2 instanceof ᛴᲇᛴᛶ)) {
            obj3 = obj2;
        }
        return (List) obj3;
    }

    public static String ᲈᛴᛱᲇ(Object obj) {
        String string;
        String string2;
        Object obj2 = ᲇᛵᲀᛷ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838343801180160L));
        if (obj2 != null && (string2 = obj2.toString()) != null) {
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string2) || string2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838369570983936L))) {
                string2 = null;
            }
            if (string2 != null) {
                return string2;
            }
        }
        Object obj3 = ᲇᛵᲀᛷ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838378160918528L));
        if (obj3 == null || (string = obj3.toString()) == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string) || string.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838391045820416L))) {
            string = null;
        }
        if (string == null) {
            Object obj4 = ᲇᛵᲀᛷ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838399635755008L));
            if (obj4 == null || (string = obj4.toString()) == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string) || string.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838451175362560L))) {
                string = null;
            }
            if (string == null) {
                Object obj5 = ᲇᛵᲀᛷ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838459765297152L));
                if (obj5 == null || (string = obj5.toString()) == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
                    string = null;
                }
                if (string == null) {
                    String str = (String) ᲇᛸᛴᲇ.ᛳᲁᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838476945166336L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838519894839296L)}), new ᛸᛵᛳᛲ(obj, (byte) 3)));
                    if (str == null) {
                        return null;
                    }
                    return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838567139479552L) + Integer.toHexString(str.hashCode());
                }
            }
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0290  */
    /* JADX WARN: Code duplicated, block: B:105:0x02c3 A[Catch: Exception -> 0x02d5, TryCatch #7 {Exception -> 0x02d5, blocks: (B:103:0x029f, B:105:0x02c3, B:107:0x02cd, B:110:0x02d2), top: B:300:0x029f }] */
    /* JADX WARN: Code duplicated, block: B:106:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:109:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:10:0x0053  */
    /* JADX WARN: Code duplicated, block: B:116:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:117:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:122:0x0332 A[Catch: Exception -> 0x0344, TryCatch #14 {Exception -> 0x0344, blocks: (B:120:0x030e, B:122:0x0332, B:124:0x033c, B:127:0x0341), top: B:314:0x030e }] */
    /* JADX WARN: Code duplicated, block: B:123:0x033b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0340  */
    /* JADX WARN: Code duplicated, block: B:132:0x035f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0366  */
    /* JADX WARN: Code duplicated, block: B:139:0x039c A[Catch: Exception -> 0x03ae, TryCatch #1 {Exception -> 0x03ae, blocks: (B:137:0x0378, B:139:0x039c, B:141:0x03a6, B:144:0x03ab), top: B:288:0x0378 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:143:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:149:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:150:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:155:0x0409 A[Catch: Exception -> 0x0412, TRY_LEAVE, TryCatch #9 {Exception -> 0x0412, blocks: (B:153:0x03e5, B:155:0x0409), top: B:304:0x03e5 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x042c  */
    /* JADX WARN: Code duplicated, block: B:161:0x042f  */
    /* JADX WARN: Code duplicated, block: B:164:0x0433  */
    /* JADX WARN: Code duplicated, block: B:165:0x0442  */
    /* JADX WARN: Code duplicated, block: B:170:0x0475 A[Catch: Exception -> 0x0487, TryCatch #12 {Exception -> 0x0487, blocks: (B:168:0x0457, B:170:0x0475, B:172:0x047f, B:175:0x0484), top: B:310:0x0457 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x047e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0483  */
    /* JADX WARN: Code duplicated, block: B:183:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:186:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:188:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:190:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:193:0x0519 A[Catch: Exception -> 0x052b, TryCatch #2 {Exception -> 0x052b, blocks: (B:191:0x04f5, B:193:0x0519, B:195:0x0523, B:198:0x0528), top: B:290:0x04f5 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x0522  */
    /* JADX WARN: Code duplicated, block: B:197:0x0527  */
    /* JADX WARN: Code duplicated, block: B:203:0x0546  */
    /* JADX WARN: Code duplicated, block: B:204:0x0560  */
    /* JADX WARN: Code duplicated, block: B:206:0x056d  */
    /* JADX WARN: Code duplicated, block: B:208:0x0579  */
    /* JADX WARN: Code duplicated, block: B:209:0x057c  */
    /* JADX WARN: Code duplicated, block: B:211:0x057f  */
    /* JADX WARN: Code duplicated, block: B:214:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:216:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:219:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:221:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:224:0x05e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:226:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:228:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:231:0x0606  */
    /* JADX WARN: Code duplicated, block: B:233:0x061c  */
    /* JADX WARN: Code duplicated, block: B:236:0x063a  */
    /* JADX WARN: Code duplicated, block: B:238:0x0650  */
    /* JADX WARN: Code duplicated, block: B:241:0x067e  */
    /* JADX WARN: Code duplicated, block: B:244:0x0693  */
    /* JADX WARN: Code duplicated, block: B:246:0x0699  */
    /* JADX WARN: Code duplicated, block: B:248:0x069f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:249:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:251:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:254:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:256:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:257:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:258:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:259:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:261:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:264:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:268:0x0717 A[Catch: Exception -> 0x0720, TRY_LEAVE, TryCatch #10 {Exception -> 0x0720, blocks: (B:266:0x06f3, B:268:0x0717), top: B:306:0x06f3 }] */
    /* JADX WARN: Code duplicated, block: B:272:0x0739  */
    /* JADX WARN: Code duplicated, block: B:274:0x073c  */
    /* JADX WARN: Code duplicated, block: B:277:0x0752  */
    /* JADX WARN: Code duplicated, block: B:279:0x0768  */
    /* JADX WARN: Code duplicated, block: B:283:0x0789  */
    /* JADX WARN: Code duplicated, block: B:288:0x0378 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:300:0x029f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x03e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x06f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x030e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0126  */
    /* JADX WARN: Code duplicated, block: B:44:0x012b  */
    /* JADX WARN: Code duplicated, block: B:54:0x018a  */
    /* JADX WARN: Code duplicated, block: B:57:0x018f  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:7:0x004e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0262  */
    /* JADX WARN: Code duplicated, block: B:97:0x0287  */
    /* JADX WARN: Instruction removed from duplicated block: B:203:0x0546, please report this as an issue */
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
        String str3;
        Object[] objArr;
        ᛴᛳᲁᛳ r0;
        Object obj7;
        Long l;
        long jLongValue;
        long j3;
        String str4;
        Object[] objArr2;
        ᛴᛳᲁᛳ r1;
        Object obj8;
        Integer num2;
        int iIntValue;
        String str5;
        Object[] objArr3;
        Object obj9;
        ᛴᛳᲁᛳ r2;
        Object obj10;
        Object[] objArr4;
        long j4;
        String str6;
        Object[] objArr5;
        Integer num3;
        String string;
        ᛴᛳᲁᛳ r3;
        Object obj11;
        String str7;
        ᛴᛳᲁᛳ r4;
        Object obj12;
        String str8;
        Object[] objArr6;
        ᛴᛳᲁᛳ r5;
        Object obj13;
        String str9;
        boolean z3;
        ᛵᛸᛶᛳ r6;
        String str10;
        ᲁᲈᛵᲀ r7;
        String str11;
        String str12;
        Object obj14;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        Object[] objArr7;
        ᛴᛳᲁᛳ r8;
        Object obj15;
        Boolean bool4;
        Object obj16;
        Boolean bool5;
        ᛳᛵᛵᛵ r9 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        String str24 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-847771254394880L);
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
                r12.ᲈᛵᲇᛶ = str24;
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
                String str25 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-847848563806208L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str25, e);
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
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-847921578250240L);
        }
        String str26 = str2;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str26)) {
            return null;
        }
        ᛳᛵᛵᛵ r13 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
        String str27 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-847925873217536L);
        Object[] objArr9 = new Object[0];
        if (obj != null) {
            try {
                int i2 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r14 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r14.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r15 = r14.ᛳᲈᲁᛲ();
                r15.ᛸᛲᛵᲁ();
                r15.ᲈᛵᲇᛶ = str27;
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
                String str28 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848011772563456L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str28, e2);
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
        String str29 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848084787007488L);
        Object[] objArr10 = new Object[0];
        if (obj != null) {
            try {
                int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r18 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r18.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r19 = r18.ᛳᲈᲁᛲ();
                r19.ᛸᛲᛵᲁ();
                r19.ᲈᛵᲇᛶ = str29;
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
                String str30 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848140621582336L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str30, e3);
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
        String str31 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848213636026368L);
        Object[] objArr11 = new Object[0];
        if (obj != null) {
            try {
                int i4 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r111 = r110.ᛳᲈᲁᛲ();
                r111.ᛸᛲᛵᲁ();
                r111.ᲈᛵᲇᛶ = str31;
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
                String str32 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848265175633920L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str32, e4);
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
        String str33 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848338190077952L);
        Object[] objArr12 = new Object[0];
        if (obj != null) {
            try {
                int i5 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r112 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r112.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r113 = r112.ᛳᲈᲁᛲ();
                r113.ᛸᛲᛵᲁ();
                r113.ᲈᛵᲇᛶ = str33;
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
                String str34 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848381139750912L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str34, e5);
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
            String str35 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848454154194944L);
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
                        r26.ᲈᛵᲇᛶ = str35;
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
                        String str36 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848505693802496L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str36, e);
                        bool5 = null;
                    }
                } catch (Exception e7) {
                    e = e7;
                    j = -940804540993536L;
                    String str37 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848505693802496L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str37, e);
                    bool5 = null;
                }
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool5, Boolean.TRUE)) {
                    z = true;
                }
                if (z5) {
                    ᛳᛵᛵᛵ r28 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    str23 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848578708246528L);
                    objArr7 = new Object[0];
                    if (obj != null) {
                        try {
                            int i7 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r29 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                            ((ᛷᛵᲁᛶ) r29.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r30 = r29.ᛳᲈᲁᛲ();
                            r30.ᛸᛲᛵᲁ();
                            r30.ᲈᛵᲇᛶ = str23;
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
                            String str38 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848617362952192L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str38, e8);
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
                str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848690377396224L);
                objArr = new Object[0];
                if (obj != null) {
                    try {
                        int i8 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r32 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                        ((ᛷᛵᲁᛶ) r32.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r33 = r32.ᛳᲈᲁᛲ();
                        r33.ᛸᛲᛵᲁ();
                        r33.ᲈᛵᲇᛶ = str3;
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
                        String str39 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848754801905664L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str39, e9);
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
                str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848827816349696L);
                objArr2 = new Object[0];
                if (obj != null) {
                    try {
                        int i9 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r35 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                        ((ᛷᛵᲁᛶ) r35.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r36 = r35.ᛳᲈᲁᛲ();
                        r36.ᛸᛲᛵᲁ();
                        r36.ᲈᛵᲇᛶ = str4;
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
                        String str40 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848892240859136L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str40, e10);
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
                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852512898289664L);
                objArr3 = new Object[0];
                if (obj != null) {
                    try {
                        int i10 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                        ((ᛷᛵᲁᛶ) r115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r116 = r115.ᛳᲈᲁᛲ();
                        r116.ᛸᛲᛵᲁ();
                        r116.ᲈᛵᲇᛶ = str5;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r116.ᛶᛴᛵᲁ());
                        if (r2 != null) {
                            obj10 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0));
                        } else {
                            obj10 = null;
                        }
                    } catch (Exception e11) {
                        String str41 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852577322799104L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str41, e11);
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
                    str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852650337243136L);
                    j4 = -940770181255168L;
                } else {
                    ᛳᛵᛵᛵ r38 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    String str42 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852654632210432L);
                    objArr4 = new Object[0];
                    try {
                        int i11 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r117 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj9);
                        j4 = -940770181255168L;
                        try {
                            ((ᛷᛵᲁᛶ) r117.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r39 = r117.ᛳᲈᲁᛲ();
                            r39.ᛸᛲᛵᲁ();
                            r39.ᲈᛵᲇᛶ = str42;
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
                            str6 = (String) obj12;
                        } catch (Exception e12) {
                            e = e12;
                            String str43 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852701876850688L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str43, e);
                            str6 = null;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        j4 = -940770181255168L;
                    }
                    if (str6 == null) {
                        str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852774891294720L);
                    }
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6)) {
                        ᛳᛵᛵᛵ r40 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                        String str44 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852779186262016L);
                        objArr5 = new Object[0];
                        try {
                            int i12 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r41 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj9);
                            ((ᛷᛵᲁᛶ) r41.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r42 = r41.ᛳᲈᲁᛲ();
                            r42.ᛸᛲᛵᲁ();
                            r42.ᲈᛵᲇᛶ = str44;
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
                            String str45 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852826430902272L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str45, e14);
                            num3 = null;
                        }
                        if (num3 != null) {
                            string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852903740313600L) + num3.intValue();
                        } else {
                            string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852899445346304L);
                        }
                    } else {
                        string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str6.replace('\n', ' ').replace('\r', ' ')).toString();
                        if (string.length() > 80) {
                            string = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(80, string).concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853547985408000L));
                        }
                    }
                    str7 = string;
                }
                if (!z4) {
                    ᛳᛵᛵᛵ r43 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849424816803840L);
                    objArr6 = new Object[0];
                    if (obj != null) {
                        try {
                            int i13 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r44 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                            ((ᛷᛵᲁᛶ) r44.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r45 = r44.ᛳᲈᲁᛲ();
                            r45.ᛸᛲᛵᲁ();
                            r45.ᲈᛵᲇᛶ = str8;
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
                            String str46 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849476356411392L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str46, e15);
                        }
                    } else {
                        obj13 = null;
                        if (obj13 != null) {
                            obj17 = obj13;
                        }
                    }
                    str9 = ᛶᲈᛸ(obj17, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849549370855424L));
                    z3 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9);
                    r6 = ᛶᛴᛵᲁ;
                    if (z3) {
                        String str47 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849583730593792L);
                        r6.getClass();
                        str9 = ᛶᲈᛸ(obj17, str47);
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
                            str9 = str26;
                        }
                    }
                    String str48 = str9;
                    str10 = ᛶᲈᛸ(obj17, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849618090332160L));
                    if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str10, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849652450070528L), false)) {
                        r6.getClass();
                        str10 = ᲇᛸᛵᛶ(str10);
                    }
                    return new ᛱᛴᛱᛱ(str26, iIntValue2, false, str48, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849673924907008L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849678219874304L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849682514841600L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849686809808896L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849691104776192L), str48, str10, iIntValue, j3, j2, str7, z5, z6, z, z2, ᛷᲇᲁᛴ.ᲁᲈᲁᛶ);
                }
                r7 = (ᲁᲈᛵᲀ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(ᲀᲈᛳᲁ(obj, str));
                if (r7 != null) {
                    str11 = r7.ᛶᛴᛵᲁ;
                } else {
                    str11 = null;
                }
                if (str11 == null) {
                    str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848965255303168L);
                }
                str12 = str11;
                obj14 = map.get(str12);
                str13 = ᛶᲈᛸ(obj14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848969550270464L));
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13)) {
                    ᛴᲁᲀᛱ r46 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                    String str49 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849012499943424L);
                    r46.getClass();
                    str13 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, str49);
                    if (str13 == null) {
                        str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849046859681792L);
                    }
                }
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13)) {
                    str13 = (String) linkedHashMap.get(str12);
                    if (str13 == null) {
                        str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849051154649088L);
                    }
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13)) {
                        if (r7 != null) {
                            str13 = r7.ᲈᛵᲇᛶ;
                        } else {
                            str13 = null;
                        }
                        if (str13 == null) {
                            str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849055449616384L);
                        }
                    }
                }
                String str50 = str13;
                str14 = ᛶᲈᛸ(obj14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849059744583680L));
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str14)) {
                    ᛴᲁᲀᛱ r47 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                    String str51 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849119874125824L);
                    r47.getClass();
                    str14 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, str51);
                    if (str14 == null) {
                        str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849171413733376L);
                    }
                }
                str15 = str14;
                str16 = ᛶᲈᛸ(obj14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849175708700672L));
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str16)) {
                    ᛴᲁᲀᛱ r48 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                    String str52 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849227248308224L);
                    r48.getClass();
                    str16 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, str52);
                    if (str16 == null) {
                        str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849265903013888L);
                    }
                }
                str17 = str16;
                str18 = ᛶᲈᛸ(obj14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849270197981184L));
                ᛴᲁᲀᛱ r49 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                String str53 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849334622490624L);
                r49.getClass();
                str19 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, str53);
                if (str19 == null) {
                    str19 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849377572163584L);
                }
                str20 = str19;
                String str54 = ᲁᛵᛵᛶ(obj14);
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str18)) {
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str15)) {
                        str22 = str15;
                    } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str17)) {
                        str22 = r7 != null ? r7.ᲇᛲᛲᛳ : null;
                        if (str22 == null) {
                            str22 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849381867130880L);
                        }
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str22)) {
                            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str20)) {
                                str22 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849386162098176L);
                            } else {
                                str22 = str20;
                            }
                        }
                    } else {
                        str22 = str17;
                    }
                    str21 = str22;
                } else {
                    str21 = str18;
                }
                return new ᛱᛴᛱᛱ(str26, iIntValue2, str21, str12, str50, str20, str15, str17, str18, str54, j3, j2, str7, z6, z, z2, ᛷᲇᲁᛴ.ᛴᛱᛲᛵ, 32768);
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
                str23 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848578708246528L);
                objArr7 = new Object[0];
                if (obj != null) {
                    int i14 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r211 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                    ((ᛷᛵᲁᛶ) r211.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r310 = r211.ᛳᲈᲁᛲ();
                    r310.ᛸᛲᛵᲁ();
                    r310.ᲈᛵᲇᛶ = str23;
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
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848690377396224L);
            objArr = new Object[0];
            if (obj != null) {
                int i15 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r312 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r312.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r313 = r312.ᛳᲈᲁᛲ();
                r313.ᛸᛲᛵᲁ();
                r313.ᲈᛵᲇᛶ = str3;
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
            str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848827816349696L);
            objArr2 = new Object[0];
            if (obj != null) {
                int i16 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r315 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r315.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r316 = r315.ᛳᲈᲁᛲ();
                r316.ᛸᛲᛵᲁ();
                r316.ᲈᛵᲇᛶ = str4;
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
            str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852512898289664L);
            objArr3 = new Object[0];
            if (obj != null) {
                int i17 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r118 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r118.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r119 = r118.ᛳᲈᲁᛲ();
                r119.ᛸᛲᛵᲁ();
                r119.ᲈᛵᲇᛶ = str5;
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
                str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852650337243136L);
                j4 = -940770181255168L;
            } else {
                ᛳᛵᛵᛵ r318 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                String str410 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852654632210432L);
                objArr4 = new Object[0];
                int i18 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r1110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj9);
                j4 = -940770181255168L;
                ((ᛷᛵᲁᛶ) r1110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r319 = r1110.ᛳᲈᲁᛲ();
                r319.ᛸᛲᛵᲁ();
                r319.ᲈᛵᲇᛶ = str410;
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
                str6 = (String) obj12;
                if (str6 == null) {
                    str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852774891294720L);
                }
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6)) {
                    string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str6.replace('\n', ' ').replace('\r', ' ')).toString();
                    if (string.length() > 80) {
                        string = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(80, string).concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853547985408000L));
                    }
                } else {
                    ᛳᛵᛵᛵ r410 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                    String str411 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852779186262016L);
                    objArr5 = new Object[0];
                    int i19 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r411 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj9);
                    ((ᛷᛵᲁᛶ) r411.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r412 = r411.ᛳᲈᲁᛲ();
                    r412.ᛸᛲᛵᲁ();
                    r412.ᲈᛵᲇᛶ = str411;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                    r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r412.ᛶᛴᛵᲁ());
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
                        string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852903740313600L) + num3.intValue();
                    } else {
                        string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852899445346304L);
                    }
                }
                str7 = string;
            }
            if (!z4) {
                ᛳᛵᛵᛵ r413 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849424816803840L);
                objArr6 = new Object[0];
                if (obj != null) {
                    int i110 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r414 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                    ((ᛷᛵᲁᛶ) r414.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r415 = r414.ᛳᲈᲁᛲ();
                    r415.ᛸᛲᛵᲁ();
                    r415.ᲈᛵᲇᛶ = str8;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                    r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r415.ᛶᛴᛵᲁ());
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
                str9 = ᛶᲈᛸ(obj17, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849549370855424L));
                z3 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9);
                r6 = ᛶᛴᛵᲁ;
                if (z3) {
                    String str412 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849583730593792L);
                    r6.getClass();
                    str9 = ᛶᲈᛸ(obj17, str412);
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
                        str9 = str26;
                    }
                }
                String str413 = str9;
                str10 = ᛶᲈᛸ(obj17, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849618090332160L));
                if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str10, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849652450070528L), false)) {
                    r6.getClass();
                    str10 = ᲇᛸᛵᛶ(str10);
                }
                return new ᛱᛴᛱᛱ(str26, iIntValue2, false, str413, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849673924907008L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849678219874304L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849682514841600L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849686809808896L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849691104776192L), str413, str10, iIntValue, j3, j2, str7, z5, z6, z, z2, ᛷᲇᲁᛴ.ᲁᲈᲁᛶ);
            }
            r7 = (ᲁᲈᛵᲀ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(ᲀᲈᛳᲁ(obj, str));
            if (r7 != null) {
                str11 = r7.ᛶᛴᛵᲁ;
            } else {
                str11 = null;
            }
            if (str11 == null) {
                str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848965255303168L);
            }
            str12 = str11;
            obj14 = map.get(str12);
            str13 = ᛶᲈᛸ(obj14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848969550270464L));
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13)) {
                ᛴᲁᲀᛱ r416 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                String str414 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849012499943424L);
                r416.getClass();
                str13 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, str414);
                if (str13 == null) {
                    str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849046859681792L);
                }
            }
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13)) {
                str13 = (String) linkedHashMap.get(str12);
                if (str13 == null) {
                    str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849051154649088L);
                }
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13)) {
                    if (r7 != null) {
                        str13 = r7.ᲈᛵᲇᛶ;
                    } else {
                        str13 = null;
                    }
                    if (str13 == null) {
                        str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849055449616384L);
                    }
                }
            }
            String str55 = str13;
            str14 = ᛶᲈᛸ(obj14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849059744583680L));
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str14)) {
                ᛴᲁᲀᛱ r417 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                String str56 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849119874125824L);
                r417.getClass();
                str14 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, str56);
                if (str14 == null) {
                    str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849171413733376L);
                }
            }
            str15 = str14;
            str16 = ᛶᲈᛸ(obj14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849175708700672L));
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str16)) {
                ᛴᲁᲀᛱ r418 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                String str57 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849227248308224L);
                r418.getClass();
                str16 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, str57);
                if (str16 == null) {
                    str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849265903013888L);
                }
            }
            str17 = str16;
            str18 = ᛶᲈᛸ(obj14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849270197981184L));
            ᛴᲁᲀᛱ r419 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str58 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849334622490624L);
            r419.getClass();
            str19 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, str58);
            if (str19 == null) {
                str19 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849377572163584L);
            }
            str20 = str19;
            String str59 = ᲁᛵᛵᛶ(obj14);
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str18)) {
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str15)) {
                    str22 = str15;
                } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str17)) {
                    if (r7 != null) {
                    }
                    if (str22 == null) {
                        str22 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849381867130880L);
                    }
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str22)) {
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str20)) {
                            str22 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849386162098176L);
                        } else {
                            str22 = str20;
                        }
                    }
                } else {
                    str22 = str17;
                }
                str21 = str22;
            } else {
                str21 = str18;
            }
            return new ᛱᛴᛱᛱ(str26, iIntValue2, str21, str12, str55, str20, str15, str17, str18, str59, j3, j2, str7, z6, z, z2, ᛷᲇᲁᛴ.ᛴᛱᛲᛵ, 32768);
        }
        j = -940804540993536L;
        z = false;
        if (z5) {
            ᛳᛵᛵᛵ r212 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            str23 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848578708246528L);
            objArr7 = new Object[0];
            if (obj != null) {
                int i111 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r213 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r213.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r3110 = r213.ᛳᲈᲁᛲ();
                r3110.ᛸᛲᛵᲁ();
                r3110.ᲈᛵᲇᛶ = str23;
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
        str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848690377396224L);
        objArr = new Object[0];
        if (obj != null) {
            int i112 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r3112 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
            ((ᛷᛵᲁᛶ) r3112.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᛱᛱᛷᛲ r3113 = r3112.ᛳᲈᲁᛲ();
            r3113.ᛸᛲᛵᲁ();
            r3113.ᲈᛵᲇᛶ = str3;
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
        str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848827816349696L);
        objArr2 = new Object[0];
        if (obj != null) {
            int i113 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r3115 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
            ((ᛷᛵᲁᛶ) r3115.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᛱᛱᛷᛲ r3116 = r3115.ᛳᲈᲁᛲ();
            r3116.ᛸᛲᛵᲁ();
            r3116.ᲈᛵᲇᛶ = str4;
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
        str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852512898289664L);
        objArr3 = new Object[0];
        if (obj != null) {
            int i114 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r1111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
            ((ᛷᛵᲁᛶ) r1111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᛱᛱᛷᛲ r1112 = r1111.ᛳᲈᲁᛲ();
            r1112.ᛸᛲᛵᲁ();
            r1112.ᲈᛵᲇᛶ = str5;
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
            str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852650337243136L);
            j4 = -940770181255168L;
        } else {
            ᛳᛵᛵᛵ r3118 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            String str415 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852654632210432L);
            objArr4 = new Object[0];
            int i115 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r1113 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj9);
            j4 = -940770181255168L;
            ((ᛷᛵᲁᛶ) r1113.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᛱᛱᛷᛲ r3119 = r1113.ᛳᲈᲁᛲ();
            r3119.ᛸᛲᛵᲁ();
            r3119.ᲈᛵᲇᛶ = str415;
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
            str6 = (String) obj12;
            if (str6 == null) {
                str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852774891294720L);
            }
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6)) {
                string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str6.replace('\n', ' ').replace('\r', ' ')).toString();
                if (string.length() > 80) {
                    string = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(80, string).concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853547985408000L));
                }
            } else {
                ᛳᛵᛵᛵ r4110 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                String str416 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852779186262016L);
                objArr5 = new Object[0];
                int i116 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r4111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj9);
                ((ᛷᛵᲁᛶ) r4111.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r4112 = r4111.ᛳᲈᲁᛲ();
                r4112.ᛸᛲᛵᲁ();
                r4112.ᲈᛵᲇᛶ = str416;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                r3 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r4112.ᛶᛴᛵᲁ());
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
                    string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852903740313600L) + num3.intValue();
                } else {
                    string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-852899445346304L);
                }
            }
            str7 = string;
        }
        if (!z4) {
            ᛳᛵᛵᛵ r4113 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
            str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849424816803840L);
            objArr6 = new Object[0];
            if (obj != null) {
                int i117 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r4114 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r4114.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛱᛱᛷᛲ r4115 = r4114.ᛳᲈᲁᛲ();
                r4115.ᛸᛲᛵᲁ();
                r4115.ᲈᛵᲇᛶ = str8;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r4115.ᛶᛴᛵᲁ());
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
            str9 = ᛶᲈᛸ(obj17, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849549370855424L));
            z3 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9);
            r6 = ᛶᛴᛵᲁ;
            if (z3) {
                String str417 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849583730593792L);
                r6.getClass();
                str9 = ᛶᲈᛸ(obj17, str417);
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
                    str9 = str26;
                }
            }
            String str418 = str9;
            str10 = ᛶᲈᛸ(obj17, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849618090332160L));
            if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str10, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849652450070528L), false)) {
                r6.getClass();
                str10 = ᲇᛸᛵᛶ(str10);
            }
            return new ᛱᛴᛱᛱ(str26, iIntValue2, false, str418, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849673924907008L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849678219874304L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849682514841600L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849686809808896L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849691104776192L), str418, str10, iIntValue, j3, j2, str7, z5, z6, z, z2, ᛷᲇᲁᛴ.ᲁᲈᲁᛶ);
        }
        r7 = (ᲁᲈᛵᲀ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(ᲀᲈᛳᲁ(obj, str));
        if (r7 != null) {
            str11 = r7.ᛶᛴᛵᲁ;
        } else {
            str11 = null;
        }
        if (str11 == null) {
            str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848965255303168L);
        }
        str12 = str11;
        obj14 = map.get(str12);
        str13 = ᛶᲈᛸ(obj14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-848969550270464L));
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13)) {
            ᛴᲁᲀᛱ r4116 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str419 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849012499943424L);
            r4116.getClass();
            str13 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, str419);
            if (str13 == null) {
                str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849046859681792L);
            }
        }
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13)) {
            str13 = (String) linkedHashMap.get(str12);
            if (str13 == null) {
                str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849051154649088L);
            }
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13)) {
                if (r7 != null) {
                    str13 = r7.ᲈᛵᲇᛶ;
                } else {
                    str13 = null;
                }
                if (str13 == null) {
                    str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849055449616384L);
                }
            }
        }
        String str510 = str13;
        str14 = ᛶᲈᛸ(obj14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849059744583680L));
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str14)) {
            ᛴᲁᲀᛱ r4117 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str511 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849119874125824L);
            r4117.getClass();
            str14 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, str511);
            if (str14 == null) {
                str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849171413733376L);
            }
        }
        str15 = str14;
        str16 = ᛶᲈᛸ(obj14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849175708700672L));
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str16)) {
            ᛴᲁᲀᛱ r4118 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str512 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849227248308224L);
            r4118.getClass();
            str16 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, str512);
            if (str16 == null) {
                str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849265903013888L);
            }
        }
        str17 = str16;
        str18 = ᛶᲈᛸ(obj14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849270197981184L));
        ᛴᲁᲀᛱ r4119 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
        String str513 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849334622490624L);
        r4119.getClass();
        str19 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(obj14, str513);
        if (str19 == null) {
            str19 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849377572163584L);
        }
        str20 = str19;
        String str514 = ᲁᛵᛵᛶ(obj14);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str18)) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str15)) {
                str22 = str15;
            } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str17)) {
                if (r7 != null) {
                }
                if (str22 == null) {
                    str22 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849381867130880L);
                }
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str22)) {
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str20)) {
                        str22 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-849386162098176L);
                    } else {
                        str22 = str20;
                    }
                }
            } else {
                str22 = str17;
            }
            str21 = str22;
        } else {
            str21 = str18;
        }
        return new ᛱᛴᛱᛱ(str26, iIntValue2, str21, str12, str510, str20, str15, str17, str18, str514, j3, j2, str7, z6, z, z2, ᛷᲇᲁᛴ.ᛴᛱᛲᛵ, 32768);
    }

    public static List ᲈᛶᛱᛳ() {
        List listSingletonList;
        Method method = ᲈᛵᛵᲇ.ᛵᲇᛴᲇ;
        int i = 0;
        int i2 = 0;
        if (method == null) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837965844058112L);
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str, -940568317792256L) != 0) {
                int length = str.length();
                while (i2 < length) {
                    int i3 = i2 + 2000;
                    if (i3 > length) {
                        i3 = length;
                    }
                    String strSubstring = str.substring(i2, i3);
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
            String str2 = ᲁᛱᲇᛳ();
            LinkedHashMap linkedHashMap = ᲇᛲᛲᛳ;
            synchronized (linkedHashMap) {
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛸᛲᛵᲁ, str2)) {
                    linkedHashMap.clear();
                    ᛸᛲᛵᲁ = str2;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ᛷᲁᲁᛷ r10 = new ᛷᲁᲁᛷ(new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲇᛸᛴᲇ.ᛴᛸᲁᛷ(new ᛵᛴᛲᛷ(list, (byte) 1)), new ᛳᛵᛳᛳ(linkedHashSet, str2, i == true ? (byte) 1 : (byte) 0))), new ᛳᲇᲇᲀ((byte) 20));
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
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838081808175104L) + listSingletonList.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838137642749952L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (str3.length() != 0) {
                int length2 = str3.length();
                while (i < length2) {
                    int i4 = i + 2000;
                    if (i4 > length2) {
                        i4 = length2;
                    }
                    String strSubstring2 = str3.substring(i, i4);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                    i = i4;
                }
            }
            return listSingletonList;
        } catch (Throwable th) {
            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-838150527651840L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, th);
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0264 A[Catch: all -> 0x030d, CancellationException -> 0x0372, TryCatch #2 {CancellationException -> 0x0372, all -> 0x030d, blocks: (B:12:0x0029, B:20:0x0058, B:22:0x005e, B:24:0x006f, B:27:0x0086, B:29:0x008d, B:30:0x009c, B:32:0x00a2, B:33:0x00bc, B:38:0x00f9, B:39:0x0107, B:40:0x0108, B:42:0x010c, B:44:0x011d, B:46:0x0134, B:48:0x0145, B:49:0x0152, B:51:0x0158, B:53:0x0169, B:54:0x016d, B:55:0x0171, B:57:0x0177, B:58:0x0181, B:59:0x0185, B:62:0x018d, B:64:0x019e, B:66:0x01a8, B:70:0x01b4, B:72:0x01b8, B:74:0x01c9, B:76:0x01dd, B:78:0x01ee, B:80:0x01fe, B:82:0x0206, B:87:0x0218, B:89:0x0229, B:91:0x0238, B:93:0x023c, B:95:0x0242, B:98:0x0249, B:100:0x024f, B:102:0x025e, B:125:0x02aa, B:126:0x02b6, B:128:0x02bc, B:133:0x02d3, B:134:0x02d7, B:136:0x02e1, B:138:0x02e9, B:139:0x02ed, B:105:0x0264, B:107:0x026a, B:109:0x026e, B:111:0x0274, B:114:0x027b, B:116:0x0281, B:118:0x0290, B:122:0x0298, B:84:0x0212), top: B:157:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x026a A[Catch: all -> 0x030d, CancellationException -> 0x0372, TryCatch #2 {CancellationException -> 0x0372, all -> 0x030d, blocks: (B:12:0x0029, B:20:0x0058, B:22:0x005e, B:24:0x006f, B:27:0x0086, B:29:0x008d, B:30:0x009c, B:32:0x00a2, B:33:0x00bc, B:38:0x00f9, B:39:0x0107, B:40:0x0108, B:42:0x010c, B:44:0x011d, B:46:0x0134, B:48:0x0145, B:49:0x0152, B:51:0x0158, B:53:0x0169, B:54:0x016d, B:55:0x0171, B:57:0x0177, B:58:0x0181, B:59:0x0185, B:62:0x018d, B:64:0x019e, B:66:0x01a8, B:70:0x01b4, B:72:0x01b8, B:74:0x01c9, B:76:0x01dd, B:78:0x01ee, B:80:0x01fe, B:82:0x0206, B:87:0x0218, B:89:0x0229, B:91:0x0238, B:93:0x023c, B:95:0x0242, B:98:0x0249, B:100:0x024f, B:102:0x025e, B:125:0x02aa, B:126:0x02b6, B:128:0x02bc, B:133:0x02d3, B:134:0x02d7, B:136:0x02e1, B:138:0x02e9, B:139:0x02ed, B:105:0x0264, B:107:0x026a, B:109:0x026e, B:111:0x0274, B:114:0x027b, B:116:0x0281, B:118:0x0290, B:122:0x0298, B:84:0x0212), top: B:157:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x026e A[Catch: all -> 0x030d, CancellationException -> 0x0372, TryCatch #2 {CancellationException -> 0x0372, all -> 0x030d, blocks: (B:12:0x0029, B:20:0x0058, B:22:0x005e, B:24:0x006f, B:27:0x0086, B:29:0x008d, B:30:0x009c, B:32:0x00a2, B:33:0x00bc, B:38:0x00f9, B:39:0x0107, B:40:0x0108, B:42:0x010c, B:44:0x011d, B:46:0x0134, B:48:0x0145, B:49:0x0152, B:51:0x0158, B:53:0x0169, B:54:0x016d, B:55:0x0171, B:57:0x0177, B:58:0x0181, B:59:0x0185, B:62:0x018d, B:64:0x019e, B:66:0x01a8, B:70:0x01b4, B:72:0x01b8, B:74:0x01c9, B:76:0x01dd, B:78:0x01ee, B:80:0x01fe, B:82:0x0206, B:87:0x0218, B:89:0x0229, B:91:0x0238, B:93:0x023c, B:95:0x0242, B:98:0x0249, B:100:0x024f, B:102:0x025e, B:125:0x02aa, B:126:0x02b6, B:128:0x02bc, B:133:0x02d3, B:134:0x02d7, B:136:0x02e1, B:138:0x02e9, B:139:0x02ed, B:105:0x0264, B:107:0x026a, B:109:0x026e, B:111:0x0274, B:114:0x027b, B:116:0x0281, B:118:0x0290, B:122:0x0298, B:84:0x0212), top: B:157:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0274 A[Catch: all -> 0x030d, CancellationException -> 0x0372, TryCatch #2 {CancellationException -> 0x0372, all -> 0x030d, blocks: (B:12:0x0029, B:20:0x0058, B:22:0x005e, B:24:0x006f, B:27:0x0086, B:29:0x008d, B:30:0x009c, B:32:0x00a2, B:33:0x00bc, B:38:0x00f9, B:39:0x0107, B:40:0x0108, B:42:0x010c, B:44:0x011d, B:46:0x0134, B:48:0x0145, B:49:0x0152, B:51:0x0158, B:53:0x0169, B:54:0x016d, B:55:0x0171, B:57:0x0177, B:58:0x0181, B:59:0x0185, B:62:0x018d, B:64:0x019e, B:66:0x01a8, B:70:0x01b4, B:72:0x01b8, B:74:0x01c9, B:76:0x01dd, B:78:0x01ee, B:80:0x01fe, B:82:0x0206, B:87:0x0218, B:89:0x0229, B:91:0x0238, B:93:0x023c, B:95:0x0242, B:98:0x0249, B:100:0x024f, B:102:0x025e, B:125:0x02aa, B:126:0x02b6, B:128:0x02bc, B:133:0x02d3, B:134:0x02d7, B:136:0x02e1, B:138:0x02e9, B:139:0x02ed, B:105:0x0264, B:107:0x026a, B:109:0x026e, B:111:0x0274, B:114:0x027b, B:116:0x0281, B:118:0x0290, B:122:0x0298, B:84:0x0212), top: B:157:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0278  */
    /* JADX WARN: Code duplicated, block: B:120:0x0295  */
    /* JADX WARN: Code duplicated, block: B:122:0x0298 A[Catch: all -> 0x030d, CancellationException -> 0x0372, TryCatch #2 {CancellationException -> 0x0372, all -> 0x030d, blocks: (B:12:0x0029, B:20:0x0058, B:22:0x005e, B:24:0x006f, B:27:0x0086, B:29:0x008d, B:30:0x009c, B:32:0x00a2, B:33:0x00bc, B:38:0x00f9, B:39:0x0107, B:40:0x0108, B:42:0x010c, B:44:0x011d, B:46:0x0134, B:48:0x0145, B:49:0x0152, B:51:0x0158, B:53:0x0169, B:54:0x016d, B:55:0x0171, B:57:0x0177, B:58:0x0181, B:59:0x0185, B:62:0x018d, B:64:0x019e, B:66:0x01a8, B:70:0x01b4, B:72:0x01b8, B:74:0x01c9, B:76:0x01dd, B:78:0x01ee, B:80:0x01fe, B:82:0x0206, B:87:0x0218, B:89:0x0229, B:91:0x0238, B:93:0x023c, B:95:0x0242, B:98:0x0249, B:100:0x024f, B:102:0x025e, B:125:0x02aa, B:126:0x02b6, B:128:0x02bc, B:133:0x02d3, B:134:0x02d7, B:136:0x02e1, B:138:0x02e9, B:139:0x02ed, B:105:0x0264, B:107:0x026a, B:109:0x026e, B:111:0x0274, B:114:0x027b, B:116:0x0281, B:118:0x0290, B:122:0x0298, B:84:0x0212), top: B:157:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:193:0x0295 A[SYNTHETIC] */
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
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-842776207429632L));
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj4);
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(r20.ᲈᛵᲇᛶ())) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841569321619456L));
            }
            Object obj5 = ᛵᛷᛶ();
            if (obj5 == null) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841625156194304L));
            }
            ᛸᛳᛱ r2 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
            ᛴᲈᛵᛷ r3 = ᛴᲈᛵᛷ.ᛱᲇᛱᲈ;
            List<ᲁᛷᲁᛳ> list = ᛶᲀᲇᛶ.ᲁᲈᛳᛸ(r3.ᛴᛱᛲᛵ, r3.ᛲᛲᛸᲈ, r3.ᲁᲈᲁᛶ);
            boolean zIsEmpty = list.isEmpty();
            ᛷᲀᛲᛶ r5 = ᲈᛵᲇᛶ;
            if (!zIsEmpty) {
                if (list.size() != 4) {
                    throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841749710245888L));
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
                return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841809839788032L));
            }
            method2.setAccessible(true);
            Class<?>[] parameterTypes = method2.getParameterTypes();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841852789460992L);
            Class cls = (Class) ᲁᲇᲁᲈ.ᛷᲀᛸᛶ(parameterTypes);
            if (cls == null) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-841951573708800L));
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
                return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-842071832793088L));
            }
            Object obj7 = ((ᛷᛷᛶᛶ) r5.getValue()).ᛶᛴᛵᲁ(field2.getType(), r20.ᲈᛵᲇᛶ());
            if (obj7 == null) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-842183501942784L));
            }
            Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-842247926452224L);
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
                return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-842372480503808L));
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
                                if (r12 == null && (strName = r12.name()) != null && ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(strName, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-842548574162944L), false)) {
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
                        return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-842582933901312L));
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
                    return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-842582933901312L));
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
            return new ᲇᲀᛶᛲ(Boolean.TRUE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-842668833247232L));
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            th = th;
            Throwable cause = th.getCause();
            if (cause != null) {
                th = cause;
            }
            String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-842694603051008L).concat(th.getClass().getSimpleName());
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (strConcat.length() != 0) {
                int length4 = strConcat.length();
                while (i4 < length4) {
                    int i7 = i4 + 2000;
                    if (i7 > length4) {
                        i7 = length4;
                    }
                    String strSubstring = strConcat.substring(i4, i7);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i4 = i7;
                }
            }
            return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-842737552723968L));
        }
    }

    public final List ᲁᛵᲀᛵ() {
        Object objInvoke;
        Method method;
        Method method2 = ᲈᛵᛵᲇ.ᲁᛵᲀᛵ;
        int i = 0;
        ᛶᛳᛲᲇ r8 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (method2 == null) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837605066805248L);
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str, -940568317792256L) != 0) {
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
        } else {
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
                    List list2 = ᲇᛸᛴᲇ.ᛷᲇᛲᛷ(ᲇᛸᛴᲇ.ᲇᛳᛸᛱ(new ᲇᲈᲇᛴ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲇᛸᛴᲇ.ᛴᛸᲁᛷ(new ᛵᛴᛲᛷ(list, (byte) 1)), new ᛶᛲᲈᲈ(1, this, ᛵᛸᛶᛳ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-746221047648256L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-746319831896064L), 0, (byte) 26)), new ᛳᲇᲇᲀ((byte) 23), (byte) 0), 80));
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837832700071936L) + list2.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837892829614080L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (str2.length() != 0) {
                        int length2 = str2.length();
                        while (i < length2) {
                            int i3 = i + 2000;
                            if (i3 > length2) {
                                i3 = length2;
                            }
                            String strSubstring2 = str2.substring(i, i3);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                            i = i3;
                        }
                    }
                    return list2;
                }
                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837712440987648L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str3.length() != 0) {
                    int length3 = str3.length();
                    while (i < length3) {
                        int i4 = i + 2000;
                        if (i4 > length3) {
                            i4 = length3;
                        }
                        String strSubstring3 = str3.substring(i, i4);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                        i = i4;
                    }
                }
            } catch (Throwable th) {
                String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-837905714515968L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, th);
                return r8;
            }
        }
        return r8;
    }
}
