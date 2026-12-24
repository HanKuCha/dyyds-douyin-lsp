package yyds;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛲᛶᛳᛱ implements ᲀᛴᛲᛴ, ᛴᲈᲁᲈ {
    public final ᛶᲀᲇᲁ ᛲᛲᛸᲈ;
    public final ᲁᲇᛷᛱ ᛴᛱᛲᛵ;
    public ᛲᛶᛵᛴ ᛸᛳᛱᛷ;
    public final ᛲᲁᲇᛱ ᲁᲈᲁᛶ;

    public ᛲᛶᛳᛱ(ᲁᲇᛷᛱ r1, ᛶᲀᲇᲁ r2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(r1.ᲇᲀᛴᛸ(this));
    }

    @Override // yyds.ᲁᛴᲀᛳ
    public final ᛱᛶᛸᲀ getKey() {
        return ᛶᲀᲇᛶ.ᲈᛴᛱᲇ;
    }

    @Override // yyds.ᲀᛴᛲᛴ
    public final void ᛲᛲᛸᲈ() {
        ᛲᛶᛵᛴ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            r0.ᲇᲈᛷᲈ(new ᲀᛴᛷᛸ((byte) 1));
        }
        this.ᛸᛳᛱᛷ = null;
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᛴᲀᛳ ᛳᲈᲁᛲ(ᛱᛶᛸᲀ r1) {
        return ᛷᛴᛱᲀ.ᲁᛱᲇᛳ(this, r1);
    }

    @Override // yyds.ᲀᛴᛲᛴ
    public final void ᛶᛴᛵᲁ() {
        ᛲᛶᛵᛴ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            r0.ᲇᲈᛷᲈ(cancellationException);
        }
        this.ᛸᛳᛱᛷ = ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, this.ᲁᲈᲁᛶ, this.ᛲᛲᛸᲈ);
    }

    @Override // yyds.ᛴᲈᲁᲈ
    public final void ᲀᛵᛵᲁ(Throwable th, ᲁᲇᛷᛱ r5) throws Throwable {
        ᛸᛸᲁᛸ r0 = (ᛸᛸᲁᛸ) r5.ᛳᲈᲁᛲ(ᛸᛸᲁᛸ.ᛲᛲᛸᲈ);
        if (r0 != null) {
            ᛳᛱᛶᛸ.ᛸᛴᲈᛳ(th, new ᲀᛶᛱᲀ((Object) r0, (Object) this, (byte) 2));
        }
        ᛴᲈᲁᲈ r3 = (ᛴᲈᲁᲈ) this.ᛴᛱᛲᛵ.ᛳᲈᲁᛲ(ᛶᲀᲇᛶ.ᲈᛴᛱᲇ);
        if (r3 == null) {
            throw th;
        }
        r3.ᲀᛵᛵᲁ(th, r5);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᲇᛷᛱ ᲁᛱᲇᛳ(ᛱᛶᛸᲀ r1) {
        return ᛷᛴᛱᲀ.ᲇᲈᛷᲈ(this, r1);
    }

    @Override // yyds.ᲀᛴᛲᛴ
    public final void ᲁᲈᲁᛶ() {
        ᛲᛶᛵᛴ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            r0.ᲇᲈᛷᲈ(new ᲀᛴᛷᛸ((byte) 1));
        }
        this.ᛸᛳᛱᛷ = null;
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final Object ᲇᛸᛵᛶ(Object obj, ᛶᲀᲇᲁ r2) {
        return r2.ᛴᛱᛲᛵ(obj, this);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᲇᛷᛱ ᲇᲀᛴᛸ(ᲁᲇᛷᛱ r1) {
        return ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(this, r1);
    }
}
