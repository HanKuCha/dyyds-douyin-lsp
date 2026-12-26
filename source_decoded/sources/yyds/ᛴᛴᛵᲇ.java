package yyds;

import android.graphics.ImageDecoder;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᛵᲇ implements ᛷᲀᲁ {
    public final ᛳᛷᲇᲁ ᛶᛴᛵᲁ = new ᛳᛷᲇᲁ((byte) 0);
    public final ᛶᛸᲀᲀ ᛸᛲᛵᲁ;
    public final boolean ᲇᛲᛲᛳ;
    public final boolean ᲇᛸᛵᛶ;
    public final ArrayList ᲈᛵᲇᛶ;

    public ᛴᛴᛵᲇ(ArrayList arrayList, boolean z, ᛶᛸᲀᲀ r5, boolean z2) {
        this.ᲈᛵᲇᛶ = arrayList;
        this.ᲇᛲᛲᛳ = z;
        this.ᛸᛲᛵᲁ = r5;
        this.ᲇᛸᛵᛶ = z2;
    }

    @Override // yyds.ᛷᲀᲁ
    public final boolean ᛶᛴᛵᲁ(Object obj, ᛲᛷᛴᛶ r2) {
        InputStream inputStream = (InputStream) obj;
        if (!this.ᲇᛸᛵᛶ) {
            return true;
        }
        ᛶᛸᲀᲀ r3 = this.ᛸᛲᛵᲁ;
        return (r3 == null || ᲁᛲᲇᛳ.ᛲᛴᲁᛷ(this.ᲈᛵᲇᛶ, inputStream, r3) == ImageHeaderParser$ImageType.UNKNOWN) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081 A[LOOP:3: B:39:0x007b->B:41:0x0081, LOOP_END] */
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
    @Override // yyds.ᛷᲀᲁ
    public final ᛳᛶᛴᲁ ᲈᛵᲇᛶ(Object obj, int i, int i2, ᛲᛷᛴᛶ r15) throws Throwable {
        ByteBuffer byteBuffer;
        ᛶᛸᲀᲀ r0;
        byte[] bArr;
        Iterator it;
        int i3;
        InputStream inputStream = (InputStream) obj;
        boolean z = this.ᲇᛸᛵᛶ;
        boolean z2 = this.ᲇᛲᛲᛳ;
        if (!z || (r0 = this.ᛸᛲᛵᲁ) == null) {
            byteBuffer = ᛲᛱᛱᲀ.ᲈᛵᲇᛶ(inputStream, z2);
        } else {
            AtomicReference atomicReference = ᛲᛱᛱᲀ.ᛶᛴᛵᲁ;
            ArrayList<byte[]> arrayList = new ArrayList();
            boolean z3 = false;
            int i4 = 0;
            do {
                bArr = null;
                try {
                    byte[] bArr2 = (byte[]) r0.ᲇᛲᛲᛳ(byte[].class, 16384);
                    i3 = 0;
                    while (i3 < 16384) {
                        try {
                            int i5 = inputStream.read(bArr2, i3, 16384 - i3);
                            if (i5 == -1) {
                                break;
                            }
                            i3 += i5;
                        } catch (Throwable th) {
                            th = th;
                            bArr = bArr2;
                            if (!z3) {
                                if (bArr != null) {
                                    r0.ᛲᛲᛸᲈ(bArr);
                                }
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    r0.ᛲᛲᛸᲈ((byte[]) it.next());
                                }
                            }
                            throw th;
                        }
                    }
                    if (i3 == 0) {
                        r0.ᛲᛲᛸᲈ(bArr2);
                        break;
                    }
                    arrayList.add(bArr2);
                    i4 += i3;
                } catch (Throwable th2) {
                    th = th2;
                }
            } while (i3 >= 16384);
            ByteBuffer byteBufferAllocate = z2 ? ByteBuffer.allocate(i4) : ByteBuffer.allocateDirect(i4);
            for (byte[] bArr3 : arrayList) {
                int iMin = Math.min(i4, 16384);
                byteBufferAllocate.put(bArr3, 0, iMin);
                i4 -= iMin;
                r0.ᛲᛲᛸᲈ(bArr3);
            }
            arrayList.clear();
            try {
                byteBuffer = ᛲᛱᛱᲀ.ᲇᛲᛲᛳ(byteBufferAllocate);
            } catch (Throwable th3) {
                th = th3;
                z3 = true;
                if (!z3) {
                    if (bArr != null) {
                        r0.ᛲᛲᛸᲈ(bArr);
                    }
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        r0.ᛲᛲᛸᲈ((byte[]) it.next());
                    }
                }
                throw th;
            }
        }
        return this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(ImageDecoder.createSource(byteBuffer), i, i2, r15);
    }
}
