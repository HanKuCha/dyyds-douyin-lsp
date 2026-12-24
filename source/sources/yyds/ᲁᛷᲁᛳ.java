package yyds;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import org.luckypray.dexkit.util.NativeReflect;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛷᲁᛳ implements ᛴᛳᲈᛲ {
    public final String ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final ArrayList ᲇᛲᛲᛳ;
    public final ᛷᲀᛲᛶ ᲇᛸᛵᛶ = new ᛷᲀᛲᛶ(new ᛸᲇᛷᛶ((Object) this, (byte) 4));
    public final String ᲈᛵᲇᛶ;

    public ᲁᛷᲁᛳ(String str) {
        int i;
        char cCharAt;
        int i2 = 0;
        int i3 = ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(str, "->", 0, false, 6);
        int i4 = ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(str, "(", i3 + 1, false, 4);
        int i5 = i4 + 1;
        int i6 = ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(str, ")", i5, false, 4);
        if (i3 == -1 || i4 == -1 || i6 == -1) {
            throw new IllegalAccessError("not method descriptor: ".concat(str));
        }
        this.ᛶᛴᛵᲁ = ᛱᛸᛴᛷ.ᛶᛴᛵᲁ(str.substring(0, i3));
        this.ᲈᛵᲇᛶ = str.substring(i3 + 2, i4);
        String strSubstring = str.substring(i5, i6);
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            i = i2;
            while (true) {
                if (i2 >= strSubstring.length()) {
                    break loop0;
                }
                cCharAt = strSubstring.charAt(i2);
                i2 = cCharAt == '[' ? i2 + 1 : i2;
            }
            if (cCharAt == 'L') {
                i2 = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(strSubstring, ';', i2, 4);
            }
            i2++;
            arrayList.add(ᛱᛸᛴᛷ.ᛶᛴᛵᲁ(strSubstring.substring(i, i2)));
        }
        if (i != i2) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Unknown signString: ".concat(strSubstring));
            throw null;
        }
        this.ᲇᛲᛲᛳ = arrayList;
        this.ᛸᛲᛵᲁ = ᛱᛸᛴᛷ.ᛶᛴᛵᲁ(str.substring(i6 + 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲁᛷᲁᛳ)) {
            return false;
        }
        ᲁᛷᲁᛳ r3 = (ᲁᛷᲁᛳ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r3.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛸᛲᛵᲁ.hashCode() + (this.ᲇᛲᛲᛳ.hashCode() * 31) + (this.ᲈᛵᲇᛶ.hashCode() * 31) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        return ᛱᛸᛴᛷ.ᲇᛲᛲᛳ(this.ᛶᛴᛵᲁ) + "->" + this.ᲈᛵᲇᛶ + ((String) this.ᲇᛸᛵᛶ.getValue());
    }

    public final Constructor ᛶᛴᛵᲁ(ClassLoader classLoader) throws NoSuchMethodException {
        Object obj;
        ᛷᲀᛲᛶ r0 = this.ᲇᛸᛵᛶ;
        ᛶᛴᛲᲀ r1 = ᲇᲀᲀᛲ.ᛶᛴᛵᲁ;
        if (!ᛸᛲᛵᲁ()) {
            throw new IllegalArgumentException((this + " not a constructor").toString());
        }
        Class cls = ᲇᲀᲀᛲ.ᛶᛴᛵᲁ(classLoader, this.ᛶᛴᛵᲁ);
        Object obj2 = ᲇᲀᲀᛲ.ᲈᛵᲇᛶ(classLoader, this.ᲇᛲᛲᛳ);
        Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
        if (th != null) {
            NoSuchMethodException noSuchMethodException = new NoSuchMethodException("Constructor " + this + " not available: parameter type(s) missing");
            noSuchMethodException.initCause(th);
            throw noSuchMethodException;
        }
        Class[] clsArr = (Class[]) obj2;
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
            declaredConstructor.setAccessible(true);
            obj = declaredConstructor;
        } catch (Throwable th2) {
            obj = new ᛴᲇᛴᛶ(th2);
        }
        boolean z = obj instanceof ᛴᲇᛴᛶ;
        Object obj3 = obj;
        if (z) {
            obj3 = null;
        }
        Constructor constructor = (Constructor) obj3;
        if (constructor != null) {
            return constructor;
        }
        try {
            for (Constructor<?> constructor2 : cls.getDeclaredConstructors()) {
                String str = (String) r0.getValue();
                LinkedHashMap linkedHashMap = ᛱᛸᛴᛷ.ᛶᛴᛵᲁ;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, "(" + ᲁᲇᲁᲈ.ᲀᛷᛲᲈ(constructor2.getParameterTypes(), ᲀᛷᛱᲁ.ᲇᲈᛱᛵ, 30) + ")V")) {
                    constructor2.setAccessible(true);
                    return constructor2;
                }
            }
        } catch (Throwable unused) {
        }
        Member reflectedMethod = NativeReflect.getReflectedMethod(cls, this.ᲈᛵᲇᛶ, (String) r0.getValue(), Boolean.FALSE);
        if (reflectedMethod != null) {
            Constructor constructor3 = (Constructor) reflectedMethod;
            constructor3.setAccessible(true);
            return constructor3;
        }
        throw new NoSuchMethodException("Constructor " + this + " not found");
    }

    public final boolean ᛸᛲᛵᲁ() {
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, "<init>");
    }

    public final Method ᲈᛵᲇᛶ(ClassLoader classLoader, Boolean bool) {
        Object obj;
        ᛷᲀᛲᛶ r5;
        Object obj2;
        ᛶᛴᛲᲀ r2 = ᲇᲀᲀᛲ.ᛶᛴᛵᲁ;
        String str = this.ᲈᛵᲇᛶ;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, "<clinit>") || ᛸᛲᛵᲁ()) {
            throw new IllegalArgumentException((this + " not a method").toString());
        }
        Class cls = ᲇᲀᲀᛲ.ᛶᛴᛵᲁ(classLoader, this.ᛶᛴᛵᲁ);
        Object obj3 = ᲇᲀᲀᛲ.ᲈᛵᲇᛶ(classLoader, this.ᲇᛲᛲᛳ);
        Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj3);
        if (th != null) {
            NoSuchMethodException noSuchMethodException = new NoSuchMethodException("Method " + this + " not available: parameter type(s) missing");
            noSuchMethodException.initCause(th);
            throw noSuchMethodException;
        }
        Class[] clsArr = (Class[]) obj3;
        try {
            obj = ᲇᲀᲀᛲ.ᛶᛴᛵᲁ(classLoader, this.ᛸᛲᛵᲁ);
        } catch (Throwable th2) {
            obj = new ᛴᲇᛴᛶ(th2);
        }
        Throwable th3 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th3 != null) {
            NoSuchMethodException noSuchMethodException2 = new NoSuchMethodException("Method " + this + " not available: return type missing");
            noSuchMethodException2.initCause(th3);
            throw noSuchMethodException2;
        }
        Class cls2 = (Class) obj;
        for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
                declaredMethod.setAccessible(true);
                obj2 = declaredMethod;
            } catch (Throwable th4) {
                obj2 = new ᛴᲇᛴᛶ(th4);
            }
            boolean z = obj2 instanceof ᛴᲇᛴᛶ;
            Object obj4 = obj2;
            if (z) {
                obj4 = null;
            }
            Method method = (Method) obj4;
            if (method != null && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method.getReturnType(), cls2)) {
                return method;
            }
        }
        Class superclass2 = cls;
        while (true) {
            r5 = this.ᲇᛸᛵᛶ;
            if (superclass2 == null) {
                break;
            }
            try {
                for (Method method2 : superclass2.getDeclaredMethods()) {
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method2.getName(), str)) {
                        String str2 = (String) r5.getValue();
                        LinkedHashMap linkedHashMap = ᛱᛸᛴᛷ.ᛶᛴᛵᲁ;
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str2, "(" + ᲁᲇᲁᲈ.ᲀᛷᛲᲈ(method2.getParameterTypes(), ᲀᛷᛱᲁ.ᛵᛷᛶ, 30) + ")" + ᛱᛸᛴᛷ.ᲈᛵᲇᛶ(method2.getReturnType()))) {
                            method2.setAccessible(true);
                            return method2;
                        }
                    }
                }
                superclass2 = superclass2.getSuperclass();
            } catch (Throwable unused) {
            }
        }
        Member reflectedMethod = NativeReflect.getReflectedMethod(cls, str, (String) r5.getValue(), bool);
        if (reflectedMethod != null) {
            Method method3 = (Method) reflectedMethod;
            method3.setAccessible(true);
            return method3;
        }
        throw new NoSuchMethodException("Method " + this + " not found");
    }
}
