package yyds;

import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᲇᛱ extends ᛲᲁᛵᲈ {
    public static final ᲀᛶᛶᛴ ᛸᛲᛵᲁ = new ᲀᛶᛶᛴ();
    public final HashMap ᛶᛴᛵᲁ;
    public final HashMap ᲇᛲᛲᛳ;
    public final HashMap ᲈᛵᲇᛶ;

    public ᛳᛶᲇᛱ(Class cls) {
        try {
            Field[] declaredFields = cls.getDeclaredFields();
            int i = 0;
            for (Field field : declaredFields) {
                if (field.isEnumConstant()) {
                    declaredFields[i] = field;
                    i++;
                }
            }
            Field[] fieldArr = (Field[]) Arrays.copyOf(declaredFields, i);
            int iCeil = (int) Math.ceil(i / 0.75f);
            this.ᛶᛴᛵᲁ = new HashMap(iCeil);
            this.ᲈᛵᲇᛶ = new HashMap(iCeil);
            this.ᲇᛲᛲᛳ = new HashMap(iCeil);
            AccessibleObject.setAccessible(fieldArr, true);
            for (Field field2 : fieldArr) {
                Enum r4 = (Enum) field2.get(null);
                String strName = r4.name();
                String string = r4.toString();
                ᛲᛱᲀᛲ r3 = (ᛲᛱᲀᛲ) field2.getAnnotation(ᛲᛱᲀᛲ.class);
                if (r3 != null) {
                    strName = r3.value();
                    for (String str : r3.alternate()) {
                        this.ᛶᛴᛵᲁ.put(str, r4);
                    }
                }
                this.ᛶᛴᛵᲁ.put(strName, r4);
                this.ᲈᛵᲇᛶ.put(string, r4);
                this.ᲇᛲᛲᛳ.put(r4, strName);
            }
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) throws IOException {
        Enum r2 = (Enum) obj;
        r1.ᲇᲀᛴᛸ(r2 == null ? null : (String) this.ᲇᛲᛲᛳ.get(r2));
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r3) throws IOException {
        if (r3.ᛷᲀᛴᛱ() == 9) {
            r3.ᲀᲈᛳᲁ();
            return null;
        }
        String str = r3.ᛵᛸᛵᛴ();
        Enum r0 = (Enum) this.ᛶᛴᛵᲁ.get(str);
        return r0 == null ? (Enum) this.ᲈᛵᲇᛶ.get(str) : r0;
    }
}
