package yyds;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛱᛴᛶ extends ᛶᛶᛲᛵ {
    public final Class ᲈᛵᲇᛶ;

    public ᲈᛱᛴᛶ(ᛸᲀᲈᛷ r1, Class cls) {
        super(r1);
        this.ᲈᛵᲇᛶ = cls;
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final ᛶᛶᛲᛵ ᛲᛲᛸᲈ(String str) {
        return this;
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final ᛶᛶᛲᛵ ᛴᛱᛲᛵ(String str) {
        return this;
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final void ᛶᛴᛵᲁ(Object obj, Object obj2) {
        ((List) obj).add(obj2);
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final Object ᛸᛲᛵᲁ() {
        try {
            return this.ᲈᛵᲇᛶ.getConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final Object ᲇᛲᛲᛳ() {
        try {
            return this.ᲈᛵᲇᛶ.getConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final void ᲇᛸᛵᛶ(Object obj, String str, Object obj2) {
        ((Map) obj).put(str, obj2);
    }
}
