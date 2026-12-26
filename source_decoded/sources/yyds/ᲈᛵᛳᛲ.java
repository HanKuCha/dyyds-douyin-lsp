package yyds;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᛳᛲ extends ᛴᛶᛲᛳ implements ᲇᲈᛲᲈ {
    private volatile /* synthetic */ int runningWorkers$volatile;
    public final /* synthetic */ ᲇᲈᛲᲈ ᛲᛲᛸᲈ;
    public final Object ᛷᲈᛸᲀ;
    public final int ᛸᛳᛱᛷ;
    public final ᛱᛲᛵᛷ ᲀᛵᛵᲁ;
    public final ᛴᛶᛲᛳ ᲁᲈᲁᛶ;
    public static final /* synthetic */ AtomicIntegerFieldUpdater ᲁᲈᛳᛸ = AtomicIntegerFieldUpdater.newUpdater(ᲈᛵᛳᛲ.class, "runningWorkers$volatile");
    public static final /* synthetic */ long ᛶᛲᲁᲀ = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.objectFieldOffset(ᲈᛵᛳᛲ.class.getDeclaredField("runningWorkers$volatile"));

    /* JADX WARN: Multi-variable type inference failed */
    public ᲈᛵᛳᛲ(ᛴᛶᛲᛳ r2, int i) {
        ᲇᲈᛲᲈ r0 = r2 instanceof ᲇᲈᛲᲈ ? (ᲇᲈᛲᲈ) r2 : null;
        this.ᛲᛲᛸᲈ = r0 == null ? ᛶᛷᲇᛶ.ᛶᛴᛵᲁ : r0;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = i;
        this.ᲀᛵᛵᲁ = new ᛱᛲᛵᛷ();
        this.ᛷᲈᛸᲀ = new Object();
    }

    @Override // yyds.ᛴᛶᛲᛳ
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ᲁᲈᲁᛶ);
        sb.append(".limitedParallelism(");
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᛸᛳᛱᛷ, ')');
    }

    @Override // yyds.ᛴᛶᛲᛳ
    public final void ᛱᛸᛷᛸ(ᲁᲇᛷᛱ r4, Runnable runnable) {
        boolean z;
        Runnable runnable2;
        this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ(runnable);
        if (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(this, ᛶᛲᲁᲀ) < this.ᛸᛳᛱᛷ) {
            synchronized (this.ᛷᲈᛸᲀ) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ᲁᲈᛳᛸ;
                if (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(this, ᛶᛲᲁᲀ) >= this.ᛸᛳᛱᛷ) {
                    z = false;
                } else {
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                    z = true;
                }
            }
            if (!z || (runnable2 = ᛶᲈᛸ()) == null) {
                return;
            }
            this.ᲁᲈᲁᛶ.ᛱᛸᛷᛸ(this, new ᛲᲀᛱᲁ((Object) this, (Object) runnable2, (byte) 6));
        }
    }

    public final Runnable ᛶᲈᛸ() {
        while (true) {
            Runnable runnable = (Runnable) this.ᲀᛵᛵᲁ.ᛸᛲᛵᲁ();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.ᛷᲈᛸᲀ) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ᲁᲈᛳᛸ;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // yyds.ᲇᲈᛲᲈ
    public final void ᛸᛳᛶᲁ(long j, ᛶᛴᛲᛵ r3) {
        this.ᛲᛲᛸᲈ.ᛸᛳᛶᲁ(j, r3);
    }

    @Override // yyds.ᲇᲈᛲᲈ
    public final ᛳᛸᲈᛴ ᛸᛴᲈᛳ(long j, Runnable runnable, ᲁᲇᛷᛱ r4) {
        return this.ᛲᛲᛸᲈ.ᛸᛴᲈᛳ(j, runnable, r4);
    }
}
