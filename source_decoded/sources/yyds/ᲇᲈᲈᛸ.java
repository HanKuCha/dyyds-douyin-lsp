package yyds;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᲈᲈᛸ {
    public ᛷᛵᲁᛶ ᛶᛴᛵᲁ;
    public ᛳᛳᲀᲀ ᲇᛲᛲᛳ;
    public String ᲈᛵᲇᛶ;
    public final LinkedHashSet ᛸᛲᛵᲁ = new LinkedHashSet();
    public final LinkedHashSet ᲇᛸᛵᛶ = new LinkedHashSet();
    public final LinkedHashSet ᛴᛱᛲᛵ = new LinkedHashSet();
    public final LinkedHashSet ᛲᛲᛸᲈ = new LinkedHashSet();

    public List ᛶᛴᛵᲁ() {
        ᛷᛵᲁᛶ r0 = this.ᛶᛴᛵᲁ;
        if (r0 != null) {
            return ᛵᛸᲁᲇ.ᛸᛳᛶᲁ(this, r0, r0.ᛶᛴᛵᲁ, new ᛶᲀᲁᛴ(this, r0, (byte) 2));
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("You must provide a configuration to resolve the member use build(configuration).");
        return null;
    }

    public final void ᛸᛲᛵᲁ() {
        ᛷᛵᲁᛶ r1 = this.ᛶᛴᛵᲁ;
        if (r1 != null) {
            r1.ᲇᛲᛲᛳ = true;
        }
    }

    public Map ᲇᛲᛲᛳ() {
        return ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(new ᲇᲀᛶᛲ("name", this.ᲈᛵᲇᛶ), new ᲇᲀᛶᛲ("nameCondition", this.ᲇᛲᛲᛳ), new ᲇᲀᛶᛲ("modifiers", this.ᛸᛲᛵᲁ), new ᲇᲀᛶᛲ("modifiersNot", this.ᲇᛸᛵᛶ), new ᲇᲀᛶᛲ("modifiersCondition", null), new ᲇᲀᛶᛲ("isSynthetic", null), new ᲇᲀᛶᛲ("isSyntheticNot", null), new ᲇᲀᛶᛲ("annotations", this.ᛴᛱᛲᛵ), new ᲇᲀᛶᛲ("annotationsNot", this.ᛲᛲᛸᲈ), new ᲇᲀᛶᛲ("genericString", null));
    }
}
