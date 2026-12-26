package yyds;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛷᛸᲈ extends CancellationException {
    public final transient ᛱᲈᲀᲈ ᛴᛱᛲᛵ;

    public ᲈᛷᛸᲈ(String str, Throwable th, ᛱᲈᲀᲈ r3) {
        super(str);
        this.ᛴᛱᛲᛵ = r3;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ᲈᛷᛸᲈ)) {
            return false;
        }
        ᲈᛷᛸᲈ r3 = (ᲈᛷᛸᲈ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.getMessage(), getMessage()) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᛴᛱᛲᛵ, this.ᛴᛱᛲᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        int iHashCode = (this.ᛴᛱᛲᛵ.hashCode() + (getMessage().hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.ᛴᛱᛲᛵ;
    }
}
