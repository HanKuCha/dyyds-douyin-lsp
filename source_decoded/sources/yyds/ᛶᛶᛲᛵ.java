package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛶᛲᛵ {
    public final ᛸᲀᲈᛷ ᛶᛴᛵᲁ;

    public ᛶᛶᛲᛵ(ᛸᲀᲈᛷ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public ᛶᛶᛲᛵ ᛲᛲᛸᲈ(String str) {
        throw new RuntimeException("Invalid or non Implemented status startObject(String key) in " + getClass() + " key=" + str);
    }

    public ᛶᛶᛲᛵ ᛴᛱᛲᛵ(String str) {
        throw new RuntimeException("Invalid or non Implemented status startArray in " + getClass() + " key=" + str);
    }

    public void ᛶᛴᛵᲁ(Object obj, Object obj2) {
        throw new RuntimeException("Invalid or non Implemented status addValue(Object current, Object value) in " + getClass());
    }

    public Object ᛸᛲᛵᲁ() {
        throw new RuntimeException("Invalid or non Implemented status createObject() in " + getClass());
    }

    public Object ᲇᛲᛲᛳ() {
        throw new RuntimeException("Invalid or non Implemented status createArray() in " + getClass());
    }

    public void ᲇᛸᛵᛶ(Object obj, String str, Object obj2) {
        throw new RuntimeException("Invalid or non Implemented status setValue in " + getClass() + " key=" + str);
    }

    public Object ᲈᛵᲇᛶ(Object obj) {
        return obj;
    }
}
