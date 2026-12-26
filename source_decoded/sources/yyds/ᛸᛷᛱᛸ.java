package yyds;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛷᛱᛸ implements ᛷᲇᛷᛳ {
    public ᲈᛲᲀ ᛲᛴᲁᛷ;
    public boolean ᛵᛷᛶ;
    public ᛳᲈᲇᛶ ᛵᲇᛴᲇ;
    public ᛱᛴᛶᛲ ᛶᛱᛳᛸ;
    public final ᛷᛵᛳᛱ ᛶᛲᲁᲀ;
    public final ᛷᛵᛳᛱ ᛷᲈᛸᲀ;
    public final ᛸᲀᲈᛷ ᛸᛳᛱᛷ;
    public ᛳᛶᛴᲁ ᛸᛳᛶᲁ;
    public boolean ᛸᛴᲈᛳ;
    public final ᛱᛸᲈ ᲀᛵᛵᲁ;
    public int ᲁᛵᲀᛵ;
    public final ᛷᛵᛳᛱ ᲁᲈᛳᛸ;
    public final ᛱᛸᲈ ᲁᲈᲁᛶ;
    public boolean ᲇᲈᛱᛵ;
    public volatile boolean ᲇᲈᛷᲈ;
    public ᛴᛸᛴᛴ ᲈᛴᛱᲇ;
    public boolean ᲈᛶᛱᛳ;
    public final ᛵᲀᲈᛱ ᛴᛱᛲᛵ = new ᛵᲀᲈᛱ(new ArrayList(2));
    public final ᛳᛳᛴᛷ ᛲᛲᛸᲈ = new ᛳᛳᛴᛷ();
    public final AtomicInteger ᲁᛱᲇᛳ = new AtomicInteger();

    public ᛸᛷᛱᛸ(ᛷᛵᛳᛱ r3, ᛷᛵᛳᛱ r4, ᛷᛵᛳᛱ r5, ᛷᛵᛳᛱ r6, ᛱᛸᲈ r7, ᛱᛸᲈ r8, ᛸᲀᲈᛷ r9) {
        this.ᛷᲈᛸᲀ = r3;
        this.ᲁᲈᛳᛸ = r4;
        this.ᛶᛲᲁᲀ = r6;
        this.ᲀᛵᛵᲁ = r7;
        this.ᲁᲈᲁᛶ = r8;
        this.ᛸᛳᛱᛷ = r9;
    }

    public final synchronized void ᛲᛲᛸᲈ(ᛲᛴᲈᛸ r4) {
        this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ();
        this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ.remove(new ᲁᛷᲁᲁ(r4, ᛴᛵᲈᛷ.ᲇᛲᛲᛳ));
        if (this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ.isEmpty()) {
            if (!ᲇᛸᛵᛶ()) {
                this.ᲇᲈᛷᲈ = true;
                ᛱᛴᛶᛲ r0 = this.ᛶᛱᛳᛸ;
                r0.ᛵᛸᛵᛴ = true;
                ᲇᛲᛷᛱ r5 = r0.ᲀᲈᛳᲁ;
                if (r5 != null) {
                    r5.cancel();
                }
                ᛱᛸᲈ r6 = this.ᲀᛵᛵᲁ;
                ᲈᛲᲀ r1 = this.ᛲᛴᲁᛷ;
                synchronized (r6) {
                    ᲀᛳᛱᛵ r2 = r6.ᛶᛴᛵᲁ;
                    r2.getClass();
                    HashMap map = r2.ᛶᛴᛵᲁ;
                    if (this == map.get(r1)) {
                        map.remove(r1);
                    }
                }
            }
            if ((this.ᲈᛶᛱᛳ || this.ᛸᛴᲈᛳ) && this.ᲁᛱᲇᛳ.get() == 0) {
                ᛴᛱᛲᛵ();
            }
        }
    }

    public final synchronized void ᛴᛱᛲᛵ() {
        boolean z;
        if (this.ᛲᛴᲁᛷ == null) {
            throw new IllegalArgumentException();
        }
        this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ.clear();
        this.ᛲᛴᲁᛷ = null;
        this.ᲈᛴᛱᲇ = null;
        this.ᛸᛳᛶᲁ = null;
        this.ᛸᛴᲈᛳ = false;
        this.ᲇᲈᛷᲈ = false;
        this.ᲈᛶᛱᛳ = false;
        ᛱᛴᛶᛲ r2 = this.ᛶᛱᛳᛸ;
        ᲀᲈᛲᛱ r3 = r2.ᲁᲈᛳᛸ;
        synchronized (r3) {
            try {
                r3.ᛶᛴᛵᲁ = true;
                z = r3.ᛶᛴᛵᲁ();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            r2.ᲀᛵᛵᲁ();
        }
        this.ᛶᛱᛳᛸ = null;
        this.ᛵᲇᛴᲇ = null;
        this.ᲁᛵᲀᛵ = 0;
        this.ᛸᛳᛱᛷ.ᲇᛵᲀᛷ(this);
    }

    public final synchronized void ᛶᛴᛵᲁ(ᛲᛴᲈᛸ r3, ᲇᛵᛲᛴ r4) {
        this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ();
        this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ.add(new ᲁᛷᲁᲁ(r3, r4));
        byte b = 1;
        if (this.ᲈᛶᛱᛳ) {
            ᛸᛲᛵᲁ(1);
            ᛵᛷᲇᛴ r0 = new ᛵᛷᲇᛴ(this, r3, b);
            r4.getClass();
            ᲀᛵᛴᛶ.ᲁᛵᛵᛶ(r0);
        } else if (this.ᛸᛴᲈᛳ) {
            ᛸᛲᛵᲁ(1);
            ᛵᛷᲇᛴ r1 = new ᛵᛷᲇᛴ(this, r3, (byte) 0);
            r4.getClass();
            ᲀᛵᛴᛶ.ᲁᛵᛵᛶ(r1);
        } else {
            ᲀᛵᛴᛶ.ᲁᲈᲁᛶ("Cannot add callbacks to a cancelled EngineJob", !this.ᲇᲈᛷᲈ);
        }
    }

    public final synchronized void ᛸᛲᛵᲁ(int i) {
        ᛴᛸᛴᛴ r3;
        ᲀᛵᛴᛶ.ᲁᲈᲁᛶ("Not yet complete!", ᲇᛸᛵᛶ());
        if (this.ᲁᛱᲇᛳ.getAndAdd(i) == 0 && (r3 = this.ᲈᛴᛱᲇ) != null) {
            r3.ᛶᛴᛵᲁ();
        }
    }

    @Override // yyds.ᛷᲇᛷᛳ
    public final ᛳᛳᛴᛷ ᲇᛲᛲᛳ() {
        return this.ᛲᛲᛸᲈ;
    }

    public final boolean ᲇᛸᛵᛶ() {
        return this.ᛸᛴᲈᛳ || this.ᲈᛶᛱᛳ || this.ᲇᲈᛷᲈ;
    }

    public final void ᲈᛵᲇᛶ() {
        ᛴᛸᛴᛴ r0;
        synchronized (this) {
            this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ();
            ᲀᛵᛴᛶ.ᲁᲈᲁᛶ("Not yet complete!", ᲇᛸᛵᛶ());
            int iDecrementAndGet = this.ᲁᛱᲇᛳ.decrementAndGet();
            ᲀᛵᛴᛶ.ᲁᲈᲁᛶ("Can't decrement below 0", iDecrementAndGet >= 0);
            if (iDecrementAndGet == 0) {
                r0 = this.ᲈᛴᛱᲇ;
                ᛴᛱᛲᛵ();
            } else {
                r0 = null;
            }
        }
        if (r0 != null) {
            r0.ᲇᛲᛲᛳ();
        }
    }
}
