package yyds;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import com.ss.android.ugc.awemes.ModuleMain;
import com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper;
import io.github.libxposed.api.XposedInterface;
import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲁᲀᛱ {
    public static String ᛲᛲᛸᲈ;
    public static ᛳᛳᲁᛲ ᛴᛱᛲᛵ;
    public static final ᛴᲁᲀᛱ ᛶᛴᛵᲁ = new ᛴᲁᲀᛱ();
    public static final ConcurrentHashMap ᛷᲈᛸᲀ;
    public static ApplicationInfo ᛸᛲᛵᲁ;
    public static String ᛸᛳᛱᛷ;
    public static final ᛸᛴᲀᲈ ᲀᛵᛵᲁ;
    public static ClassLoader ᲁᲈᲁᛶ;
    public static ApplicationInfo ᲇᛲᛲᛳ;
    public static ᛶᛵᲇᛳ ᲇᛸᛵᛶ;
    public static ModuleMain ᲈᛵᲇᛶ;

    public static ModuleMainWrapper ᛲᛴᲁᛷ() {
        ModuleMain moduleMain = ᲈᛵᲇᛶ;
        if (moduleMain != null) {
            return moduleMain;
        }
        return null;
    }

    public static String ᛵᛷᛶ() {
        String str = ᛸᛳᛱᛷ;
        if (str != null) {
            return str;
        }
        return null;
    }

    public static void ᛵᲇᛴᲇ(View view) {
        ᲇᛲᛲᛳ(view != null ? view.getContext() : null);
    }

    public static ApplicationInfo ᛶᛲᲁᲀ() {
        ApplicationInfo applicationInfo = ᛸᛲᛵᲁ;
        if (applicationInfo != null) {
            return applicationInfo;
        }
        return null;
    }

    public static void ᛶᛴᛵᲁ(ᲀᛲᲁᛸ r7) {
        Object objInvoke;
        XposedInterface.Invoker invoker;
        ᛴᲁᲀᛱ r0 = ᛶᛴᛵᲁ;
        XposedInterface.Chain chain = r7.ᛸᛲᛵᲁ;
        try {
            Executable executable = chain.getExecutable();
            int i = 0;
            if (executable instanceof Method) {
                r0.getClass();
                invoker = ᛲᛴᲁᛷ().getInvoker((Method) executable);
            } else {
                if (!(executable instanceof Constructor)) {
                    String strConcat = "Unsupported executable type: ".concat(executable.getClass().getName());
                    if (strConcat.length() != 0) {
                        int length = strConcat.length();
                        while (i < length) {
                            int i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring = strConcat.substring(i, i2);
                            r0.getClass();
                            ᛸᛴᲈᛳ(strSubstring);
                            i = i2;
                        }
                        return;
                    }
                    return;
                }
                r0.getClass();
                invoker = ᛲᛴᲁᛷ().getInvoker((Constructor) executable);
            }
            XposedInterface.Invoker type = invoker.setType(XposedInterface.Invoker.Type.ORIGIN);
            Object thisObject = chain.getThisObject();
            Object[] array = r7.ᲇᛲᛲᛳ.toArray(new Object[0]);
            objInvoke = type.invoke(thisObject, Arrays.copyOf(array, array.length));
        } catch (Throwable th) {
            objInvoke = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
        if (th2 != null) {
            String str = "callOriginal error " + th2.getMessage();
            r0.getClass();
            ᲈᛴᛱᲇ(str, th2);
        }
    }

    public static ClassLoader ᲁᛱᲇᛳ() {
        ClassLoader classLoader = ᲁᲈᲁᛶ;
        if (classLoader != null) {
            return classLoader;
        }
        return null;
    }

    public static Object ᲁᲈᲁᛶ(Object obj, String str) {
        Object obj2;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) || (obj2 = ᲇᲈᛱᛵ(obj, str)) == null) {
            return null;
        }
        return obj2;
    }

    public static boolean ᲇᛲᛲᛳ(Context context) {
        if (context == null) {
            ᛸᛴᲈᛳ("ensureModuleResources failed: context is null");
            return false;
        }
        ApplicationInfo applicationInfo = ᲇᛲᛲᛳ;
        if (applicationInfo == null) {
            applicationInfo = null;
        }
        String str = applicationInfo.sourceDir;
        try {
            Resources resources = context.getResources();
            AssetManager assets = resources.getAssets();
            try {
                return ᲀᛵᛵᲁ.ᲁᲈᲁᛶ(assets, new ᛱᛴᛴᛵ(assets, str, resources, (byte) 11));
            } catch (Exception e) {
                ᲈᛴᛱᲇ("ensureModuleResources failed: context=" + context.getClass().getName() + ", resources@" + Integer.toHexString(System.identityHashCode(resources)) + ", assets@" + Integer.toHexString(System.identityHashCode(assets)) + ", modulePath=" + str + ", probe=0x" + Integer.toHexString(1712062559), e);
                return false;
            }
        } catch (Exception e2) {
            ᲈᛴᛱᲇ("ensureModuleResources failed before injection: context=" + context.getClass().getName() + ", modulePath=" + str, e2);
            return false;
        }
    }

    public static Object ᲇᛸᛵᛶ(Object obj, String str) throws IllegalAccessException {
        int i = 0;
        if (obj == null) {
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "findValue this is null", -940568317792256L) != 0) {
                int length = "findValue this is null".length();
                while (i < length) {
                    int i2 = i + 2000;
                    if (i2 > length) {
                        i2 = length;
                    }
                    String strSubstring = "findValue this is null".substring(i, i2);
                    ᛶᛴᛵᲁ.getClass();
                    ᛸᛴᲈᛳ(strSubstring);
                    i = i2;
                }
            }
        } else if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                Field[] declaredFields = superclass.getDeclaredFields();
                int i3 = 0;
                while (i3 < declaredFields.length) {
                    int i4 = i3 + 1;
                    try {
                        Field field = declaredFields[i3];
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null && obj2.getClass().getName().equals(str)) {
                            return obj2;
                        }
                        i3 = i4;
                    } catch (ArrayIndexOutOfBoundsException e) {
                        ᛶᲀᲁᛲ.ᲁᛵᲀᛵ(e.getMessage());
                        return null;
                    }
                }
            }
        }
        return null;
    }

    public static Method ᲇᲀᛴᛸ(ᲁᛷᲁᛳ r3, ClassLoader classLoader) {
        if (r3 == null) {
            return null;
        }
        if (classLoader == null) {
            ᛳᛳᲁᛲ r4 = ᛴᛱᛲᛵ;
            if (r4 == null) {
                r4 = null;
            }
            classLoader = r4.getDefaultClassLoader();
        }
        return r3.ᲈᛵᲇᛶ(classLoader, null);
    }

    public static String ᲇᲈᛷᲈ(Annotation annotation) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Class cls = ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation).ᛶᛴᛵᲁ();
        ConcurrentHashMap concurrentHashMap = ᛷᲈᛸᲀ;
        Method method = (Method) concurrentHashMap.get(cls);
        if (method == null) {
            method = cls.getMethod("value", null);
            concurrentHashMap.put(cls, method);
        }
        Object objInvoke = method.invoke(annotation, null);
        if (objInvoke instanceof String) {
            return (String) objInvoke;
        }
        return null;
    }

    static {
        Executors.newSingleThreadExecutor();
        new AtomicLong(0L);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy-MM-dd", locale);
        new SimpleDateFormat("HH:mm:ss.SSS", locale);
        ᲀᛵᛵᲁ = new ᛸᛴᲀᲈ((byte) 19);
        ᛷᲈᛸᲀ = new ConcurrentHashMap();
    }

    public static String ᛲᛲᛸᲈ(Context context) {
        return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
    }

    public static void ᛲᲀᛳᛶ(Object obj, String str, Object obj2) {
        if (obj != null) {
            try {
                int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r0 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r0.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᲈᛳᛳᛲ r1 = r0.ᛵᲇᛴᲇ();
                r1.ᛸᛲᛵᲁ();
                r1.ᲈᛵᲇᛶ = str;
                ᲀᛱᲀᲈ r2 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r1.ᛶᛴᛵᲁ());
                if (r2 != null) {
                    r2.ᛶᛱᛳᛸ();
                    r2.ᲇᛸᛵᛶ.set(r2.ᛸᛲᛵᲁ, obj2);
                }
            } catch (Exception e) {
                ᛸᛴᲈᛳ(obj + " setObjectField " + str + " error " + e.getMessage());
            }
        }
    }

    public static void ᛳᲈᲁᛲ(ᲀᛲᲁᛸ r2) {
        r2.ᛶᛴᛵᲁ(null);
    }

    public static File ᛷᲈᛸᲀ(String str) {
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String str2 = (String) ᛷᛸᛵᛴ.ᲀᛴᛱᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[110]);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            str2 = "/sdcard/Download/";
        }
        return new File(ᛷᛶᲈᛳ.ᛲᛶᲀᲀ(str2, '/') + '/' + ᛷᛶᲈᛳ.ᛷᛵᲈᛱ(str, '/'));
    }

    public static String ᛸᛳᛶᲁ(Object obj, String str) {
        Object obj2 = ᲇᲈᛱᛵ(obj, str);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return null;
    }

    public static void ᛸᛴᲈᛳ(String str) {
        ᲈᛴᛱᲇ(str, null);
    }

    public static Object ᲁᛵᲀᛵ(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        return ᲀᛵᛵᲁ(obj, str);
    }

    public static String ᲁᲈᛳᛸ(String str) {
        return ᛷᲈᛸᲀ(str).getAbsolutePath();
    }

    public static Object ᲇᲈᛱᛵ(Object obj, String str) {
        Object obj2;
        if (obj != null) {
            try {
                int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r1 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r1.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᲈᛳᛳᛲ r2 = r1.ᛵᲇᛴᲇ();
                r2.ᛸᛲᛵᲁ();
                r2.ᲈᛵᲇᛶ = str;
                ᲀᛱᲀᲈ r3 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2.ᛶᛴᛵᲁ());
                if (r3 != null) {
                    obj2 = r3.ᛶᲈᛸ();
                } else {
                    obj2 = null;
                }
                if (obj2 != null) {
                    return obj2;
                }
            } catch (Exception e) {
                ᛸᛴᲈᛳ(obj + " getObjectField " + str + " error " + e.getMessage());
                return null;
            }
        }
        return null;
    }

    public static void ᲈᛴᛱᲇ(String str, Throwable th) {
        if (th == null) {
            ᛲᛴᲁᛷ().log(4, "Dyyds", str);
        } else {
            ᛲᛴᲁᛷ().log(4, "Dyyds", str, th);
        }
    }

    public static Context ᲈᛵᲇᛶ(Context context, boolean z) {
        int i;
        ᲇᛲᛲᛳ(context);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        int i2 = configuration.uiMode & (-49);
        if (z) {
            i = i2 | 32;
        } else {
            i = i2 | 16;
        }
        configuration.uiMode = i;
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        ᲇᛲᛲᛳ(contextCreateConfigurationContext);
        return contextCreateConfigurationContext;
    }

    public static Object ᲈᛶᛱᛳ(Object obj, String str) {
        Object obj2;
        if (obj == null || (obj2 = ᲀᛵᛵᲁ(obj, str)) == null) {
            return null;
        }
        return obj2;
    }

    public static String ᛴᛱᛲᛵ(List list) {
        Object next;
        List list2 = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(".jpeg", ".png", ".webp");
        Iterator it = list.iterator();
        loop0: while (true) {
            if (it.hasNext()) {
                next = it.next();
                String str = (String) next;
                if (!list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, (String) it2.next(), true)) {
                            break loop0;
                        }
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        String str2 = (String) next;
        if (str2 == null) {
            return (String) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list);
        }
        return str2;
    }

    public static ArrayList ᛸᛲᛵᲁ(Object obj, String str) {
        ArrayList arrayList = new ArrayList();
        Class cls = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ(str, null, 3);
        if (cls != null) {
            for (Class<?> superclass = obj.getClass(); superclass != null && !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
                Field[] declaredFields = superclass.getDeclaredFields();
                int i = 0;
                while (i < declaredFields.length) {
                    int i2 = i + 1;
                    try {
                        Field field = declaredFields[i];
                        try {
                            field.setAccessible(true);
                            Object obj2 = field.get(obj);
                            if (obj2 != null && cls.isAssignableFrom(obj2.getClass())) {
                                arrayList.add(obj2);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        i = i2;
                    } catch (ArrayIndexOutOfBoundsException e2) {
                        ᛶᲀᲁᛲ.ᲁᛵᲀᛵ(e2.getMessage());
                        return null;
                    }
                }
            }
        }
        return arrayList;
    }

    public static Field ᛸᛳᛱᛷ(Object obj, String str) {
        for (Class<?> superclass = obj.getClass(); superclass != null && !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
            Field[] declaredFields = superclass.getDeclaredFields();
            int i = 0;
            while (i < declaredFields.length) {
                int i2 = i + 1;
                try {
                    Field field = declaredFields[i];
                    Annotation[] declaredAnnotations = field.getDeclaredAnnotations();
                    int i3 = 0;
                    while (i3 < declaredAnnotations.length) {
                        int i4 = i3 + 1;
                        try {
                            Annotation annotation = declaredAnnotations[i3];
                            if (ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation).ᛶᛴᛵᲁ().getName().equals("com.google.gson.annotations.SerializedName")) {
                                try {
                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲇᲈᛷᲈ(annotation), str)) {
                                        field.setAccessible(true);
                                        return field;
                                    }
                                    continue;
                                } catch (Exception e) {
                                    ᛶᛴᛵᲁ.getClass();
                                    ᲈᛴᛱᲇ("get field error", e);
                                }
                            }
                            i3 = i4;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            ᛶᲀᲁᛲ.ᲁᛵᲀᛵ(e2.getMessage());
                            return null;
                        }
                    }
                    i = i2;
                } catch (ArrayIndexOutOfBoundsException e3) {
                    ᛶᲀᲁᛲ.ᲁᛵᲀᛵ(e3.getMessage());
                    return null;
                }
            }
        }
        return null;
    }

    public static Object ᲀᛵᛵᲁ(Object obj, String str) {
        for (Class<?> superclass = obj.getClass(); superclass != null && !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
            Field[] declaredFields = superclass.getDeclaredFields();
            int i = 0;
            while (i < declaredFields.length) {
                int i2 = i + 1;
                try {
                    Field field = declaredFields[i];
                    Annotation[] declaredAnnotations = field.getDeclaredAnnotations();
                    int i3 = 0;
                    while (i3 < declaredAnnotations.length) {
                        int i4 = i3 + 1;
                        try {
                            Annotation annotation = declaredAnnotations[i3];
                            if (ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation).ᛶᛴᛵᲁ().getName().equals("com.google.gson.annotations.SerializedName")) {
                                try {
                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲇᲈᛷᲈ(annotation), str)) {
                                        field.setAccessible(true);
                                        return field.get(obj);
                                    }
                                    continue;
                                } catch (Exception e) {
                                    ᛶᛴᛵᲁ.getClass();
                                    ᲈᛴᛱᲇ("get field error", e);
                                }
                            }
                            i3 = i4;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            ᛶᲀᲁᛲ.ᲁᛵᲀᛵ(e2.getMessage());
                            return null;
                        }
                    }
                    i = i2;
                } catch (ArrayIndexOutOfBoundsException e3) {
                    ᛶᲀᲁᛲ.ᲁᛵᲀᛵ(e3.getMessage());
                    return null;
                }
            }
        }
        return null;
    }

    public static void ᲁᛵᛵᛶ(String str, ᛷᛲᲁᛶ r4) {
        ᛵᲀᛲᲀ r3 = ᛵᲀᛲᲀ.ᲀᛱᛶ(str);
        try {
            try {
                r4.ᲈᛵᲇᛶ();
            } catch (Exception e) {
                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-885292088692736L);
                ᛶᛴᛵᲁ.getClass();
                ᲈᛴᛱᲇ(str2, e);
            }
        } finally {
            r3.ᛴᛸᲁᛷ();
        }
    }

    public static String ᛶᛱᛳᛸ(String str) {
        return ᲁᲇᲁᲈ.ᛲᲁᛷᛶ(MessageDigest.getInstance("MD5").digest(str.getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ)), "", new ᲈᛷᛵᛷ((byte) 0));
    }
}
