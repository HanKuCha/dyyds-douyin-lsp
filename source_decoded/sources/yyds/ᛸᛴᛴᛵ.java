package yyds;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᛴᛴᛵ extends ᛸᲀᛳᛲ {
    public int ᲁᲈᲁᛶ;

    public ᛸᛴᛴᛵ(int i) {
        super(0L, false);
        this.ᲁᲈᲁᛶ = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ᛴᛷᛴᛸ r0 = (ᛴᛷᛴᛸ) ᛸᛲᛵᲁ();
            ᲀᛶᛲᲀ r1 = r0.ᲀᛵᛵᲁ;
            Object obj = r0.ᲁᲈᛳᛸ;
            ᲁᲇᛷᛱ r2 = r1.ᛶᛴᛵᲁ();
            Object obj2 = ᛲᛸᛸᛲ.ᲈᛴᛱᲇ(r2, obj);
            ᛵᛳᛵᛶ r4 = null;
            ᲀᛷᛱᛱ r3 = obj2 != ᛲᛸᛸᛲ.ᛸᛲᛵᲁ ? ᛴᛸᛳᛶ.ᛲᲀᛳᛶ(r1, r2, obj2) : null;
            try {
                ᲁᲇᛷᛱ r5 = r1.ᛶᛴᛵᲁ();
                Object obj3 = ᛸᛳᛱᛷ();
                Throwable th = ᲇᛸᛵᛶ(obj3);
                if (th == null) {
                    int i = this.ᲁᲈᲁᛶ;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        r4 = (ᛵᛳᛵᛶ) r5.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
                    }
                }
                if (r4 != null && !r4.ᲈᛵᲇᛶ()) {
                    CancellationException cancellationException = r4.ᛵᛷᛶ();
                    ᲇᛲᛲᛳ(cancellationException);
                    r1.ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(cancellationException));
                } else if (th != null) {
                    r1.ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(th));
                } else {
                    r1.ᛷᲈᛸᲀ(ᛴᛱᛲᛵ(obj3));
                }
                if (r3 == null || r3.ᛳᛵᲀᛶ()) {
                }
            } finally {
                if (r3 == null || r3.ᛳᛵᲀᛶ()) {
                    ᛲᛸᛸᛲ.ᲁᛵᲀᛵ(r2, obj2);
                }
            }
        } catch (Throwable th2) {
            ᲁᲈᲁᛶ(th2);
        }
    }

    public Object ᛴᛱᛲᛵ(Object obj) {
        return obj;
    }

    public abstract ᛲᛲᛷ ᛸᛲᛵᲁ();

    public abstract Object ᛸᛳᛱᛷ();

    public final void ᲁᲈᲁᛶ(Throwable th) {
        ᛲᲈᛴᛵ.ᲁᲈᲁᛶ(new ᲁᛱᲇᛴ("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), ᛸᛲᛵᲁ().ᛶᛴᛵᲁ());
    }

    public void ᲇᛲᛲᛳ(CancellationException cancellationException) {
    }

    public Throwable ᲇᛸᛵᛶ(Object obj) {
        ᲈᛸᛷᛶ r2 = obj instanceof ᲈᛸᛷᛶ ? (ᲈᛸᛷᛶ) obj : null;
        if (r2 != null) {
            return r2.ᛶᛴᛵᲁ;
        }
        return null;
    }
}
