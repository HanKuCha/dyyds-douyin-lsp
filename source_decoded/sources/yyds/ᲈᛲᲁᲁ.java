package yyds;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛲᲁᲁ extends ᛲᲁᛵᲈ {
    public static final ᛲᛶᛷᲁ ᲇᛲᛲᛳ = new ᛲᛶᛷᲁ();
    public final Class ᛶᛴᛵᲁ;
    public final ᛲᲀᛱᛵ ᲈᛵᲇᛶ;

    public ᲈᛲᲁᲁ(ᛷᛷᛶᛶ r3, ᛲᲁᛵᲈ r4, Class cls) {
        this.ᲈᛵᲇᛶ = new ᛲᲀᛱᛵ((Object) r3, r4, (Object) cls, (byte) 2);
        this.ᛶᛴᛵᲁ = cls;
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r5, Object obj) throws IOException {
        if (obj == null) {
            r5.ᲇᲈᛱᛵ();
            return;
        }
        r5.ᲇᛲᛲᛳ();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(r5, Array.get(obj, i));
        }
        r5.ᛴᛱᛲᛵ();
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r4) throws IOException {
        if (r4.ᛷᲀᛴᛱ() == 9) {
            r4.ᲀᲈᛳᲁ();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        r4.ᲈᛵᲇᛶ();
        while (r4.ᲇᲈᛱᛵ()) {
            arrayList.add(this.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(r4));
        }
        r4.ᛴᛱᛲᛵ();
        int size = arrayList.size();
        Class cls = this.ᛶᛴᛵᲁ;
        if (!cls.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) cls, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }
}
