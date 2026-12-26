package yyds;

import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛶᛱᛶ extends ᛸᛶᲁᛲ {
    public static final ᲈᛲᛶᛱ ᛸᛳᛱᛷ = ᛸᛵᛱᛶ.ᲈᛵᲇᛶ(ᲀᛶᛱᛶ.class);
    public final boolean ᛲᛲᛸᲈ;
    public final ᛳᛷᲈᛵ ᛴᛱᛲᛵ;
    public final boolean ᲁᲈᲁᛶ;

    public ᲀᛶᛱᛶ(ᛳᛷᲈᛵ r1, boolean z, boolean z2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = z2;
        ᛸᛳᛱᛷ.ᛶᛴᛵᲁ(r1, Boolean.valueOf(z));
    }

    public final String toString() {
        boolean z = this.ᛲᛲᛸᲈ;
        ᛳᛷᲈᛵ r1 = this.ᛴᛱᛲᛵ;
        return (!z || this.ᲁᲈᲁᛶ) ? r1.ᛶᛴᛵᲁ.toString() : ᛵᛳᲁᲈ.ᛲᛲᛸᲈ("!", r1.ᛶᛴᛵᲁ.toString());
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final ᲀᛶᛱᛶ ᛴᛱᛲᛵ() {
        return this;
    }

    public final ᛸᛶᲁᛲ ᛷᲈᛸᲀ(ᲈᛱᛶ r5) {
        ᛷᛷᛴᲈ r0 = r5.ᲇᛲᛲᛳ;
        boolean z = this.ᛲᛲᛸᲈ;
        ᛳᛷᲈᛵ r4 = this.ᛴᛱᛲᛵ;
        if (z) {
            try {
                ᛶᛴᛲᲀ r1 = ᛷᛷᛴᲈ.ᛶᛴᛵᲁ();
                r1.ᛲᛲᛸᲈ = r0.ᛶᛴᛵᲁ;
                ((EnumSet) r1.ᛸᛳᛱᛷ).addAll(Arrays.asList(ᲀᲇᛷᛷ.ᲀᛵᛵᲁ));
                return r4.ᛶᛴᛵᲁ(r5.ᛶᛴᛵᲁ, r5.ᲈᛵᲇᛶ, r1.ᲈᛵᲇᛶ()).ᲇᛲᛲᛳ(false) == ᛶᲀᛸᛱ.ᲁᲈᲁᛶ ? ᛶᛵᛸᲀ.ᲇᛲᛲᛳ : ᛶᛵᛸᲀ.ᲈᛵᲇᛶ;
            } catch (ᛶᲈᛲᲁ unused) {
                return ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
            }
        }
        try {
            Object obj = r5.ᛶᛴᛵᲁ(r4);
            ᛶᲀᛸᛱ r6 = r0.ᛶᛴᛵᲁ;
            if (obj instanceof Number) {
                return new ᲀᛷᛱᛸ(obj.toString());
            }
            if (obj instanceof String) {
                return new ᛵᛳᲇᛸ(obj.toString(), false);
            }
            if (obj instanceof Boolean) {
                return Boolean.parseBoolean(obj.toString().toString()) ? ᛶᛵᛸᲀ.ᲈᛵᲇᛶ : ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
            }
            if (obj instanceof OffsetDateTime) {
                return new ᛸᲁᛶᲇ(obj.toString());
            }
            if (obj == null) {
                return ᛶᛵᛸᲀ.ᛶᛴᛵᲁ;
            }
            ᛶᛵᛶ r7 = r0.ᲈᛵᲇᛶ;
            if (obj instanceof List) {
                return new ᛷᛵᲈᲀ(r7.ᛶᛴᛵᲁ(obj, List.class, r0));
            }
            if (obj instanceof Map) {
                return new ᛷᛵᲈᲀ(r7.ᛶᛴᛵᲁ(obj, Map.class, r0));
            }
            throw new ᲀᛸᛳᲀ("Could not convert " + obj.getClass().toString() + ":" + obj.toString() + " to a ValueNode");
        } catch (ᛶᲈᛲᲁ unused2) {
            return ᛶᛵᛸᲀ.ᛸᛲᛵᲁ;
        }
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final Class ᲀᛵᛵᲁ(ᲈᛱᛶ r1) {
        return Void.class;
    }

    public ᲀᛶᛱᛶ(CharSequence charSequence, boolean z) {
        this(ᲇᛱᛳᛶ.ᛶᛲᲁᲀ(charSequence.toString(), new ᛶᲈᛷᛴ[0]), false, z);
    }
}
