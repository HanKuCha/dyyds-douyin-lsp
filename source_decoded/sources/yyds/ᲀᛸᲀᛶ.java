package yyds;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 yyds.ᲀᛸᲀᛶ[], still in use, count: 1, list:
  (r0v1 yyds.ᲀᛸᲀᛶ[]) from 0x0049: CONSTRUCTOR (r0v1 yyds.ᲀᛸᲀᛶ[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:165) call: yyds.ᛴᛱᛳᲁ.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛸᲀᛶ {
    ᲁᲈᲁᛶ("常规", null),
    /* JADX INFO: Fake field, exist only in values array */
    EF22("原画", "origin"),
    /* JADX INFO: Fake field, exist only in values array */
    EF32("1080p", "1080p"),
    /* JADX INFO: Fake field, exist only in values array */
    EF42("720p", "720p"),
    /* JADX INFO: Fake field, exist only in values array */
    EF52("540p", "540p"),
    /* JADX INFO: Fake field, exist only in values array */
    EF62("480p", "480p");

    public static final /* synthetic */ ᛴᛱᛳᲁ ᲀᛵᛵᲁ;
    public final String ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;

    static {
        ᲀᛵᛵᲁ = new ᛴᛱᛳᲁ(ᲀᛸᲀᛶVarArr);
    }

    public ᲀᛸᲀᛶ(String str, String str2) {
        super(str, i);
        this.ᛴᛱᛲᛵ = str;
        this.ᛲᛲᛸᲈ = str2;
    }

    public static ᲀᛸᲀᛶ valueOf(String str) {
        return (ᲀᛸᲀᛶ) Enum.valueOf(ᲀᛸᲀᛶ.class, str);
    }

    public static ᲀᛸᲀᛶ[] values() {
        return (ᲀᛸᲀᛶ[]) ᛸᛳᛱᛷ.clone();
    }
}
