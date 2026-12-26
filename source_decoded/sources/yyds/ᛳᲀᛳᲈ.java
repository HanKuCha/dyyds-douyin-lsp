package yyds;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲀᛳᲈ extends ᛷᲈᛱᲇ {
    public final String ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;
    public List ᲁᲈᲁᛶ;

    public ᛳᲀᛳᲈ(String str, ArrayList arrayList) {
        this.ᛲᛲᛸᲈ = str + ((arrayList == null || arrayList.size() <= 0) ? "()" : "(...)");
        if (str != null) {
            this.ᛴᛱᛲᛵ = str;
            this.ᲁᲈᲁᛶ = arrayList;
        } else {
            this.ᛴᛱᛲᛵ = null;
            this.ᲁᲈᲁᛶ = null;
        }
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final boolean ᛲᛲᛸᲈ() {
        return true;
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final void ᛶᛴᛵᲁ(String str, ᲈᲇᲁᛴ r4, Object obj, ᛱᛵᛵᛵ r6) {
        ᛷᛷᛴᲈ r3 = r6.ᛶᛴᛵᲁ;
        Map map = ᛵᲈᛳ.ᛶᛴᛵᲁ;
        String str2 = this.ᛴᛱᛲᛵ;
        Class cls = (Class) map.get(str2);
        if (cls == null) {
            throw new ᲁᛸᲇᛶ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Function with name: ", str2, " does not exist."));
        }
        try {
            if (cls.newInstance() != null) {
                throw new ClassCastException();
            }
            List<ᲇᛱᛳᛲ> list = this.ᲁᲈᲁᛶ;
            if (list != null) {
                for (ᲇᛱᛳᛲ r5 : list) {
                    int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r5.ᛶᛴᛵᲁ);
                    if (i != 0) {
                        if (i == 1) {
                            ᲁᛴᛱᛳ r7 = new ᲁᛴᛱᛳ(r5.ᲈᛵᲇᛶ, r6.ᲇᛸᛵᛶ, r3);
                            if (!r5.ᛸᛲᛵᲁ.booleanValue() || !r7.equals(r5.ᲇᛲᛲᛳ)) {
                                r5.ᲇᛲᛲᛳ = r7;
                                r5.ᛸᛲᛵᲁ = Boolean.TRUE;
                            }
                        }
                    } else if (!r5.ᛸᛲᛵᲁ.booleanValue()) {
                        ᛶᲀᛸᛱ r0 = r3.ᛶᛴᛵᲁ;
                        r5.ᲇᛲᛲᛳ = new ᛲᛸᛲᲈ((byte) 5);
                        r5.ᛸᛲᛵᲁ = Boolean.TRUE;
                    }
                }
            }
            throw null;
        } catch (Exception e) {
            throw new ᲁᛸᲇᛶ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Function of name: ", str2, " cannot be created"), e);
        }
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final String ᲈᛵᲇᛶ() {
        return ".".concat(this.ᛲᛲᛸᲈ);
    }
}
