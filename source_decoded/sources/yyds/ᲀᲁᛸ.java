package yyds;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲁᛸ {
    public static final /* synthetic */ ᲀᲁᛸ[] ᛸᛳᛱᛷ;
    public static final /* synthetic */ ᛴᛱᛳᲁ ᲀᛵᛵᲁ;
    public final ᲈᲀᛵ ᛲᛲᛸᲈ;
    public final short ᛴᛱᛲᛵ;
    public final ᛴᛳᲁᛱ ᲁᲈᲁᛶ;

    /* JADX INFO: Fake field, exist only in values array */
    ᲀᲁᛸ EF0;

    static {
        ᲈᲀᛵ r6 = ᲈᲀᛵ.ᛴᛱᛲᛵ;
        ᛴᛳᲁᛱ r5 = ᛴᛳᲁᛱ.ᲁᲈᛳᛸ;
        ᲀᲁᛸ r0 = new ᲀᲁᛸ("IMPORT_ALL", 0, 6601, r6, r5);
        ᲈᲀᛵ r13 = ᲈᲀᛵ.ᛲᛲᛸᲈ;
        ᲀᲁᛸ r1 = new ᲀᲁᛸ("EXPORT_ALL", 1, 6602, r13, r5);
        ᛴᛳᲁᛱ r7 = ᛴᛳᲁᛱ.ᛶᛲᲁᲀ;
        ᲀᲁᛸ r2 = new ᲀᲁᛸ("IMPORT_CONFIG", 2, 6603, r6, r7);
        ᲀᲁᛸ r3 = new ᲀᲁᛸ("EXPORT_CONFIG", 3, 6604, r13, r7);
        ᛴᛳᲁᛱ r8 = ᛴᛳᲁᛱ.ᲁᛱᲇᛳ;
        ᲀᲁᛸ[] r4 = {r0, r1, r2, r3, new ᲀᲁᛸ("IMPORT_WARD", 4, 6605, r6, r8), new ᲀᲁᛸ("EXPORT_WARD", 5, 6606, r13, r8)};
        ᛸᛳᛱᛷ = r4;
        ᲀᛵᛵᲁ = new ᛴᛱᛳᲁ(r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ᲀᲁᛸ(String str, int i, int i2, ᲈᲀᛵ r4, ᛴᛳᲁᛱ r5) {
        super(str, i);
        this.ᛴᛱᛲᛵ = i2;
        this.ᛲᛲᛸᲈ = r4;
        this.ᲁᲈᲁᛶ = r5;
    }

    public static ᲀᲁᛸ valueOf(String str) {
        return (ᲀᲁᛸ) Enum.valueOf(ᲀᲁᛸ.class, str);
    }

    public static ᲀᲁᛸ[] values() {
        return (ᲀᲁᛸ[]) ᛸᛳᛱᛷ.clone();
    }
}
