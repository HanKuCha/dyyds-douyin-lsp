package yyds;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛲᛲᲇ implements ᛴᛴᲇᲈ {
    public static final ᛷᛲᛴᛴ ᲁᲈᲁᛶ;
    public final ConcurrentHashMap ᛲᛲᛸᲈ = new ConcurrentHashMap();
    public final ᛸᛴᲇ ᛴᛱᛲᛵ;

    static {
        int i = 0;
        ᲁᲈᲁᛶ = new ᛷᛲᛴᛴ(i);
        new ᛷᛲᛴᛴ(i);
    }

    public ᲇᛲᛲᲇ(ᛸᛴᲇ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᛴᛴᲇᲈ
    public final ᛲᲁᛵᲈ ᛶᛴᛵᲁ(ᛷᛷᛶᛶ r8, ᛳᛶᲀᛲ r9) {
        ᛱᛴᲈᛷ r5 = (ᛱᛴᲈᛷ) r9.ᛶᛴᛵᲁ.getAnnotation(ᛱᛴᲈᛷ.class);
        if (r5 == null) {
            return null;
        }
        return ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ, r8, r9, r5, true);
    }

    public final ᛲᲁᛵᲈ ᲈᛵᲇᛶ(ᛸᛴᲇ r3, ᛷᛷᛶᛶ r4, ᛳᛶᲀᛲ r5, ᛱᛴᲈᛷ r6, boolean z) {
        ᛲᲁᛵᲈ r7;
        Object obj = r3.ᛵᲇᛴᲇ(new ᛳᛶᲀᛲ(r6.value()), true).ᲈᛵᲇᛶ();
        boolean zNullSafe = r6.nullSafe();
        if (obj instanceof ᛲᲁᛵᲈ) {
            r7 = (ᛲᲁᛵᲈ) obj;
        } else {
            if (!(obj instanceof ᛴᛴᲇᲈ)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + obj.getClass().getName() + " as a @JsonAdapter for " + ᛷᛵᛷᛳ.ᲇᲈᛷᲈ(r5.ᲈᛵᲇᛶ) + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            ᛴᛴᲇᲈ r8 = (ᛴᛴᲇᲈ) obj;
            if (z) {
                ᛴᛴᲇᲈ r2 = (ᛴᛴᲇᲈ) this.ᛲᛲᛸᲈ.putIfAbsent(r5.ᛶᛴᛵᲁ, r8);
                if (r2 != null) {
                    r8 = r2;
                }
            }
            r7 = r8.ᛶᛴᛵᲁ(r4, r5);
        }
        return (r7 == null || !zNullSafe) ? r7 : r7.ᛶᛴᛵᲁ();
    }
}
