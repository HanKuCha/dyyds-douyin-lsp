package yyds;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛱᛷᛲ extends ᲇᲁᛸᛶ {
    public ᛴᲈᛶᛱ ᛱᛸᛷᛸ;
    public Object ᲇᲀᛴᛸ;

    public final void ᛲᛲᛸᲈ(ᲀᛴᛷᛲ... r2) {
        ᲁᛱᛶᛶ.ᛶᛱᛸᛲ(this.ᛸᛲᛵᲁ, (ᲀᛴᛷᛲ[]) Arrays.copyOf(r2, r2.length));
    }

    public final void ᛴᛱᛲᛵ() {
        this.ᲁᲈᛳᛸ = 0;
    }

    public final void ᲁᲈᲁᛶ(Object... objArr) {
        ᲁᛱᛶᛶ.ᛶᛱᛸᛲ(this.ᲁᲈᲁᛶ, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // yyds.ᲇᲁᛸᛶ, yyds.ᲇᲈᲈᛸ
    public final Map ᲇᛲᛲᛳ() {
        Map map = super.ᲇᛲᛲᛳ();
        Map map2 = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(new ᲇᲀᛶᛲ("returnType", this.ᲇᲀᛴᛸ), new ᲇᲀᛶᛲ("returnTypeCondition", this.ᛱᛸᛷᛸ), new ᲇᲀᛶᛲ("isBridge", null), new ᲇᲀᛶᛲ("isBridgeNot", null), new ᲇᲀᛶᛲ("isDefault", null), new ᲇᲀᛶᛲ("isDefaultNot", null));
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }
}
