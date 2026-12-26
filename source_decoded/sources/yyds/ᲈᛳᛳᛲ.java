package yyds;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᛳᛲ extends ᲇᲈᲈᛸ {
    public ᲈᲈᛶᛱ ᛸᛳᛱᛷ;
    public Object ᲁᲈᲁᛶ;

    @Override // yyds.ᲇᲈᲈᛸ
    public final List ᛶᛴᛵᲁ() {
        ᛷᛵᲁᛶ r0 = this.ᛶᛴᛵᲁ;
        if (r0 != null) {
            return ᛵᛸᲁᲇ.ᛸᛳᛶᲁ(this, r0, r0.ᛶᛴᛵᲁ, new ᛶᲀᲁᛴ(this, r0, (byte) 3));
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("You must provide a configuration to resolve the member use build(configuration).");
        return null;
    }

    @Override // yyds.ᲇᲈᲈᛸ
    public final Map ᲇᛲᛲᛳ() {
        Map map = super.ᲇᛲᛲᛳ();
        Map map2 = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(new ᲇᲀᛶᛲ("isEnumConstant", null), new ᲇᲀᛶᛲ("isEnumConstantNot", null), new ᲇᲀᛶᛲ("type", this.ᲁᲈᲁᛶ), new ᲇᲀᛶᛲ("typeCondition", this.ᛸᛳᛱᛷ), new ᲇᲀᛶᛲ("genericType", null), new ᲇᲀᛶᛲ("genericTypeCondition", null));
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }
}
