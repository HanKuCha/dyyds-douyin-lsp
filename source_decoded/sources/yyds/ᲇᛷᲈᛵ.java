package yyds;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᛷᲈᛵ extends ᛲᲁᛵᲈ {
    public final ᲇᛴᛵ ᛶᛴᛵᲁ;

    public ᲇᛷᲈᛵ(ᲇᛴᛵ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public void ᛴᛱᛲᛵ(Object obj, ᛳᛷᛳᛱ r3, ᛵᛳᛲᛸ r4) throws IllegalAccessException {
        Field field = r4.ᲈᛵᲇᛶ;
        Object obj2 = r4.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ(r3);
        if (obj2 == null && r4.ᛲᛲᛸᲈ) {
            return;
        }
        if (r4.ᲁᲈᲁᛶ) {
            throw new ᲁᛶᲇᛲ("Cannot set value of 'static final' ".concat(ᛴᛱᛱᛸ.ᛸᛲᛵᲁ(field, false)));
        }
        field.set(obj, obj2);
    }

    public abstract Object ᛸᛲᛵᲁ();

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r2, Object obj) throws IOException {
        if (obj == null) {
            r2.ᲇᲈᛱᛵ();
            return;
        }
        r2.ᛸᛲᛵᲁ();
        try {
            Iterator it = this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ.iterator();
            while (it.hasNext()) {
                ((ᛵᛳᛲᛸ) it.next()).ᛶᛴᛵᲁ(r2, obj);
            }
            r2.ᲀᛵᛵᲁ();
        } catch (IllegalAccessException e) {
            ᛳᛴᛱᛸ r3 = ᛴᛱᛱᛸ.ᛶᛴᛵᲁ;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.14.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        }
    }

    public Object ᲇᛸᛵᛶ(Object obj) {
        return obj;
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r4) throws IOException {
        if (r4.ᛷᲀᛴᛱ() == 9) {
            r4.ᲀᲈᛳᲁ();
            return null;
        }
        Object obj = ᛸᛲᛵᲁ();
        Map map = this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
        try {
            r4.ᲇᛲᛲᛳ();
            while (r4.ᲇᲈᛱᛵ()) {
                ᛵᛳᛲᛸ r2 = (ᛵᛳᛲᛸ) map.get(r4.ᛱᛸᛷᛸ());
                if (r2 == null) {
                    r4.ᛴᛸᲁᛷ();
                } else {
                    ᛴᛱᛲᛵ(obj, r4, r2);
                }
            }
            r4.ᲀᛵᛵᲁ();
            return ᲇᛸᛵᛶ(obj);
        } catch (IllegalAccessException e) {
            ᛳᛴᛱᛸ r5 = ᛴᛱᛱᛸ.ᛶᛴᛵᲁ;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.14.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        } catch (IllegalStateException e2) {
            throw new ᲁᛶᲇᛲ(e2);
        }
    }
}
