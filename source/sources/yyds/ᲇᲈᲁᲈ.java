package yyds;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 yyds.ᲇᲈᲁᲈ[], still in use, count: 1, list:
  (r0v1 yyds.ᲇᲈᲁᲈ[]) from 0x00cc: CONSTRUCTOR (r0v1 yyds.ᲇᲈᲁᲈ[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:205) call: yyds.ᛴᛱᛳᲁ.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ᲇᲈᲁᲈ {
    ᛸᛳᛱᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698181838442496L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698220493148160L)),
    ᲀᛵᛵᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698237673017344L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698272032755712L)),
    ᛷᲈᛸᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698289212624896L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698323572363264L)),
    ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698336457265152L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698387996872704L)),
    ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698405176741888L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698452421382144L)),
    ᲁᛱᲇᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698469601251328L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698495371055104L)),
    ᛲᛴᲁᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698508255956992L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698572680466432L));

    public static final /* synthetic */ ᛴᛱᛳᲁ ᛵᛷᛶ;
    public static final ᲁᛳᲀᛸ ᲁᲈᲁᛶ = new ᲁᛳᲀᛸ((byte) 0);
    public final short ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;

    static {
        ᛵᛷᛶ = new ᛴᛱᛳᲁ(new ᲇᲈᲁᲈ[]{r0, r1, r2, r3, r4, r5, r6});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ᲇᲈᲁᲈ(String str, String str2) {
        super(str, i);
        this.ᛴᛱᛲᛵ = str2;
        this.ᛲᛲᛸᲈ = i;
    }

    public static ᲇᲈᲁᲈ valueOf(String str) {
        return (ᲇᲈᲁᲈ) Enum.valueOf(ᲇᲈᲁᲈ.class, str);
    }

    public static ᲇᲈᲁᲈ[] values() {
        return (ᲇᲈᲁᲈ[]) ᲇᲈᛱᛵ.clone();
    }
}
