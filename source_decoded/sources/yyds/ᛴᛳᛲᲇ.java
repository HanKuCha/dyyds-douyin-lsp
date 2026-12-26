package yyds;

import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛳᛲᲇ {
    public static final String ᲁᲈᲁᛶ = ᛷᲀᛲ.ᲇᛸᛵᛶ(ᛲᲁᛱᛷ.class);
    public final HashMap ᛲᛲᛸᲈ = new HashMap();
    public final String ᛴᛱᛲᛵ;
    public final ᲈᲇᛳᛴ[] ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final ᛱᛲᲇᲈ ᲈᛵᲇᛶ;

    public ᛴᛳᛲᲇ(Class cls, ᲈᲇᛳᛴ[] r3, ᛱᛲᲇᲈ r4) {
        String strConcat;
        this.ᛶᛴᛵᲁ = r3;
        this.ᲈᛵᲇᛶ = r4;
        String name = cls.getName();
        this.ᲇᛲᛲᛳ = name;
        if (name.startsWith("java.")) {
            strConcat = ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("net.minidev.asm.", name, "AccAccess");
            this.ᛸᛲᛵᲁ = strConcat;
        } else {
            strConcat = name.concat("AccAccess");
            this.ᛸᛲᛵᲁ = strConcat;
        }
        this.ᲇᛸᛵᛶ = strConcat.replace('.', '/');
        this.ᛴᛱᛲᛵ = name.replace('.', '/');
    }

    public static void ᛶᛴᛵᲁ(ᛵᛸᛳᛸ r5, int i, ᲇᲈᲁᛱ r7) {
        r5.ᲈᛴᛱᲇ(21, 2);
        if (i == 0) {
            r5.ᛶᛲᲁᲀ(154, r7);
            return;
        }
        if (i == 1) {
            r5.ᲀᛵᛵᲁ(4);
            r5.ᛶᛲᲁᲀ(160, r7);
            return;
        }
        if (i == 2) {
            r5.ᲀᛵᛵᲁ(5);
            r5.ᛶᛲᲁᲀ(160, r7);
            return;
        }
        if (i == 3) {
            r5.ᲀᛵᛵᲁ(6);
            r5.ᛶᛲᲁᲀ(160, r7);
            return;
        }
        if (i == 4) {
            r5.ᲀᛵᛵᲁ(7);
            r5.ᛶᛲᲁᲀ(160, r7);
        } else if (i == 5) {
            r5.ᲀᛵᛵᲁ(8);
            r5.ᛶᛲᲁᲀ(160, r7);
        } else {
            if (i < 6) {
                throw new RuntimeException("non supported negative values");
            }
            r5.ᲁᲈᛳᛸ(16, i);
            r5.ᛶᛲᲁᲀ(160, r7);
        }
    }

    public final void ᛸᛲᛵᲁ(ᛵᛸᛳᛸ r11) {
        String str = ᛷᲀᛲ.ᲇᛸᛵᛶ(NoSuchFieldException.class);
        r11.ᛸᛴᲈᛳ(187, str);
        r11.ᲀᛵᛵᲁ(89);
        r11.ᛲᛴᲁᛷ("mapping " + this.ᲇᛲᛲᛳ + " failed to map field:");
        r11.ᲈᛴᛱᲇ(25, 2);
        r11.ᲁᛵᲀᛵ(182, "java/lang/String", "concat", "(Ljava/lang/String;)Ljava/lang/String;", false);
        r11.ᲁᛵᲀᛵ(183, str, "<init>", "(Ljava/lang/String;)V", false);
        r11.ᲀᛵᛵᲁ(191);
    }

    public final void ᲇᛲᛲᛳ(ᛵᛸᛳᛸ r8) {
        String str = ᛷᲀᛲ.ᲇᛸᛵᛶ(NoSuchFieldException.class);
        r8.ᛸᛴᲈᛳ(187, str);
        r8.ᲀᛵᛵᲁ(89);
        r8.ᛲᛴᲁᛷ("mapping " + this.ᲇᛲᛲᛳ + " failed to map field:");
        r8.ᲈᛴᛱᲇ(21, 2);
        r8.ᲁᛵᲀᛵ(184, "java/lang/Integer", "toString", "(I)Ljava/lang/String;", false);
        r8.ᲁᛵᲀᛵ(182, "java/lang/String", "concat", "(Ljava/lang/String;)Ljava/lang/String;", false);
        r8.ᲁᛵᲀᛵ(183, str, "<init>", "(Ljava/lang/String;)V", false);
        r8.ᲀᛵᛵᲁ(191);
    }

    public final void ᲈᛵᲇᛶ(ᛵᛸᛳᛸ r19, ᲈᲇᛳᛴ r20) {
        ᛵᛸᛳᛸ r1 = r19;
        r1.ᲈᛴᛱᲇ(25, 1);
        String str = this.ᛴᛱᛲᛵ;
        r1.ᛸᛴᲈᛳ(192, str);
        r1.ᲈᛴᛱᲇ(25, 3);
        Class cls = r20.ᛸᛲᛵᲁ;
        Method method = r20.ᲈᛵᲇᛶ;
        ᛷᲀᛲ r14 = ᛷᲀᛲ.ᛲᛲᛸᲈ(cls);
        Class cls2 = r20.ᛸᛲᛵᲁ;
        String str2 = ᛷᲀᛲ.ᲇᛸᛵᛶ(cls2);
        Method method2 = (Method) this.ᛲᛲᛸᲈ.get(cls2);
        if (method2 != null) {
            r1.ᲁᛵᲀᛵ(184, ᛷᲀᛲ.ᲇᛸᛵᛶ(method2.getDeclaringClass()), method2.getName(), ᛷᲀᛲ.ᛴᛱᛲᛵ(method2), false);
        } else if (cls2.isEnum()) {
            ᲇᲈᲁᛱ r2 = new ᲇᲈᲁᛱ();
            r1.ᛶᛲᲁᲀ(198, r2);
            r1.ᲈᛴᛱᲇ(25, 3);
            r1.ᲁᛵᲀᛵ(182, "java/lang/Object", "toString", "()Ljava/lang/String;", false);
            r1 = r19;
            r1.ᲁᛵᲀᛵ(184, str2, "valueOf", ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("(Ljava/lang/String;)L", str2, ";"), false);
            r1.ᲈᛴᛱᲇ(58, 3);
            r1.ᲁᛱᲇᛳ(r2);
            r1.ᛴᛱᛲᛵ(3, 0, 0, null, null);
            r1.ᲈᛴᛱᲇ(25, 1);
            r1.ᛸᛴᲈᛳ(192, str);
            r1.ᲈᛴᛱᲇ(25, 3);
            r1.ᛸᛴᲈᛳ(192, str2);
        } else if (cls2.equals(String.class)) {
            ᲇᲈᲁᛱ r10 = new ᲇᲈᲁᛱ();
            r1.ᛶᛲᲁᲀ(198, r10);
            r1.ᲈᛴᛱᲇ(25, 3);
            r1.ᲁᛵᲀᛵ(182, "java/lang/Object", "toString", "()Ljava/lang/String;", false);
            r1.ᲈᛴᛱᲇ(58, 3);
            r1.ᲁᛱᲇᛳ(r10);
            r1.ᛴᛱᛲᛵ(3, 0, 0, null, null);
            r1.ᲈᛴᛱᲇ(25, 1);
            r1.ᛸᛴᲈᛳ(192, str);
            r1.ᲈᛴᛱᲇ(25, 3);
            r1.ᛸᛴᲈᛳ(192, str2);
        } else {
            r1.ᛸᛴᲈᛳ(192, str2);
        }
        if ((method == null && r20.ᲇᛲᛲᛳ == null) || method == null) {
            r1.ᲇᛸᛵᛶ(181, str, r20.ᲇᛸᛵᛶ, r14.ᛸᛲᛵᲁ());
        } else {
            String str3 = ᛷᲀᛲ.ᛴᛱᛲᛵ(method);
            r19.ᲁᛵᲀᛵ(182, this.ᛴᛱᛲᛵ, method.getName(), str3, false);
            r1 = r19;
        }
        r1.ᲀᛵᛵᲁ(177);
    }
}
