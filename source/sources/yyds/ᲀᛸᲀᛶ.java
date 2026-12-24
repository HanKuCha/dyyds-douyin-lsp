package yyds;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛸᲀᛶ {
    public static final /* synthetic */ ᲀᛸᲀᛶ[] ᛸᛳᛱᛷ;
    public static final /* synthetic */ ᛴᛱᛳᲁ ᲀᛵᛵᲁ;
    public static final ᲀᛸᲀᛶ ᲁᲈᲁᛶ;
    public final String ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;

    /* JADX INFO: Fake field, exist only in values array */
    ᲀᛸᲀᛶ EF1;

    /* JADX INFO: Fake field, exist only in values array */
    ᲀᛸᲀᛶ EF2;

    static {
        ᲀᛸᲀᛶ r0 = new ᲀᛸᲀᛶ(0, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-855021159190528L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-855055518928896L), null);
        ᲁᲈᲁᛶ = r0;
        ᲀᛸᲀᛶ r1 = new ᲀᛸᲀᛶ(1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-855068403830784L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-855107058536448L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-855119943438336L));
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-855150008209408L);
        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-855175778013184L);
        ᲀᛸᲀᛶ r2 = new ᲀᛸᲀᛶ(2, str, str2, str2);
        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-855201547816960L);
        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-855223022653440L);
        ᲀᛸᲀᛶ r3 = new ᲀᛸᲀᛶ(3, str3, str4, str4);
        String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-855244497489920L);
        String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-855265972326400L);
        ᲀᛸᲀᛶ r4 = new ᲀᛸᲀᛶ(4, str5, str6, str6);
        String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-855287447162880L);
        String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-855308921999360L);
        ᲀᛸᲀᛶ[] r5 = {r0, r1, r2, r3, r4, new ᲀᛸᲀᛶ(5, str7, str8, str8)};
        ᛸᛳᛱᛷ = r5;
        ᲀᛵᛵᲁ = new ᛴᛱᛳᲁ(r5);
    }

    public ᲀᛸᲀᛶ(int i, String str, String str2, String str3) {
        super(str, i);
        this.ᛴᛱᛲᛵ = str2;
        this.ᛲᛲᛸᲈ = str3;
    }

    public static ᲀᛸᲀᛶ valueOf(String str) {
        return (ᲀᛸᲀᛶ) Enum.valueOf(ᲀᛸᲀᛶ.class, str);
    }

    public static ᲀᛸᲀᛶ[] values() {
        return (ᲀᛸᲀᛶ[]) ᛸᛳᛱᛷ.clone();
    }
}
