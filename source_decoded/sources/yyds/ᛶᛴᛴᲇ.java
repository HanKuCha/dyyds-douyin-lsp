package yyds;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᛴᲇ extends ᛴᛶᛲᛳ implements ᲇᲈᛲᲈ {
    public final Handler ᛲᛲᛸᲈ;
    public final boolean ᛸᛳᛱᛷ;
    public final ᛶᛴᛴᲇ ᲀᛵᛵᲁ;
    public final String ᲁᲈᲁᛶ;

    public ᛶᛴᛴᲇ(Handler handler, String str, boolean z) {
        this.ᛲᛲᛸᲈ = handler;
        this.ᲁᲈᲁᛶ = str;
        this.ᛸᛳᛱᛷ = z;
        this.ᲀᛵᛵᲁ = z ? this : new ᛶᛴᛴᲇ(handler, str, true);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛶᛴᛴᲇ)) {
            return false;
        }
        ᛶᛴᛴᲇ r3 = (ᛶᛴᛴᲇ) obj;
        return r3.ᛲᛲᛸᲈ == this.ᛲᛲᛸᲈ && r3.ᛸᛳᛱᛷ == this.ᛸᛳᛱᛷ;
    }

    public final int hashCode() {
        return System.identityHashCode(this.ᛲᛲᛸᲈ) ^ (this.ᛸᛳᛱᛷ ? 1231 : 1237);
    }

    @Override // yyds.ᛴᛶᛲᛳ
    public final String toString() {
        ᛶᛴᛴᲇ r0;
        String str;
        ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        ᛶᛴᛴᲇ r2 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
        if (this == r2) {
            str = "Dispatchers.Main";
        } else {
            try {
                r0 = r2.ᲀᛵᛵᲁ;
            } catch (UnsupportedOperationException unused) {
                r0 = null;
            }
            str = this == r0 ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.ᲁᲈᲁᛶ;
        if (string == null) {
            string = this.ᛲᛲᛸᲈ.toString();
        }
        if (!this.ᛸᛳᛱᛷ) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // yyds.ᛴᛶᛲᛳ
    public final void ᛱᛸᛷᛸ(ᲁᲇᛷᛱ r2, Runnable runnable) {
        if (this.ᛲᛲᛸᲈ.post(runnable)) {
            return;
        }
        ᛶᲈᛸ(r2, runnable);
    }

    public final void ᛶᲈᛸ(ᲁᲇᛷᛱ r4, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        ᛵᛳᛵᛶ r3 = (ᛵᛳᛵᛶ) r4.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
        if (r3 != null) {
            r3.ᲇᛲᛲᛳ(cancellationException);
        }
        ᛳᛶᲈᲇ r5 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        ᛷᲀᛸᛱ.ᛲᛲᛸᲈ.ᛱᛸᛷᛸ(r4, runnable);
    }

    @Override // yyds.ᲇᲈᛲᲈ
    public final void ᛸᛳᛶᲁ(long j, ᛶᛴᛲᛵ r7) {
        ᛲᲀᛱᲁ r0 = new ᛲᲀᛱᲁ((byte) 4, r7, this, false);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.ᛲᛲᛸᲈ.postDelayed(r0, j)) {
            r7.ᲇᲈᛷᲈ(new ᲁᛱᲀᲈ((Object) this, (Object) r0, (byte) 17));
        } else {
            ᛶᲈᛸ(r7.ᲀᛵᛵᲁ, r0);
        }
    }

    @Override // yyds.ᲇᲈᛲᲈ
    public final ᛳᛸᲈᛴ ᛸᛴᲈᛳ(long j, final Runnable runnable, ᲁᲇᛷᛱ r7) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.ᛲᛲᛸᲈ.postDelayed(runnable, j)) {
            return new ᛳᛸᲈᛴ() { // from class: yyds.ᛱᛳᛷᛴ
                @Override // yyds.ᛳᛸᲈᛴ
                public final void ᛶᛴᛵᲁ() {
                    this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ.removeCallbacks(runnable);
                }
            };
        }
        ᛶᲈᛸ(r7, runnable);
        return ᛶᛳᛴᲁ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛴᛶᛲᛳ
    public final boolean ᲇᛵᲀᛷ(ᲁᲇᛷᛱ r1) {
        return (this.ᛸᛳᛱᛷ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), this.ᛲᛲᛸᲈ.getLooper())) ? false : true;
    }

    public ᛶᛴᛴᲇ(Handler handler) {
        this(handler, null, false);
    }
}
