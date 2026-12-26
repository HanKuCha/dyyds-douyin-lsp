package yyds;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛵᲇᛴ extends ᲈᲇᛱᲀ implements ᛴᛲᛲᛱ, ᲀᛳᛳᛶ, ᛷᲁᲈᲈ {
    public static final /* synthetic */ long ᛷᲈᛸᲀ = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.objectFieldOffset(ᛶᛵᲇᛴ.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public int ᲀᛵᛵᲁ;

    public ᛶᛵᲇᛴ(Object obj) {
        this._state$volatile = obj;
    }

    @Override // yyds.ᲀᛳᛳᛶ
    public final Object getValue() {
        ᛸᛲᲈᛴ r0 = ᛳᛲᛵᲁ.ᲇᛸᛵᛶ;
        Object objectVolatile = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᛷᲈᛸᲀ);
        if (objectVolatile == r0) {
            return null;
        }
        return objectVolatile;
    }

    public final boolean ᛷᲈᛸᲀ(Object obj, Object obj2) {
        int i;
        ᲈᛸᲇᛴ[] r10;
        ᛸᛲᲈᛴ r6;
        synchronized (this) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛷᲈᛸᲀ;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(objectVolatile, obj)) {
                return false;
            }
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.ᲀᛵᛵᲁ;
            if ((i2 & 1) != 0) {
                this.ᲀᛵᛵᲁ = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.ᲀᛵᛵᲁ = i3;
            ᲈᛸᲇᛴ[] r11 = (ᲈᛸᲇᛴ[]) this.ᲁᲈᲁᛶ;
            while (true) {
                ᲇᛴᲁᛵ[] r12 = (ᲇᛴᲁᛵ[]) r11;
                if (r12 != null) {
                    for (ᲇᛴᲁᛵ r2 : r12) {
                        if (r2 != null) {
                            AtomicReference atomicReference = r2.ᛶᛴᛵᲁ;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 == null || obj3 == (r6 = ᲀᛷᛷᛱ.ᲈᛵᲇᛶ)) {
                                    break;
                                }
                                ᛸᛲᲈᛴ r7 = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ;
                                if (obj3 != r7) {
                                    do {
                                        if (atomicReference.compareAndSet(obj3, r7)) {
                                            ((ᛶᛴᛲᛵ) obj3).ᛷᲈᛸᲀ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj3);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj3, r6)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj3);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.ᲀᛵᛵᲁ;
                    if (i == i3) {
                        this.ᲀᛵᛵᲁ = i3 + 1;
                        return true;
                    }
                    r10 = (ᲈᛸᲇᛴ[]) this.ᲁᲈᲁᛶ;
                }
                r11 = r10;
                i3 = i;
            }
        }
    }

    @Override // yyds.ᛷᲁᲈᲈ
    public final Object ᛸᛲᛵᲁ(Object obj, ᛲᛲᛷ r2) {
        ᲀᛵᛵᲁ(obj);
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    public final void ᲀᛵᛵᲁ(Object obj) {
        if (obj == null) {
            obj = ᛳᛲᛵᲁ.ᲇᛸᛵᛶ;
        }
        ᛷᲈᛸᲀ(null, obj);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d5 A[Catch: all -> 0x00ee, TryCatch #1 {all -> 0x00ee, blocks: (B:14:0x0034, B:28:0x0070, B:30:0x007a, B:32:0x0080, B:33:0x0084, B:35:0x0087, B:44:0x00a7, B:46:0x00b3, B:47:0x00cf, B:49:0x00d5, B:51:0x00db, B:52:0x00de, B:37:0x008d, B:41:0x0094, B:57:0x00e8, B:58:0x00ed, B:19:0x0048), top: B:67:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[LOOP:0: B:47:0x00cf->B:71:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [yyds.ᲈᛸᲇᛴ] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [yyds.ᲇᛴᲁᛵ] */
    /* JADX WARN: Type inference failed for: r1v6, types: [yyds.ᲇᛴᲁᛵ] */
    /* JADX WARN: Type inference failed for: r1v7, types: [yyds.ᲇᛴᲁᛵ] */
    /* JADX WARN: Type inference failed for: r1v9, types: [yyds.ᲇᛴᲁᛵ] */
    /* JADX WARN: Type inference failed for: r8v1, types: [yyds.ᲈᲇᛱᲀ] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00b1 -> B:27:0x006e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // yyds.ᛴᛲᛲᛱ
    public final java.lang.Object ᲁᛱᲇᛳ(yyds.ᛷᲁᲈᲈ r14, yyds.ᛲᛲᛷ r15) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛶᛵᲇᛴ.ᲁᛱᲇᛳ(yyds.ᛷᲁᲈᲈ, yyds.ᛲᛲᛷ):java.lang.Object");
    }

    @Override // yyds.ᲈᲇᛱᲀ
    public final ᲈᛸᲇᛴ ᲇᛲᛲᛳ() {
        return new ᲇᛴᲁᛵ();
    }

    @Override // yyds.ᲈᲇᛱᲀ
    public final ᲈᛸᲇᛴ[] ᲇᛸᛵᛶ() {
        return new ᲇᛴᲁᛵ[2];
    }
}
