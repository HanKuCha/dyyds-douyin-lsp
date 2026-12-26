package yyds;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᛸᛴᛷ {
    public static final LinkedHashMap ᛶᛴᛵᲁ;
    public static final LinkedHashMap ᲈᛵᲇᛶ;

    static {
        ᲇᲀᛶᛲ[] r0 = {new ᲇᲀᛶᛲ("boolean", "Z"), new ᲇᲀᛶᛲ("byte", "B"), new ᲇᲀᛶᛲ("char", "C"), new ᲇᲀᛶᛲ("short", "S"), new ᲇᲀᛶᛲ("int", "I"), new ᲇᲀᛶᛲ("float", "F"), new ᲇᲀᛶᛲ("long", "J"), new ᲇᲀᛶᛲ("double", "D"), new ᲇᲀᛶᛲ("void", "V")};
        int i = ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(9);
        LinkedHashMap linkedHashMap = new LinkedHashMap(i);
        ᛲᲈᛴᛵ.ᛸᛳᛶᲁ(linkedHashMap, r0);
        ᛶᛴᛵᲁ = linkedHashMap;
        ᲇᲀᛶᛲ[] r1 = {new ᲇᲀᛶᛲ("Z", "boolean"), new ᲇᲀᛶᛲ("B", "byte"), new ᲇᲀᛶᛲ("C", "char"), new ᲇᲀᛶᛲ("S", "short"), new ᲇᲀᛶᛲ("I", "int"), new ᲇᲀᛶᛲ("F", "float"), new ᲇᲀᛶᛲ("J", "long"), new ᲇᲀᛶᛲ("D", "double"), new ᲇᲀᛶᛲ("V", "void")};
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(i);
        ᛲᲈᛴᛵ.ᛸᛳᛶᲁ(linkedHashMap2, r1);
        ᲈᛵᲇᛶ = linkedHashMap2;
    }

    public static final String ᛶᛴᛵᲁ(String str) {
        if (str.charAt(0) == '[') {
            return ᛶᛴᛵᲁ(str.substring(1)).concat("[]");
        }
        if (str.length() == 1) {
            String str2 = (String) ᲈᛵᲇᛶ.get(str);
            if (str2 != null) {
                return str2;
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Unknown primitive typeSign: ".concat(str));
            return null;
        }
        if (str.charAt(0) == 'L' && str.charAt(str.length() - 1) == ';') {
            return str.substring(1, str.length() - 1).replace('/', '.');
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Unknown class sign: ".concat(str));
        return null;
    }

    public static final String ᲇᛲᛲᛳ(String str) {
        if (ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str, "[]", false)) {
            return "[".concat(ᲇᛲᛲᛳ(str.substring(0, str.length() - 2)));
        }
        String str2 = (String) ᛶᛴᛵᲁ.get(str);
        return str2 == null ? ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("L", str.replace('.', '/'), ";") : str2;
    }

    public static final String ᲈᛵᲇᛶ(Class cls) {
        if (!cls.isPrimitive()) {
            return cls.isArray() ? "[".concat(ᲈᛵᲇᛶ(cls.getComponentType())) : ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("L", cls.getName().replace('.', '/'), ";");
        }
        if (cls.equals(Boolean.TYPE)) {
            return "Z";
        }
        if (cls.equals(Byte.TYPE)) {
            return "B";
        }
        if (cls.equals(Character.TYPE)) {
            return "C";
        }
        if (cls.equals(Short.TYPE)) {
            return "S";
        }
        if (cls.equals(Integer.TYPE)) {
            return "I";
        }
        if (cls.equals(Float.TYPE)) {
            return "F";
        }
        if (cls.equals(Long.TYPE)) {
            return "J";
        }
        if (cls.equals(Double.TYPE)) {
            return "D";
        }
        if (cls.equals(Void.TYPE)) {
            return "V";
        }
        ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(cls, "Unknown primitive type: ");
        return null;
    }
}
