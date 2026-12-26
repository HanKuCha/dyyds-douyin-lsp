package yyds;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛳᛷ implements ᲀᛱᲀᲀ {
    public static final ᲈᛱᛱᛶ ᲀᛵᛵᲁ = new ᲈᛱᛱᛶ(50);
    public final Class ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public final ᲀᛱᲀᲀ ᛸᛲᛵᲁ;
    public final ᛵᛷᛱᛲ ᛸᛳᛱᛷ;
    public final ᛲᛷᛴᛶ ᲁᲈᲁᛶ;
    public final ᲀᛱᲀᲀ ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final ᛶᛸᲀᲀ ᲈᛵᲇᛶ;

    public ᲀᛳᛷ(ᛶᛸᲀᲀ r1, ᲀᛱᲀᲀ r2, ᲀᛱᲀᲀ r3, int i, int i2, ᛵᛷᛱᛲ r6, Class cls, ᛲᛷᛴᛶ r8) {
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = r2;
        this.ᛸᛲᛵᲁ = r3;
        this.ᲇᛸᛵᛶ = i;
        this.ᛴᛱᛲᛵ = i2;
        this.ᛸᛳᛱᛷ = r6;
        this.ᛲᛲᛸᲈ = cls;
        this.ᲁᲈᲁᛶ = r8;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        if (obj instanceof ᲀᛳᛷ) {
            ᲀᛳᛷ r4 = (ᲀᛳᛷ) obj;
            if (this.ᛴᛱᛲᛵ == r4.ᛴᛱᛲᛵ && this.ᲇᛸᛵᛶ == r4.ᲇᛸᛵᛶ && ᲀᛵᛴᛶ.ᛲᛲᛸᲈ(this.ᛸᛳᛱᛷ, r4.ᛸᛳᛱᛷ) && this.ᛲᛲᛸᲈ.equals(r4.ᛲᛲᛸᲈ) && this.ᲇᛲᛲᛳ.equals(r4.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r4.ᛸᛲᛵᲁ) && this.ᲁᲈᲁᛶ.equals(r4.ᲁᲈᲁᛶ)) {
                return true;
            }
        }
        return false;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        int iHashCode = ((((this.ᛸᛲᛵᲁ.hashCode() + (this.ᲇᛲᛲᛳ.hashCode() * 31)) * 31) + this.ᲇᛸᛵᛶ) * 31) + this.ᛴᛱᛲᛵ;
        ᛵᛷᛱᛲ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            iHashCode = (iHashCode * 31) + r0.hashCode();
        }
        int iHashCode2 = this.ᛲᛲᛸᲈ.hashCode();
        return this.ᲁᲈᲁᛶ.ᲈᛵᲇᛶ.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.ᲇᛲᛲᛳ + ", signature=" + this.ᛸᛲᛵᲁ + ", width=" + this.ᲇᛸᛵᛶ + ", height=" + this.ᛴᛱᛲᛵ + ", decodedResourceClass=" + this.ᛲᛲᛸᲈ + ", transformation='" + this.ᛸᛳᛱᛷ + "', options=" + this.ᲁᲈᲁᛶ + '}';
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        Object obj;
        ᛶᛸᲀᲀ r0 = this.ᲈᛵᲇᛶ;
        synchronized (r0) {
            ᲇᛴᛲᲇ r2 = r0.ᲈᛵᲇᛶ;
            ᛸᛱᲀᲇ r3 = (ᛸᛱᲀᲇ) ((ArrayDeque) r2.ᛴᛱᛲᛵ).poll();
            if (r3 == null) {
                r3 = r2.ᲀᛵᛵᲁ();
            }
            ᛲᲁᲁᛸ r4 = (ᛲᲁᲁᛸ) r3;
            r4.ᲈᛵᲇᛶ = 8;
            r4.ᲇᛲᛲᛳ = byte[].class;
            obj = r0.ᲇᛸᛵᛶ(r4, byte[].class);
        }
        byte[] bArr = (byte[]) obj;
        ByteBuffer.wrap(bArr).putInt(this.ᲇᛸᛵᛶ).putInt(this.ᛴᛱᛲᛵ).array();
        this.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ(messageDigest);
        this.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(messageDigest);
        messageDigest.update(bArr);
        ᛵᛷᛱᛲ r1 = this.ᛸᛳᛱᛷ;
        if (r1 != null) {
            r1.ᲈᛵᲇᛶ(messageDigest);
        }
        this.ᲁᲈᲁᛶ.ᲈᛵᲇᛶ(messageDigest);
        ᲈᛱᛱᛶ r5 = ᲀᛵᛵᲁ;
        Class cls = this.ᛲᛲᛸᲈ;
        byte[] bytes = (byte[]) r5.ᛶᛴᛵᲁ(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(ᲀᛱᲀᲀ.ᛶᛴᛵᲁ);
            r5.ᛸᛲᛵᲁ(cls, bytes);
        }
        messageDigest.update(bytes);
        this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ(bArr);
    }
}
