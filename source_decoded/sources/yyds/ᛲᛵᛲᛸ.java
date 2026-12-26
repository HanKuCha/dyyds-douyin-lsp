package yyds;

import com.ss.android.ugc.awemes.WardDatabase;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛵᛲᛸ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ WardDatabase ᛲᛴᲁᛷ;
    public final /* synthetic */ boolean ᛶᛲᲁᲀ;
    public byte ᛷᲈᛸᲀ;
    public ᛴᲀᛳᛷ ᲀᛵᛵᲁ;
    public final /* synthetic */ boolean ᲁᛱᲇᛳ;
    public /* synthetic */ Object ᲁᲈᛳᛸ;
    public final /* synthetic */ ᲀᛸᲁᛱ ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛵᛲᛸ(WardDatabase wardDatabase, ᛲᛲᛷ r2, ᲀᛸᲁᛱ r3, boolean z, boolean z2) {
        super(2, r2);
        this.ᛶᛲᲁᲀ = z;
        this.ᲁᛱᲇᛳ = z2;
        this.ᛲᛴᲁᛷ = wardDatabase;
        this.ᲇᲈᛱᛵ = r3;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009a A[DONT_INVERT, PHI: r0 r13
  0x009a: PHI (r0v11 yyds.ᛶᛲᲈᲁ) = (r0v8 yyds.ᛶᛲᲈᲁ), (r0v16 yyds.ᛶᛲᲈᲁ) binds: [B:35:0x0098, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x009a: PHI (r13v17 java.lang.Object) = (r13v15 java.lang.Object), (r13v0 java.lang.Object) binds: [B:35:0x0098, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᛴᲀᛳᛷ r0;
        ᛶᛲᲈᲁ r1;
        ᛴᲀᛳᛷ r13;
        ᛶᛲᲈᲁ r10;
        ᛶᛲᲈᲁ r6;
        Boolean bool;
        Object obj2;
        ᛷᛲᛲᛵ r8;
        byte b = this.ᛷᲈᛸᲀ;
        ᲀᛸᲁᛱ r2 = this.ᲇᲈᛱᛵ;
        WardDatabase wardDatabase = this.ᛲᛴᲁᛷ;
        boolean z = this.ᲁᛱᲇᛳ;
        byte b2 = 1;
        Object[] objArr = 0;
        ᛱᲇᛶ r9 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (b == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛶᛲᲈᲁ r14 = (ᛶᛲᲈᲁ) this.ᲁᲈᛳᛸ;
            if (!this.ᛶᛲᲁᲀ) {
                return r2.ᲁᲈᲁᛶ(r14.ᛶᛴᛵᲁ());
            }
            r0 = z ? ᛴᲀᛳᛷ.ᛴᛱᛲᛵ : ᛴᲀᛳᛷ.ᛲᛲᛸᲈ;
            if (z) {
                ᛴᲀᛳᛷ r11 = r0;
                r1 = r14;
                r13 = r11;
                ᛶᛴᲀᛲ r7 = new ᛶᛴᲀᛲ(objArr == true ? 1 : 0, r2, b2);
                this.ᲁᲈᛳᛸ = r1;
                this.ᲀᛵᛵᲁ = null;
                this.ᛷᲈᛸᲀ = (byte) 3;
                obj = r1.ᲇᛸᛵᛶ(r13, r7, this);
                if (obj != r9) {
                    if (z) {
                        return obj;
                    }
                    this.ᲁᲈᛳᛸ = obj;
                    this.ᛷᲈᛸᲀ = (byte) 4;
                    bool = r1.ᲇᛲᛲᛳ(this);
                    if (bool != r9) {
                        Object obj3 = obj;
                        obj = bool;
                        obj2 = obj3;
                        if (!((Boolean) obj).booleanValue()) {
                            ᛷᛲᛲᛵ r15 = wardDatabase.ᛴᛱᛲᛵ;
                            if (r15 != null) {
                            }
                            if (!((AtomicBoolean) r8.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ.ᛸᛳᛱᛷ).get()) {
                                r8.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ(r8.ᲇᛸᛵᛶ, r8.ᛴᛱᛲᛵ);
                            }
                        }
                        return obj2;
                    }
                }
            } else {
                this.ᲁᲈᛳᛸ = r14;
                this.ᲀᛵᛵᲁ = r0;
                this.ᛷᲈᛸᲀ = (byte) 1;
                Boolean bool2 = r14.ᲇᛲᛲᛳ(this);
                if (bool2 != r9) {
                    r10 = r14;
                    obj = bool2;
                }
            }
            return r9;
        }
        if (b == 1) {
            r0 = this.ᲀᛵᛵᲁ;
            r10 = (ᛶᛲᲈᲁ) this.ᲁᲈᛳᛸ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        } else {
            if (b == 2) {
                r0 = this.ᲀᛵᛵᲁ;
                r6 = (ᛶᛲᲈᲁ) this.ᲁᲈᛳᛸ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                r13 = r0;
                r1 = r6;
                ᛶᛴᲀᛲ r12 = new ᛶᛴᲀᛲ(objArr == true ? 1 : 0, r2, b2);
                this.ᲁᲈᛳᛸ = r1;
                this.ᲀᛵᛵᲁ = null;
                this.ᛷᲈᛸᲀ = (byte) 3;
                obj = r1.ᲇᛸᛵᛶ(r13, r12, this);
                if (obj != r9) {
                    if (z) {
                        return obj;
                    }
                    this.ᲁᲈᛳᛸ = obj;
                    this.ᛷᲈᛸᲀ = (byte) 4;
                    bool = r1.ᲇᛲᛲᛳ(this);
                    if (bool != r9) {
                        Object obj4 = obj;
                        obj = bool;
                        obj2 = obj4;
                    }
                }
                return r9;
            }
            if (b == 3) {
                r1 = (ᛶᛲᲈᲁ) this.ᲁᲈᛳᛸ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (z) {
                    return obj;
                }
                this.ᲁᲈᛳᛸ = obj;
                this.ᛷᲈᛸᲀ = (byte) 4;
                bool = r1.ᲇᛲᛲᛳ(this);
                if (bool != r9) {
                    Object obj5 = obj;
                    obj = bool;
                    obj2 = obj5;
                }
                return r9;
            }
            if (b != 4) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.ᲁᲈᛳᛸ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            ᛷᛲᛲᛵ r16 = wardDatabase.ᛴᛱᛲᛵ;
            r8 = r16 != null ? r16 : null;
            if (!((AtomicBoolean) r8.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ.ᛸᛳᛱᛷ).get()) {
                r8.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ(r8.ᲇᛸᛵᛶ, r8.ᛴᛱᛲᛵ);
            }
        }
        return obj2;
        if (((Boolean) obj).booleanValue()) {
            r13 = r0;
            r1 = r10;
            ᛶᛴᲀᛲ r17 = new ᛶᛴᲀᛲ(objArr == true ? 1 : 0, r2, b2);
            this.ᲁᲈᛳᛸ = r1;
            this.ᲀᛵᛵᲁ = null;
            this.ᛷᲈᛸᲀ = (byte) 3;
            obj = r1.ᲇᛸᛵᛶ(r13, r17, this);
            if (obj != r9) {
                if (z) {
                    return obj;
                }
                this.ᲁᲈᛳᛸ = obj;
                this.ᛷᲈᛸᲀ = (byte) 4;
                bool = r1.ᲇᛲᛲᛳ(this);
                if (bool != r9) {
                    Object obj6 = obj;
                    obj = bool;
                    obj2 = obj6;
                    if (!((Boolean) obj).booleanValue()) {
                        ᛷᛲᛲᛵ r18 = wardDatabase.ᛴᛱᛲᛵ;
                        if (r18 != null) {
                        }
                        if (!((AtomicBoolean) r8.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ.ᛸᛳᛱᛷ).get()) {
                            r8.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ(r8.ᲇᛸᛵᛶ, r8.ᛴᛱᛲᛵ);
                        }
                    }
                    return obj2;
                }
            }
        } else {
            ᛷᛲᛲᛵ r19 = wardDatabase.ᛴᛱᛲᛵ;
            if (r19 == null) {
                r19 = null;
            }
            this.ᲁᲈᛳᛸ = r10;
            this.ᲀᛵᛵᲁ = r0;
            this.ᛷᲈᛸᲀ = (byte) 2;
            if (r19.ᛶᛴᛵᲁ(this) != r9) {
                r6 = r10;
                r13 = r0;
                r1 = r6;
                ᛶᛴᲀᛲ r110 = new ᛶᛴᲀᛲ(objArr == true ? 1 : 0, r2, b2);
                this.ᲁᲈᛳᛸ = r1;
                this.ᲀᛵᛵᲁ = null;
                this.ᛷᲈᛸᲀ = (byte) 3;
                obj = r1.ᲇᛸᛵᛶ(r13, r110, this);
                if (obj != r9) {
                    if (z) {
                        return obj;
                    }
                    this.ᲁᲈᛳᛸ = obj;
                    this.ᛷᲈᛸᲀ = (byte) 4;
                    bool = r1.ᲇᛲᛲᛳ(this);
                    if (bool != r9) {
                        Object obj7 = obj;
                        obj = bool;
                        obj2 = obj7;
                        if (!((Boolean) obj).booleanValue()) {
                            ᛷᛲᛲᛵ r111 = wardDatabase.ᛴᛱᛲᛵ;
                            if (r111 != null) {
                            }
                            if (!((AtomicBoolean) r8.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ.ᛸᛳᛱᛷ).get()) {
                                r8.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ(r8.ᲇᛸᛵᛶ, r8.ᛴᛱᛲᛵ);
                            }
                        }
                        return obj2;
                    }
                }
            }
        }
        return r9;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛲᛵᛲᛸ) ᲁᲈᛳᛸ((ᛶᛲᲈᲁ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r8) {
        ᛲᛵᛲᛸ r0 = new ᛲᛵᛲᛸ(this.ᛲᛴᲁᛷ, r8, this.ᲇᲈᛱᛵ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ);
        r0.ᲁᲈᛳᛸ = obj;
        return r0;
    }
}
