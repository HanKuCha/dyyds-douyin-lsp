package yyds;

import com.ss.android.ugc.awemes.WardDatabase;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲀᲁ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᲀᛸᲁᛱ ᛲᛴᲁᛷ;
    public final /* synthetic */ boolean ᛶᛲᲁᲀ;
    public byte ᛷᲈᛸᲀ;
    public ᛴᲀᛳᛷ ᲀᛵᛵᲁ;
    public final /* synthetic */ WardDatabase ᲁᛱᲇᛳ;
    public /* synthetic */ Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᲀᲁ(boolean z, WardDatabase wardDatabase, ᛲᛲᛷ r3, ᲀᛸᲁᛱ r4) {
        super(2, r3);
        this.ᛶᛲᲁᲀ = z;
        this.ᲁᛱᲇᛳ = wardDatabase;
        this.ᛲᛴᲁᛷ = r4;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008e A[PHI: r0 r11
  0x008e: PHI (r0v8 yyds.ᛶᛲᲈᲁ) = (r0v5 yyds.ᛶᛲᲈᲁ), (r0v13 yyds.ᛶᛲᲈᲁ) binds: [B:30:0x008c, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x008e: PHI (r11v16 java.lang.Object) = (r11v14 java.lang.Object), (r11v0 java.lang.Object) binds: [B:30:0x008c, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᛴᲀᛳᛷ r0;
        ᛶᛲᲈᲁ r6;
        ᛴᲀᛳᛷ r11;
        ᛶᛲᲈᲁ r1;
        ᛶᛲᲈᲁ r5;
        Boolean bool;
        Object obj2;
        ᛷᛲᛲᛵ r7;
        byte b = this.ᛷᲈᛸᲀ;
        ᲀᛸᲁᛱ r2 = this.ᛲᛴᲁᛷ;
        WardDatabase wardDatabase = this.ᲁᛱᲇᛳ;
        ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (b == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛶᛲᲈᲁ r12 = (ᛶᛲᲈᲁ) this.ᲁᲈᛳᛸ;
            if (!this.ᛶᛲᲁᲀ) {
                return r2.ᲁᲈᲁᛶ(r12.ᛶᛴᛵᲁ());
            }
            this.ᲁᲈᛳᛸ = r12;
            r0 = ᛴᲀᛳᛷ.ᛲᛲᛸᲈ;
            this.ᲀᛵᛵᲁ = r0;
            this.ᛷᲈᛸᲀ = (byte) 1;
            Boolean bool2 = r12.ᲇᛲᛲᛳ(this);
            if (bool2 != r8) {
                r6 = r12;
                obj = bool2;
            }
            return r8;
        }
        if (b == 1) {
            r0 = this.ᲀᛵᛵᲁ;
            r6 = (ᛶᛲᲈᲁ) this.ᲁᲈᛳᛸ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        } else {
            if (b == 2) {
                r0 = this.ᲀᛵᛵᲁ;
                r5 = (ᛶᛲᲈᲁ) this.ᲁᲈᛳᛸ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                r11 = r0;
                r1 = r5;
                ᛶᛴᲀᛲ r9 = new ᛶᛴᲀᛲ(null, r2, (byte) 0);
                this.ᲁᲈᛳᛸ = r1;
                this.ᲀᛵᛵᲁ = null;
                this.ᛷᲈᛸᲀ = (byte) 3;
                obj = r1.ᲇᛸᛵᛶ(r11, r9, this);
                if (obj != r8) {
                    this.ᲁᲈᛳᛸ = obj;
                    this.ᛷᲈᛸᲀ = (byte) 4;
                    bool = r1.ᲇᛲᛲᛳ(this);
                    if (bool != r8) {
                        Object obj3 = obj;
                        obj = bool;
                        obj2 = obj3;
                    }
                }
                return r8;
            }
            if (b == 3) {
                r1 = (ᛶᛲᲈᲁ) this.ᲁᲈᛳᛸ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                this.ᲁᲈᛳᛸ = obj;
                this.ᛷᲈᛸᲀ = (byte) 4;
                bool = r1.ᲇᛲᛲᛳ(this);
                if (bool != r8) {
                    Object obj4 = obj;
                    obj = bool;
                    obj2 = obj4;
                }
                return r8;
            }
            if (b != 4) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.ᲁᲈᛳᛸ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            ᛷᛲᛲᛵ r13 = wardDatabase.ᛴᛱᛲᛵ;
            r7 = r13 != null ? r13 : null;
            if (!((AtomicBoolean) r7.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ.ᛸᛳᛱᛷ).get()) {
                r7.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ(r7.ᲇᛸᛵᛶ, r7.ᛴᛱᛲᛵ);
            }
        }
        return obj2;
        if (((Boolean) obj).booleanValue()) {
            r11 = r0;
            r1 = r6;
            ᛶᛴᲀᛲ r10 = new ᛶᛴᲀᛲ(null, r2, (byte) 0);
            this.ᲁᲈᛳᛸ = r1;
            this.ᲀᛵᛵᲁ = null;
            this.ᛷᲈᛸᲀ = (byte) 3;
            obj = r1.ᲇᛸᛵᛶ(r11, r10, this);
            if (obj != r8) {
                this.ᲁᲈᛳᛸ = obj;
                this.ᛷᲈᛸᲀ = (byte) 4;
                bool = r1.ᲇᛲᛲᛳ(this);
                if (bool != r8) {
                    Object obj5 = obj;
                    obj = bool;
                    obj2 = obj5;
                    if (!((Boolean) obj).booleanValue()) {
                        ᛷᛲᛲᛵ r14 = wardDatabase.ᛴᛱᛲᛵ;
                        if (r14 != null) {
                        }
                        if (!((AtomicBoolean) r7.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ.ᛸᛳᛱᛷ).get()) {
                            r7.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ(r7.ᲇᛸᛵᛶ, r7.ᛴᛱᛲᛵ);
                        }
                    }
                    return obj2;
                }
            }
        } else {
            ᛷᛲᛲᛵ r15 = wardDatabase.ᛴᛱᛲᛵ;
            if (r15 == null) {
                r15 = null;
            }
            this.ᲁᲈᛳᛸ = r6;
            this.ᲀᛵᛵᲁ = r0;
            this.ᛷᲈᛸᲀ = (byte) 2;
            if (r15.ᛶᛴᛵᲁ(this) != r8) {
                r5 = r6;
                r11 = r0;
                r1 = r5;
                ᛶᛴᲀᛲ r16 = new ᛶᛴᲀᛲ(null, r2, (byte) 0);
                this.ᲁᲈᛳᛸ = r1;
                this.ᲀᛵᛵᲁ = null;
                this.ᛷᲈᛸᲀ = (byte) 3;
                obj = r1.ᲇᛸᛵᛶ(r11, r16, this);
                if (obj != r8) {
                    this.ᲁᲈᛳᛸ = obj;
                    this.ᛷᲈᛸᲀ = (byte) 4;
                    bool = r1.ᲇᛲᛲᛳ(this);
                    if (bool != r8) {
                        Object obj6 = obj;
                        obj = bool;
                        obj2 = obj6;
                        if (!((Boolean) obj).booleanValue()) {
                            ᛷᛲᛲᛵ r17 = wardDatabase.ᛴᛱᛲᛵ;
                            if (r17 != null) {
                            }
                            if (!((AtomicBoolean) r7.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ.ᛸᛳᛱᛷ).get()) {
                                r7.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ(r7.ᲇᛸᛵᛶ, r7.ᛴᛱᛲᛵ);
                            }
                        }
                        return obj2;
                    }
                }
            }
        }
        return r8;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛶᲀᲁ) ᲁᲈᛳᛸ((ᛶᛲᲈᲁ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r5) {
        ᛶᲀᲁ r0 = new ᛶᲀᲁ(this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r5, this.ᛲᛴᲁᛷ);
        r0.ᲁᲈᛳᛸ = obj;
        return r0;
    }
}
