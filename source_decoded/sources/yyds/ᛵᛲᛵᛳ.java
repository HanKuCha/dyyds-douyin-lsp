package yyds;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛲᛵᛳ extends ᲇᛳᛸᛱ implements ᛴᛱᛳᛱ, ᲀᲈᲇᛷ {
    public final ᲁᲁᛴ ᛸᛳᛱᛷ;

    public ᛵᛲᛵᛳ(ᲁᲇᛷᛱ r2, ᲁᲁᛴ r3) {
        super(r2, true);
        this.ᛸᛳᛱᛷ = r3;
    }

    @Override // yyds.ᲇᛳᛸᛱ
    public final void ᛲᛲᛱᲀ(Object obj) {
        this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ(null, false);
    }

    @Override // yyds.ᲀᲈᲇᛷ
    public final Object ᛸᛳᛶᲁ(Object obj) {
        return this.ᛸᛳᛱᛷ.ᛸᛳᛶᲁ(obj);
    }

    @Override // yyds.ᲀᲈᲇᛷ
    public final Object ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r2) {
        return this.ᛸᛳᛱᛷ.ᲁᲈᛳᛸ(obj, r2);
    }

    @Override // yyds.ᛴᛱᛳᛱ
    public final Object ᲁᲈᲁᛶ(ᛸᛶᛶᛳ r1) {
        return this.ᛸᛳᛱᛷ.ᲁᲈᲁᛶ(r1);
    }

    @Override // yyds.ᛱᲈᲀᲈ, yyds.ᛵᛳᛵᛶ
    public final void ᲇᛲᛲᛳ(CancellationException cancellationException) {
        Object obj = ᲇᛱᲈᛵ();
        if (obj instanceof ᲈᛸᛷᛶ) {
            return;
        }
        if ((obj instanceof ᲁᲇᲇᛶ) && ((ᲁᲇᲇᛶ) obj).ᲇᛸᛵᛶ()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new ᲈᛷᛸᲈ(ᲁᛵᛵᛶ(), null, this);
        }
        ᲇᲈᛷᲈ(cancellationException);
    }

    @Override // yyds.ᲇᛳᛸᛱ
    public final void ᲇᛴᲈᲈ(Throwable th, boolean z) {
        if (this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ(th, false) || z) {
            return;
        }
        ᛲᲈᛴᛵ.ᲁᲈᲁᛶ(th, this.ᲁᲈᲁᛶ);
    }

    @Override // yyds.ᛱᲈᲀᲈ
    public final void ᲇᲈᛷᲈ(CancellationException cancellationException) {
        this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ(cancellationException, true);
        ᲈᛴᛱᲇ(cancellationException);
    }
}
