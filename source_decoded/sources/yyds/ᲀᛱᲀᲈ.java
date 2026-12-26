package yyds;

import java.lang.reflect.Field;
import java.lang.reflect.Member;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛱᲀᲈ extends ᛴᲁᛱᲇ {
    public final Field ᲇᛸᛵᛶ;

    public ᲀᛱᲀᲈ(Field field) {
        this.ᲇᛸᛵᛶ = field;
    }

    public final Object ᛵᛸᛵᛴ() {
        Object obj;
        try {
            ᛶᛱᛳᛸ();
            obj = this.ᲇᛸᛵᛶ.get(this.ᛸᛲᛵᲁ);
            if (obj == null) {
                obj = null;
            }
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        if (obj instanceof ᛴᲇᛴᛶ) {
            return null;
        }
        return obj;
    }

    public final Object ᛶᲈᛸ() {
        Object obj;
        try {
            ᛶᛱᛳᛸ();
            obj = this.ᲇᛸᛵᛶ.get(this.ᛸᛲᛵᲁ);
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        if (obj instanceof ᛴᲇᛴᛶ) {
            return null;
        }
        return obj;
    }

    @Override // yyds.ᛳᲁᛲᲁ
    public final Member ᲇᲈᛱᛵ() {
        return this.ᲇᛸᛵᛶ;
    }
}
