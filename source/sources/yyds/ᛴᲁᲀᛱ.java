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
import java.security.NoSuchAlgorithmException;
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
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᲁᲀᛱ {
    public static String ᛲᛲᛸᲈ;
    public static ᛳᛳᲁᛲ ᛴᛱᛲᛵ;
    public static final ᛴᲁᲀᛱ ᛶᛴᛵᲁ;
    public static final ConcurrentHashMap ᛷᲈᛸᲀ;
    public static ApplicationInfo ᛸᛲᛵᲁ;
    public static String ᛸᛳᛱᛷ;
    public static final ᛸᛴᲀᲈ ᲀᛵᛵᲁ;
    public static ClassLoader ᲁᲈᲁᛶ;
    public static ApplicationInfo ᲇᛲᛲᛳ;
    public static ᛶᛵᲇᛳ ᲇᛸᛵᛶ;
    public static ModuleMain ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-887847594233856L);
        ᛶᛴᛵᲁ = new ᛴᲁᲀᛱ();
        Executors.newSingleThreadExecutor();
        new AtomicLong(0L);
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888032277827584L);
        Locale locale = Locale.US;
        new SimpleDateFormat(str, locale);
        new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-888079522467840L), locale);
        ᲀᛵᛵᲁ = new ᛸᛴᲀᲈ((byte) 19);
        ᛷᲈᛸᲀ = new ConcurrentHashMap();
    }

    public static String ᛲᛲᛸᲈ(Context context) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-885932038819840L);
        return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
    }

    public static ModuleMainWrapper ᛲᛴᲁᛷ() {
        ModuleMain moduleMain = ᲈᛵᲇᛶ;
        if (moduleMain != null) {
            return moduleMain;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-880683588784128L);
        return null;
    }

    public static void ᛲᲀᛳᛶ(Object obj, String str, Object obj2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-882178237403136L);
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
                ᛸᛴᲈᛳ(obj + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-882204007206912L) + str + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-882277021650944L) + e.getMessage());
            }
        }
    }

    public static void ᛳᲈᲁᛲ(ᲀᛲᲁᛸ r2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881761625575424L);
        r2.ᛶᛴᛵᲁ(null);
    }

    public static String ᛴᛱᛲᛵ(List list) {
        Object next;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-884390145560576L);
        List list2 = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-884420210331648L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-884445980135424L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-884467454971904L));
        Iterator it = list.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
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
        }
        String str2 = (String) next;
        return str2 == null ? (String) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list) : str2;
    }

    public static String ᛵᛷᛶ() {
        String str = ᛸᛳᛱᛷ;
        if (str != null) {
            return str;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881439503028224L);
        return null;
    }

    public static void ᛵᲇᛴᲇ(View view) {
        ᲇᛲᛲᛳ(view != null ? view.getContext() : null);
    }

    public static String ᛶᛱᛳᛸ(String str) throws NoSuchAlgorithmException {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-880653524013056L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-614795048390656L);
        MessageDigest messageDigest = MessageDigest.getInstance(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-614820818194432L));
        byte[] bytes = str.getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-614837998063616L);
        return ᲁᲇᲁᲈ.ᛲᲁᛷᛶ(messageDigest.digest(bytes), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-614898127605760L), new ᲈᛷᛵᛷ((byte) 0));
    }

    public static ApplicationInfo ᛶᛲᲁᲀ() {
        ApplicationInfo applicationInfo = ᛸᛲᛵᲁ;
        if (applicationInfo != null) {
            return applicationInfo;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-880894042181632L);
        return null;
    }

    public static void ᛶᛴᛵᲁ(ᲀᛲᲁᛸ r7) {
        Object objInvoke;
        XposedInterface.Invoker invoker;
        ᛴᲁᲀᛱ r0 = ᛶᛴᛵᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881821755117568L);
        XposedInterface.Chain chain = r7.ᛸᛲᛵᲁ;
        try {
            Executable executable = chain.getExecutable();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881851819888640L);
            int i = 0;
            if (executable instanceof Method) {
                r0.getClass();
                invoker = ᛲᛴᲁᛷ().getInvoker((Method) executable);
            } else {
                if (!(executable instanceof Constructor)) {
                    String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881933424267264L).concat(executable.getClass().getName());
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (strConcat.length() != 0) {
                        int length = strConcat.length();
                        while (i < length) {
                            int i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring = strConcat.substring(i, i2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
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
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-882062273286144L) + th2.getMessage();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            r0.getClass();
            ᲈᛴᛱᲇ(str, th2);
        }
    }

    public static File ᛷᲈᛸᲀ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-884712268107776L);
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String str2 = (String) ᛷᛸᛵᛴ.ᲀᛴᛱᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[110]);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-884742332878848L);
        }
        return new File(ᛷᛶᲈᛳ.ᛲᛶᲀᲀ(str2, '/') + '/' + ᛷᛶᲈᛳ.ᛷᛵᲈᛱ(str, '/'));
    }

    public static ArrayList ᛸᛲᛵᲁ(Object obj, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-886975715872768L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-886992895741952L);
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
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-886554809077760L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-886571988946944L);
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
                            if (ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation).ᛶᛴᛵᲁ().getName().equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-886636413456384L))) {
                                try {
                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲇᲈᛷᲈ(annotation), str)) {
                                        field.setAccessible(true);
                                        return field;
                                    }
                                    continue;
                                } catch (Exception e) {
                                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-886821097050112L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛶᛴᛵᲁ.getClass();
                                    ᲈᛴᛱᲇ(str2, e);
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

    public static String ᛸᛳᛶᲁ(Object obj, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-882444525375488L);
        Object obj2 = ᲇᲈᛱᛵ(obj, str);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return null;
    }

    public static void ᛸᛴᲈᛳ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-883685770924032L);
        ᲈᛴᛱᲇ(str, null);
    }

    public static Object ᲀᛵᛵᲁ(Object obj, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-886219801628672L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-886236981497856L);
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
                            if (ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation).ᛶᛴᛵᲁ().getName().equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-886301406007296L))) {
                                try {
                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲇᲈᛷᲈ(annotation), str)) {
                                        field.setAccessible(true);
                                        return field.get(obj);
                                    }
                                    continue;
                                } catch (Exception e) {
                                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-886486089601024L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛶᛴᛵᲁ.getClass();
                                    ᲈᛴᛱᲇ(str2, e);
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

    public static ClassLoader ᲁᛱᲇᛳ() {
        ClassLoader classLoader = ᲁᲈᲁᛶ;
        if (classLoader != null) {
            return classLoader;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881336423813120L);
        return null;
    }

    public static void ᲁᛵᛵᛶ(String str, ᛷᛲᲁᛶ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-885231959150592L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-885266318888960L);
        ᛵᲀᛲᲀ r3 = ᛵᲀᛲᲀ.ᲀᛱᛶ(str);
        try {
            try {
                r4.ᲈᛵᲇᛶ();
            } catch (Exception e) {
                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-885292088692736L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛶᛴᛵᲁ.getClass();
                ᲈᛴᛱᲇ(str2, e);
            }
        } finally {
            r3.ᛴᛸᲁᛷ();
        }
    }

    public static Object ᲁᛵᲀᛵ(Object obj, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-886065182806016L);
        if (obj == null) {
            return null;
        }
        return ᲀᛵᛵᲁ(obj, str);
    }

    public static String ᲁᲈᛳᛸ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-884819642290176L);
        String absolutePath = ᛷᲈᛸᲀ(str).getAbsolutePath();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-884849707061248L);
        return absolutePath;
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
            ᛸᛴᲈᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-882526129754112L));
            return false;
        }
        ApplicationInfo applicationInfo = ᲇᛲᛲᛳ;
        if (applicationInfo == null) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-880765193162752L);
            applicationInfo = null;
        }
        String str = applicationInfo.sourceDir;
        try {
            Resources resources = context.getResources();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-882723698249728L);
            AssetManager assets = resources.getAssets();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-882801007661056L);
            try {
                return ᲀᛵᛵᲁ.ᲁᲈᲁᛶ(assets, new ᛱᛴᛴᛵ(assets, str, resources, (byte) 11));
            } catch (Exception e) {
                ᲈᛴᛱᲇ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-883166079881216L) + context.getClass().getName() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-883333583605760L) + Integer.toHexString(System.identityHashCode(resources)) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-883389418180608L) + Integer.toHexString(System.identityHashCode(assets)) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-883432367853568L) + str + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-883492497395712L) + Integer.toHexString(1712062559), e);
                return false;
            }
        } catch (Exception e2) {
            ᲈᛴᛱᲇ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-882865432170496L) + context.getClass().getName() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-883105950339072L) + str, e2);
            return false;
        }
    }

    public static Object ᲇᛸᛵᛶ(Object obj, String str) throws IllegalAccessException {
        int i = 0;
        if (obj == null) {
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-885966398558208L);
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str2, -940568317792256L) != 0) {
                int length = str2.length();
                while (i < length) {
                    int i2 = i + 2000;
                    if (i2 > length) {
                        i2 = length;
                    }
                    String strSubstring = str2.substring(i, i2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881125970415616L);
                r4 = null;
            }
            classLoader = r4.getDefaultClassLoader();
        }
        return r3.ᲈᛵᲇᛶ(classLoader, null);
    }

    public static Object ᲇᲈᛱᛵ(Object obj, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-882311381389312L);
        if (obj != null) {
            try {
                int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r1 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                ((ᛷᛵᲁᛶ) r1.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᲈᛳᛳᛲ r2 = r1.ᛵᲇᛴᲇ();
                r2.ᛸᛲᛵᲁ();
                r2.ᲈᛵᲇᛶ = str;
                ᲀᛱᲀᲈ r3 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2.ᛶᛴᛵᲁ());
                Object obj2 = r3 != null ? r3.ᛶᲈᛸ() : null;
                if (obj2 != null) {
                    return obj2;
                }
            } catch (Exception e) {
                ᛸᛴᲈᛳ(obj + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-882337151193088L) + str + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-882410165637120L) + e.getMessage());
                return null;
            }
        }
        return null;
    }

    public static String ᲇᲈᛷᲈ(Annotation annotation) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Class cls = ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation).ᛶᛴᛵᲁ();
        ConcurrentHashMap concurrentHashMap = ᛷᲈᛸᲀ;
        Method method = (Method) concurrentHashMap.get(cls);
        if (method == null) {
            method = cls.getMethod(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-886194031824896L), null);
            concurrentHashMap.put(cls, method);
        }
        Object objInvoke = method.invoke(annotation, null);
        if (objInvoke instanceof String) {
            return (String) objInvoke;
        }
        return null;
    }

    public static void ᲈᛴᛱᲇ(String str, Throwable th) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-883720130662400L);
        if (th == null) {
            ᛲᛴᲁᛷ().log(4, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-883754490400768L), str);
        } else {
            ᛲᛴᲁᛷ().log(4, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-883780260204544L), str, th);
        }
    }

    public static Context ᲈᛵᲇᛶ(Context context, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-885115995033600L);
        ᲇᛲᛲᛳ(context);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        int i = configuration.uiMode & (-49);
        configuration.uiMode = z ? i | 32 : i | 16;
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        ᲇᛲᛲᛳ(contextCreateConfigurationContext);
        return contextCreateConfigurationContext;
    }

    public static Object ᲈᛶᛱᛳ(Object obj, String str) {
        Object obj2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-886129607315456L);
        if (obj == null || (obj2 = ᲀᛵᛵᲁ(obj, str)) == null) {
            return null;
        }
        return obj2;
    }
}
