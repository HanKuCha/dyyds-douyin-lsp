package yyds;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᲁᲇᛵ {
    public static volatile boolean ᛶᛴᛵᲁ = true;

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean ᛶᛴᛵᲁ(Member member) {
        Object objValueOf;
        boolean zBooleanValue;
        AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
        if (accessibleObject == null) {
            return false;
        }
        if (ᛶᛴᛵᲁ) {
            try {
                objValueOf = Boolean.valueOf(accessibleObject.trySetAccessible());
            } catch (Throwable th) {
                objValueOf = new ᛴᲇᛴᛶ(th);
            }
            if (ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objValueOf) != null) {
                ᛶᛴᛵᲁ = false;
                objValueOf = Boolean.valueOf(ᲈᛵᲇᛶ(accessibleObject));
            }
            zBooleanValue = ((Boolean) objValueOf).booleanValue();
        } else {
            zBooleanValue = ᲈᛵᲇᛶ(accessibleObject);
        }
        return zBooleanValue;
    }

    public static final boolean ᲈᛵᲇᛶ(AccessibleObject accessibleObject) {
        Object obj;
        try {
            if (!accessibleObject.isAccessible()) {
                accessibleObject.setAccessible(true);
            }
            obj = Boolean.TRUE;
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        Object obj2 = Boolean.FALSE;
        if (obj instanceof ᛴᲇᛴᛶ) {
            obj = obj2;
        }
        return ((Boolean) obj).booleanValue();
    }
}
