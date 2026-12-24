package yyds;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 yyds.ᛱᛸᛷᛸ[], still in use, count: 1, list:
  (r0v1 yyds.ᛱᛸᛷᛸ[]) from 0x00be: CONSTRUCTOR (r0v1 yyds.ᛱᛸᛷᛸ[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:191) call: yyds.ᛴᛱᛳᲁ.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛸᛷᛸ {
    ᲁᲈᲁᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-825141071712256L)),
    ᛸᛳᛱᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-825192611319808L)),
    ᲀᛵᛵᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-825231266025472L)),
    ᛷᲈᛸᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-825278510665728L)),
    ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-825334345240576L)),
    ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-825394474782720L)),
    ᲁᛱᲇᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-825446014390272L));

    public static final ᛴᛶᛲᲀ ᛲᛲᛸᲈ = new ᛴᛶᛲᲀ((byte) 15);
    public static final /* synthetic */ ᛴᛱᛳᲁ ᲇᲈᛱᛵ;
    public final String ᛴᛱᛲᛵ;

    static {
        ᲇᲈᛱᛵ = new ᛴᛱᛳᲁ(new ᛱᛸᛷᛸ[]{r0, r1, r2, r3, r4, r5, r6});
    }

    public ᛱᛸᛷᛸ(String str) {
        super(str, i);
        this.ᛴᛱᛲᛵ = str;
    }

    public static ᛱᛸᛷᛸ valueOf(String str) {
        return (ᛱᛸᛷᛸ) Enum.valueOf(ᛱᛸᛷᛸ.class, str);
    }

    public static ᛱᛸᛷᛸ[] values() {
        return (ᛱᛸᛷᛸ[]) ᛲᛴᲁᛷ.clone();
    }
}
