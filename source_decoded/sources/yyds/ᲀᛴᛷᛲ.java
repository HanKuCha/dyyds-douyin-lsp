package yyds;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 yyds.ᲀᛴᛷᛲ[], still in use, count: 1, list:
  (r0v1 yyds.ᲀᛴᛷᛲ[]) from 0x0086: CONSTRUCTOR (r0v1 yyds.ᲀᛴᛷᛲ[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:135) call: yyds.ᛴᛱᛳᲁ.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ᲀᛴᛷᛲ {
    ᛲᛲᛸᲈ(1),
    ᲁᲈᲁᛶ(2),
    /* JADX INFO: Fake field, exist only in values array */
    EF2(4),
    ᛸᛳᛱᛷ(8),
    ᲀᛵᛵᲁ(16),
    /* JADX INFO: Fake field, exist only in values array */
    EF59(32),
    /* JADX INFO: Fake field, exist only in values array */
    EF69(64),
    /* JADX INFO: Fake field, exist only in values array */
    EF80(128),
    /* JADX INFO: Fake field, exist only in values array */
    EF90(256),
    /* JADX INFO: Fake field, exist only in values array */
    EF101(512),
    /* JADX INFO: Fake field, exist only in values array */
    EF112(1024),
    /* JADX INFO: Fake field, exist only in values array */
    EF123(2048);

    public static final /* synthetic */ ᛴᛱᛳᲁ ᲁᲈᛳᛸ;
    public final short ᛴᛱᛲᛵ;

    static {
        ᲁᲈᛳᛸ = new ᛴᛱᛳᲁ(ᲀᛴᛷᛲVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ᲀᛴᛷᛲ(int i) {
        super(str, i);
        this.ᛴᛱᛲᛵ = i;
    }

    public static ᲀᛴᛷᛲ valueOf(String str) {
        return (ᲀᛴᛷᛲ) Enum.valueOf(ᲀᛴᛷᛲ.class, str);
    }

    public static ᲀᛴᛷᛲ[] values() {
        return (ᲀᛴᛷᛲ[]) ᛷᲈᛸᲀ.clone();
    }
}
