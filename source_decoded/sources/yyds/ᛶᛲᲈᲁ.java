package yyds;

import android.database.SQLException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛲᲈᲁ implements ᲁᛵᛱᛲ, ᛲᛲᛶᛱ {
    public final ᛶᲀᲇᲁ ᛶᛴᛵᲁ;
    public ᛴᲀᛳᛷ ᛸᛲᛵᲁ;
    public final AtomicInteger ᲇᛲᛲᛳ = new AtomicInteger(0);
    public final ᛶᲇᛳᲈ ᲈᛵᲇᛶ;

    public ᛶᛲᲈᲁ(ᛶᲀᲇᲁ r1, ᛶᲇᛳᲈ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
    }

    @Override // yyds.ᲁᛵᛱᛲ
    public final ᛶᲇᛳᲈ ᛶᛴᛵᲁ() {
        return this.ᲈᛵᲇᛶ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛸᛲᛵᲁ(ᛴᲀᛳᛷ r8, ᛶᲀᲇᲁ r9, ᲀᛶᛲᲀ r10) {
        ᲇᛸᛵᛴ r0;
        if (r10 instanceof ᲇᛸᛵᛴ) {
            r0 = (ᲇᛸᛵᛴ) r10;
            int i = r0.ᲁᲈᛳᛸ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᲁᲈᛳᛸ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲇᛸᛵᛴ(this, r10);
            }
        } else {
            r0 = new ᲇᛸᛵᛴ(this, r10);
        }
        Object obj = r0.ᲀᛵᛵᲁ;
        int i2 = r0.ᲁᲈᛳᛸ;
        AtomicInteger atomicInteger = this.ᲇᛲᛲᛳ;
        boolean z = true;
        ᛶᲇᛳᲈ r6 = this.ᲈᛵᲇᛶ;
        try {
            if (i2 == 0) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                int iOrdinal = r8.ordinal();
                if (iOrdinal == 0) {
                    ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r6, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r6, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return null;
                    }
                    ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r6, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (atomicInteger.incrementAndGet() > 0) {
                    this.ᛸᛲᛵᲁ = r8;
                }
                Object obj2 = new ᲈᛳᛱᛱ(this);
                r0.ᛸᛳᛱᛷ = true;
                r0.ᲁᲈᛳᛸ = 1;
                obj = r9.ᛴᛱᛲᛵ(obj2, r0);
                Object obj3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                if (obj == obj3) {
                    return obj3;
                }
            } else {
                if (i2 != 1) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = r0.ᛸᛳᛱᛷ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.ᛸᛲᛵᲁ = null;
            }
            if (z) {
                ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r6, "END TRANSACTION");
                return obj;
            }
            ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r6, "ROLLBACK TRANSACTION");
            return obj;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    if (atomicInteger.decrementAndGet() == 0) {
                        this.ᛸᛲᛵᲁ = null;
                    }
                    ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r6, "ROLLBACK TRANSACTION");
                } catch (SQLException e) {
                    ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(th, e);
                }
                throw th2;
            }
        }
    }

    public final Boolean ᲇᛲᛲᛳ(ᛲᛲᛷ r1) {
        return Boolean.valueOf(this.ᛸᛲᛵᲁ != null || this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ());
    }

    public final Object ᲇᛸᛵᛶ(ᛴᲀᛳᛷ r3, ᛶᲀᲇᲁ r4, ᛸᛶᛶᛳ r5) {
        return this.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(new ᲈᛳᲁᲈ(this, r3, r4, null), r5);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // yyds.ᛲᛲᛶᛱ
    public final Object ᲈᛵᲇᛶ(String str, ᲀᛸᲁᛱ r8, ᲀᛶᛲᲀ r9) {
        ᲁᛸᲈᛸ r0;
        if (r9 instanceof ᲁᛸᲈᛸ) {
            r0 = (ᲁᛸᲈᛸ) r9;
            int i = r0.ᛶᛲᲁᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛶᛲᲁᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲁᛸᲈᛸ(this, r9);
            }
        } else {
            r0 = new ᲁᛸᲈᛸ(this, r9);
        }
        Object obj = r0.ᛷᲈᛸᲀ;
        int i2 = r0.ᛶᛲᲁᲀ;
        Object obj2 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            r0.ᛸᛳᛱᛷ = str;
            r0.ᲀᛵᛵᲁ = r8;
            r0.ᛶᛲᲁᲀ = 1;
            obj = ᲇᛲᛲᛳ(r0);
            if (obj != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return obj;
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        r8 = r0.ᲀᛵᛵᲁ;
        str = r0.ᛸᛳᛱᛷ;
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        if (((Boolean) obj).booleanValue()) {
            ᛶᛸᛲᛸ r10 = new ᛶᛸᛲᛸ(this, str, r8, null);
            r0.ᛸᛳᛱᛷ = null;
            r0.ᲀᛵᛵᲁ = null;
            r0.ᛶᛲᲁᲀ = 2;
            Object obj3 = this.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(r10, r0);
            return obj3 == obj2 ? obj2 : obj3;
        }
        ᛷᛱᲁᛵ r6 = this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(str);
        try {
            Object obj4 = r8.ᲁᲈᲁᛶ(r6);
            ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r6, null);
            return obj4;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r6, th);
                throw th2;
            }
        }
    }
}
