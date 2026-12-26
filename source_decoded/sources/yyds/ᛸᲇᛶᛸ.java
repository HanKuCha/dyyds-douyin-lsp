package yyds;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲇᛶᛸ implements ᲁᛳᛵᛶ {
    public ᛶᛴᛲᛵ ᛲᛲᛸᲈ;
    public Object ᛴᛱᛲᛵ = ᲁᛶᛸᛶ.ᲇᲈᛱᛵ;
    public final /* synthetic */ ᲁᲁᛴ ᲁᲈᲁᛶ;

    public ᛸᲇᛶᛸ(ᲁᲁᛴ r1) {
        this.ᲁᲈᲁᛶ = r1;
    }

    public final Object ᛶᛴᛵᲁ(ᲀᛶᛲᲀ r17) {
        ᛲᲀᛴᲀ r1;
        Object obj = this.ᛴᛱᛲᛵ;
        boolean z = true;
        if (obj == ᲁᛶᛸᛶ.ᲇᲈᛱᛵ || obj == ᲁᛶᛸᛶ.ᲁᲈᛳᛸ) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ᲁᲁᛴ.ᛷᲈᛸᲀ;
            ᲁᲁᛴ r7 = this.ᲁᲈᲁᛶ;
            ᛲᲀᛴᲀ r0 = (ᛲᲀᛴᲀ) atomicReferenceFieldUpdater.get(r7);
            while (true) {
                r7.getClass();
                if (r7.ᲈᛶᛱᛳ(ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(r7, ᲁᲁᛴ.ᲈᛶᛱᛳ), true)) {
                    this.ᛴᛱᛲᛵ = ᲁᛶᛸᛶ.ᲁᲈᛳᛸ;
                    Throwable th = r7.ᛷᲈᛸᲀ();
                    if (th == null) {
                        z = false;
                        break;
                    }
                    int i = ᛵᲈᛶᛱ.ᛶᛴᛵᲁ;
                    throw th;
                }
                long andIncrement = ᲁᲁᛴ.ᲁᲈᲁᛶ.getAndIncrement(r7);
                long j = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
                long j2 = andIncrement / j;
                int i2 = (int) (andIncrement % j);
                if (r0.ᛸᛲᛵᲁ != j2) {
                    r1 = r7.ᛲᛲᛸᲈ(j2, r0);
                    if (r1 == null) {
                        continue;
                    }
                } else {
                    r1 = r0;
                }
                Object obj2 = r7.ᛱᛸᛷᛸ(r1, i2, andIncrement, null);
                ᛸᛲᲈᛴ r8 = ᲁᛶᛸᛶ.ᛶᛲᲁᲀ;
                if (obj2 == r8) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("unreachable");
                    return null;
                }
                ᛸᛲᲈᛴ r10 = ᲁᛶᛸᛶ.ᛲᛴᲁᛷ;
                if (obj2 != r10) {
                    if (obj2 != ᲁᛶᛸᛶ.ᲁᛱᲇᛳ) {
                        r1.ᲈᛵᲇᛶ();
                        this.ᛴᛱᛲᛵ = obj2;
                        break;
                    }
                    ᲁᲁᛴ r2 = this.ᲁᲈᲁᛶ;
                    ᛶᛴᛲᛵ r11 = ᛳᛱᛶᛸ.ᲇᲈᛱᛵ(ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(r17));
                    try {
                        this.ᛲᛲᛸᲈ = r11;
                        Object obj3 = r2.ᛱᛸᛷᛸ(r1, i2, andIncrement, this);
                        if (obj3 != r8) {
                            if (obj3 == r10) {
                                if (andIncrement < r2.ᲇᲈᛱᛵ()) {
                                    r1.ᲈᛵᲇᛶ();
                                }
                                ᛲᲀᛴᲀ r3 = (ᛲᲀᛴᲀ) ᲁᲁᛴ.ᛷᲈᛸᲀ.get(r2);
                                while (true) {
                                    if (r2.ᲈᛶᛱᛳ(ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(r2, ᲁᲁᛴ.ᲈᛶᛱᛳ), true)) {
                                        ᛶᛴᛲᛵ r4 = this.ᛲᛲᛸᲈ;
                                        this.ᛲᛲᛸᲈ = null;
                                        this.ᛴᛱᛲᛵ = ᲁᛶᛸᛶ.ᲁᲈᛳᛸ;
                                        Throwable th2 = r7.ᛷᲈᛸᲀ();
                                        if (th2 != null) {
                                            r4.ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(th2));
                                            break;
                                        }
                                        r4.ᛷᲈᛸᲀ(Boolean.FALSE);
                                        break;
                                    }
                                    long andIncrement2 = ᲁᲁᛴ.ᲁᲈᲁᛶ.getAndIncrement(r2);
                                    long j3 = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
                                    long j4 = andIncrement2 / j3;
                                    int i3 = (int) (andIncrement2 % j3);
                                    if (r3.ᛸᛲᛵᲁ != j4) {
                                        ᛲᲀᛴᲀ r9 = r2.ᛲᛲᛸᲈ(j4, r3);
                                        if (r9 != null) {
                                            r3 = r9;
                                        } else {
                                            continue;
                                        }
                                    }
                                    Object obj4 = r2.ᛱᛸᛷᛸ(r3, i3, andIncrement2, this);
                                    if (obj4 == ᲁᛶᛸᛶ.ᛶᛲᲁᲀ) {
                                        ᲈᛵᲇᛶ(r3, i3);
                                        break;
                                    }
                                    if (obj4 == ᲁᛶᛸᛶ.ᛲᛴᲁᛷ) {
                                        if (andIncrement2 < r2.ᲇᲈᛱᛵ()) {
                                            r3.ᲈᛵᲇᛶ();
                                        }
                                    } else {
                                        if (obj4 == ᲁᛶᛸᛶ.ᲁᛱᲇᛳ) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        r3.ᲈᛵᲇᛶ();
                                        this.ᛴᛱᛲᛵ = obj4;
                                    }
                                }
                            } else {
                                r1.ᲈᛵᲇᛶ();
                                this.ᛴᛱᛲᛵ = obj3;
                            }
                            this.ᛲᛲᛸᲈ = null;
                            r11.ᛶᛲᲁᲀ(Boolean.TRUE, null);
                            break;
                        }
                        ᲈᛵᲇᛶ(r1, i2);
                        return r11.ᲁᛵᲀᛵ();
                    } catch (Throwable th3) {
                        r11.ᛱᛸᛷᛸ();
                        throw th3;
                    }
                }
                if (andIncrement < r7.ᲇᲈᛱᛵ()) {
                    r1.ᲈᛵᲇᛶ();
                }
                r0 = r1;
            }
        }
        return Boolean.valueOf(z);
    }

    public final Object ᲇᛲᛲᛳ() {
        Object obj = this.ᛴᛱᛲᛵ;
        ᛸᛲᲈᛴ r1 = ᲁᛶᛸᛶ.ᲇᲈᛱᛵ;
        if (obj == r1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("`hasNext()` has not been invoked");
            return null;
        }
        this.ᛴᛱᛲᛵ = r1;
        if (obj != ᲁᛶᛸᛶ.ᲁᲈᛳᛸ) {
            return obj;
        }
        Throwable th = this.ᲁᲈᲁᛶ.ᛶᛲᲁᲀ();
        int i = ᛵᲈᛶᛱ.ᛶᛴᛵᲁ;
        throw th;
    }

    @Override // yyds.ᲁᛳᛵᛶ
    public final void ᲈᛵᲇᛶ(ᛱᲁᲇᛱ r1, int i) {
        ᛶᛴᛲᛵ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ(r1, i);
        }
    }
}
