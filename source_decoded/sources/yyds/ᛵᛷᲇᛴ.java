package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛷᲇᛴ implements Runnable {
    public final ᛲᛴᲈᛸ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛸᛷᛱᛸ ᲁᲈᲁᛶ;

    public /* synthetic */ ᛵᛷᲇᛴ(ᛸᛷᛱᛸ r1, ᛲᛴᲈᛸ r2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = r1;
        this.ᛲᛲᛸᲈ = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛲᛴᲈᛸ r0 = this.ᛲᛲᛸᲈ;
                r0.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ();
                synchronized (r0.ᲇᛲᛲᛳ) {
                    synchronized (this.ᲁᲈᲁᛶ) {
                        try {
                            if (this.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ.contains(new ᲁᛷᲁᲁ(this.ᛲᛲᛸᲈ, ᛴᛵᲈᛷ.ᲇᛲᛲᛳ))) {
                                ᛸᛷᛱᛸ r2 = this.ᲁᲈᲁᛶ;
                                ᛲᛴᲈᛸ r3 = this.ᛲᛲᛸᲈ;
                                r2.getClass();
                                try {
                                    r3.ᛸᛳᛱᛷ(r2.ᛵᲇᛴᲇ, 5);
                                } catch (Throwable th) {
                                    throw new ᛱᛵᛳᛱ(th);
                                }
                            }
                            this.ᲁᲈᲁᛶ.ᲈᛵᲇᛶ();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return;
            default:
                ᛲᛴᲈᛸ r1 = this.ᛲᛲᛸᲈ;
                r1.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ();
                synchronized (r1.ᲇᛲᛲᛳ) {
                    synchronized (this.ᲁᲈᲁᛶ) {
                        try {
                            if (this.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ.contains(new ᲁᛷᲁᲁ(this.ᛲᛲᛸᲈ, ᛴᛵᲈᛷ.ᲇᛲᛲᛳ))) {
                                this.ᲁᲈᲁᛶ.ᲈᛴᛱᲇ.ᛶᛴᛵᲁ();
                                ᛸᛷᛱᛸ r4 = this.ᲁᲈᲁᛶ;
                                ᛲᛴᲈᛸ r5 = this.ᛲᛲᛸᲈ;
                                r4.getClass();
                                try {
                                    r5.ᲀᛵᛵᲁ(r4.ᲈᛴᛱᲇ, r4.ᲁᛵᲀᛵ);
                                    this.ᲁᲈᲁᛶ.ᛲᛲᛸᲈ(this.ᛲᛲᛸᲈ);
                                } catch (Throwable th3) {
                                    throw new ᛱᛵᛳᛱ(th3);
                                }
                            }
                            this.ᲁᲈᲁᛶ.ᲈᛵᲇᛶ();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                return;
        }
    }
}
