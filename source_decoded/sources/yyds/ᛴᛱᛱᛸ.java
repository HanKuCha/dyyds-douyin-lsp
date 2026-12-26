package yyds;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛴᛱᛱᛸ {
    public static final ᛳᛴᛱᛸ ᛶᛴᛵᲁ;

    static {
        ᛳᛴᛱᛸ r0;
        try {
            r0 = new ᲈᲁᛷᛳ();
        } catch (ReflectiveOperationException unused) {
            r0 = new ᛴᛸᛵᛲ();
        }
        ᛶᛴᛵᲁ = r0;
    }

    public static void ᛴᛱᛲᛵ(AccessibleObject accessibleObject) {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e) {
            StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("Failed making ", ᛸᛲᛵᲁ(accessibleObject, false), " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.");
            sb.append(ᲇᛸᛵᛶ(e));
            throw new ᲁᛶᲇᛲ(sb.toString(), e);
        }
    }

    public static void ᛶᛴᛵᲁ(AccessibleObject accessibleObject, StringBuilder sb) {
        sb.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i = 0; i < parameterTypes.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(parameterTypes[i].getSimpleName());
        }
        sb.append(')');
    }

    public static String ᛸᛲᛵᲁ(AccessibleObject accessibleObject, boolean z) {
        String str;
        if (accessibleObject instanceof Field) {
            str = "field '" + ᲇᛲᛲᛳ((Field) accessibleObject) + "'";
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb = new StringBuilder(method.getName());
            ᛶᛴᛵᲁ(method, sb);
            str = "method '" + method.getDeclaringClass().getName() + "#" + sb.toString() + "'";
        } else if (accessibleObject instanceof Constructor) {
            str = "constructor '" + ᲈᛵᲇᛶ((Constructor) accessibleObject) + "'";
        } else {
            str = "<unknown AccessibleObject> " + accessibleObject.toString();
        }
        if (!z || !Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public static String ᲇᛲᛲᛳ(Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }

    public static String ᲇᛸᛵᛶ(Exception exc) {
        if (!exc.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
            return "";
        }
        String message = exc.getMessage();
        return "\nSee ".concat("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat((message == null || !message.contains("to module com.google.gson")) ? "reflection-inaccessible" : "reflection-inaccessible-to-module-gson"));
    }

    public static String ᲈᛵᲇᛶ(Constructor constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        ᛶᛴᛵᲁ(constructor, sb);
        return sb.toString();
    }
}
