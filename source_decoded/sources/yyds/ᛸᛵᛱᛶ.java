package yyds;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᛵᛱᛶ {
    public static final String[] ᛴᛱᛲᛵ;
    public static volatile byte ᛶᛴᛵᲁ;
    public static final boolean ᛸᛲᛵᲁ;
    public static volatile ᛳᛴᲀᲀ ᲇᛸᛵᛶ;
    public static final ᛳᛴᲀᲀ ᲈᛵᲇᛶ = new ᛳᛴᲀᲀ((byte) 1);
    public static final ᛳᛴᲀᲀ ᲇᛲᛲᛳ = new ᛳᛴᲀᲀ((byte) 0);

    static {
        String property;
        try {
            property = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            property = null;
        }
        ᛸᛲᛵᲁ = property != null ? property.equalsIgnoreCase("true") : false;
        ᛴᛱᛲᛵ = new String[]{"2.0"};
    }

    public static void ᛲᛲᛸᲈ(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("Ignoring binding found at [" + ((URL) it.next()) + "]");
        }
        ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    public static void ᛴᛱᛲᛵ(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("No providers were found which is impossible after successful initialization.");
            return;
        }
        if (arrayList.size() > 1) {
            String str = "Actual provider is of type [" + arrayList.get(0) + "]";
            if (ᲁᛴᛸᛱ.ᛲᛲᛸᲈ(2) >= ᲁᛴᛸᛱ.ᛲᛲᛸᲈ(ᲈᛳᛸᛳ.ᲈᛵᲇᛶ)) {
                ᲈᛳᛸᛳ.ᲈᛵᲇᛶ().println("SLF4J(I): ".concat(str));
                return;
            }
            return;
        }
        String str2 = "Connected with provider of type [" + ((ᛳᛴᲀᲀ) arrayList.get(0)).getClass().getName() + "]";
        int i = ᲈᛳᛸᛳ.ᛶᛴᛵᲁ;
        if (ᲁᛴᛸᛱ.ᛲᛲᛸᲈ(1) >= ᲁᛴᛸᛱ.ᛲᛲᛸᲈ(ᲈᛳᛸᛳ.ᲈᛵᲇᛶ)) {
            ᲈᛳᛸᛳ.ᲈᛵᲇᛶ().println("SLF4J(D): ".concat(str2));
        }
    }

    public static ArrayList ᛶᛴᛵᲁ() {
        ArrayList arrayList = new ArrayList();
        final ClassLoader classLoader = ᛸᛵᛱᛶ.class.getClassLoader();
        String property = System.getProperty("slf4j.provider");
        ᛳᛴᲀᲀ r5 = null;
        if (property != null && !property.isEmpty()) {
            try {
                String str = "Attempting to load provider \"" + property + "\" specified via \"slf4j.provider\" system property";
                if (ᲁᛴᛸᛱ.ᛲᛲᛸᲈ(2) >= ᲁᛴᛸᛱ.ᛲᛲᛸᲈ(ᲈᛳᛸᛳ.ᲈᛵᲇᛶ)) {
                    ᲈᛳᛸᛳ.ᲈᛵᲇᛶ().println("SLF4J(I): ".concat(str));
                }
                r5 = (ᛳᛴᲀᲀ) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e) {
                ᲈᛳᛸᛳ.ᛶᛴᛵᲁ("Specified SLF4JServiceProvider (" + property + ") does not implement SLF4JServiceProvider interface", e);
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
                ᲈᛳᛸᛳ.ᛶᛴᛵᲁ("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e2);
            }
        }
        if (r5 != null) {
            arrayList.add(r5);
            return arrayList;
        }
        Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(ᛳᛴᲀᲀ.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: yyds.ᛳᲇᲁᛵ
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(ᛳᛴᲀᲀ.class, classLoader);
            }
        })).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add((ᛳᛴᲀᲀ) it.next());
            } catch (ServiceConfigurationError e3) {
                ᲈᛳᛸᛳ.ᲈᛵᲇᛶ().println("SLF4J(E): ".concat("A service provider failed to instantiate:\n" + e3.getMessage()));
            }
        }
        return arrayList;
    }

    public static final void ᛸᛲᛵᲁ() {
        try {
            ArrayList arrayList = ᛶᛴᛵᲁ();
            ᲁᲈᲁᛶ(arrayList);
            if (arrayList.isEmpty()) {
                ᛶᛴᛵᲁ = (byte) 4;
                ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("No SLF4J providers were found.");
                ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("Defaulting to no-operation (NOP) logger implementation");
                ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader = ᛸᛵᛱᛶ.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e) {
                    ᲈᛳᛸᛳ.ᛶᛴᛵᲁ("Error getting resources from path", e);
                }
                ᛲᛲᛸᲈ(linkedHashSet);
            } else {
                ᲇᛸᛵᛶ = (ᛳᛴᲀᲀ) arrayList.get(0);
                ᲇᛸᛵᛶ.getClass();
                ᲇᛸᛵᛶ.getClass();
                ᛶᛴᛵᲁ = (byte) 3;
                ᛴᛱᛲᛵ(arrayList);
            }
            ᲇᛸᛵᛶ();
            if (ᛶᛴᛵᲁ == 3) {
                try {
                    switch (ᲇᛸᛵᛶ.ᛶᛴᛵᲁ) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            boolean z = false;
                            for (String str : ᛴᛱᛲᛵ) {
                                if ("2.0.99".startsWith(str)) {
                                    z = true;
                                }
                            }
                            if (z) {
                                return;
                            }
                            ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("The requested version 2.0.99 by your slf4j provider is not compatible with " + Arrays.asList(ᛴᛱᛲᛵ).toString());
                            ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                            return;
                        default:
                            throw new UnsupportedOperationException();
                    }
                } catch (Throwable th) {
                    ᲈᛳᛸᛳ.ᛶᛴᛵᲁ("Unexpected problem occurred during version sanity check", th);
                }
            }
        } catch (Exception e2) {
            ᛶᛴᛵᲁ = (byte) 2;
            ᲈᛳᛸᛳ.ᛶᛴᛵᲁ("Failed to instantiate SLF4J LoggerFactory", e2);
            throw new IllegalStateException("Unexpected initialization failure", e2);
        }
    }

    public static void ᲁᲈᲁᛶ(ArrayList arrayList) {
        if (arrayList.size() > 1) {
            ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("Class path contains multiple SLF4J providers.");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("Found provider [" + ((ᛳᛴᲀᲀ) it.next()) + "]");
            }
            ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    public static ᲈᛲᛶᛱ ᲇᛲᛲᛳ(String str) {
        ᛳᛴᲀᲀ r0;
        ᛷᛴᲇ r1;
        if (ᛶᛴᛵᲁ == 0) {
            synchronized (ᛸᛵᛱᛶ.class) {
                if (ᛶᛴᛵᲁ == 0) {
                    ᛶᛴᛵᲁ = (byte) 1;
                    ᛸᛲᛵᲁ();
                }
            }
        }
        byte b = ᛶᛴᛵᲁ;
        if (b == 1) {
            r0 = ᲈᛵᲇᛶ;
        } else {
            if (b == 2) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
                return null;
            }
            if (b == 3) {
                r0 = ᲇᛸᛵᛶ;
            } else {
                if (b != 4) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Unreachable code");
                    return null;
                }
                r0 = ᲇᛲᛲᛳ;
            }
        }
        switch (r0.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r1 = (ᛲᛸᛲᲈ) r0.ᲈᛵᲇᛶ;
                break;
            default:
                r1 = (ᲁᲇᛳᛷ) r0.ᲈᛵᲇᛶ;
                break;
        }
        return r1.ᲇᛸᛵᛶ(str);
    }

    public static void ᲇᛸᛵᛶ() {
        ᛳᛴᲀᲀ r0 = ᲈᛵᲇᛶ;
        synchronized (r0) {
            ((ᲁᲇᛳᛷ) r0.ᲈᛵᲇᛶ).ᛴᛱᛲᛵ = true;
            for (ᲈᲈᲁᛳ r2 : new ArrayList(((ᲁᲇᛳᛷ) r0.ᲈᛵᲇᛶ).ᛲᛲᛸᲈ.values())) {
                r2.ᛲᛲᛸᲈ = ᲇᛲᛲᛳ(r2.ᛴᛱᛲᛵ);
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = ((ᲁᲇᛳᛷ) ᲈᛵᲇᛶ.ᲈᛵᲇᛶ).ᲁᲈᲁᛶ;
        int size = linkedBlockingQueue.size();
        ArrayList<ᲁᛳᲈᛵ> arrayList = new ArrayList(128);
        int i = 0;
        while (linkedBlockingQueue.drainTo(arrayList, 128) != 0) {
            for (ᲁᛳᲈᛵ r6 : arrayList) {
                if (r6 != null) {
                    ᲈᲈᲁᛳ r7 = r6.ᲈᛵᲇᛶ;
                    String str = r7.ᛴᛱᛲᛵ;
                    if (r7.ᛲᛲᛸᲈ == null) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Delegate logger cannot be null at this state.");
                        return;
                    } else if (!(r7.ᛲᛲᛸᲈ instanceof ᲁᛴᲀᛸ)) {
                        if (!r7.ᲇᲈᛱᛵ()) {
                            ᲈᛳᛸᛳ.ᲇᛲᛲᛳ(str);
                        } else if (r7.ᲀᛵᛵᲁ(r6.ᛶᛴᛵᲁ) && r7.ᲇᲈᛱᛵ()) {
                            try {
                                r7.ᛸᛳᛱᛷ.invoke(r7.ᛲᛲᛸᲈ, r6);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i2 = i + 1;
                if (i == 0) {
                    if (r6.ᲈᛵᲇᛶ.ᲇᲈᛱᛵ()) {
                        ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("A number (" + size + ") of logging calls during the initialization phase have been intercepted and are");
                        ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("See also https://www.slf4j.org/codes.html#replay");
                    } else if (!(r6.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ instanceof ᲁᛴᲀᛸ)) {
                        ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("The following set of substitute loggers may have been accessed");
                        ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("during the initialization phase. Logging calls during this");
                        ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("phase were not honored. However, subsequent logging calls to these");
                        ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("loggers will work as normally expected.");
                        ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("See also https://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i = i2;
            }
            arrayList.clear();
        }
        ᲁᲇᛳᛷ r1 = (ᲁᲇᛳᛷ) ᲈᛵᲇᛶ.ᲈᛵᲇᛶ;
        r1.ᛲᛲᛸᲈ.clear();
        r1.ᲁᲈᲁᛶ.clear();
    }

    public static ᲈᛲᛶᛱ ᲈᛵᲇᛶ(Class cls) {
        int i;
        ᲈᛲᛶᛱ r0 = ᲇᛲᛲᛳ(cls.getName());
        if (ᛸᛲᛵᲁ) {
            ᲀᛸᲁᲇ r1 = ᛵᛳᲁᲈ.ᛶᛴᛵᲁ;
            Class cls2 = null;
            if (r1 == null) {
                if (ᛵᛳᲁᲈ.ᲈᛵᲇᛶ) {
                    r1 = null;
                } else {
                    try {
                        r1 = new ᲀᛸᲁᲇ();
                    } catch (SecurityException unused) {
                        r1 = null;
                    }
                    ᛵᛳᲁᲈ.ᛶᛴᛵᲁ = r1;
                    ᛵᛳᲁᲈ.ᲈᛵᲇᛶ = true;
                }
            }
            if (r1 != null) {
                Class[] classContext = r1.getClassContext();
                String name = ᛵᛳᲁᲈ.class.getName();
                int i2 = 0;
                while (i2 < classContext.length && !name.equals(classContext[i2].getName())) {
                    i2++;
                }
                if (i2 >= classContext.length || (i = i2 + 2) >= classContext.length) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
                    return null;
                }
                cls2 = classContext[i];
            }
            if (cls2 != null && !cls2.isAssignableFrom(cls)) {
                ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("Detected logger name mismatch. Given name: \"" + r0.getName() + "\"; computed name: \"" + cls2.getName() + "\".");
                ᲈᛳᛸᛳ.ᲇᛲᛲᛳ("See https://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
            }
        }
        return r0;
    }
}
