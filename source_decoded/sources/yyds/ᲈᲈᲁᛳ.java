package yyds;

import java.lang.reflect.Method;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲈᲁᛳ implements ᲈᛲᛶᛱ {
    public volatile ᲈᛲᛶᛱ ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;
    public final LinkedBlockingQueue ᛷᲈᛸᲀ;
    public Method ᛸᛳᛱᛷ;
    public ᛵᲇᛸᲀ ᲀᛵᛵᲁ;
    public final boolean ᲁᲈᛳᛸ;
    public Boolean ᲁᲈᲁᛶ;

    public ᲈᲈᲁᛳ(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z) {
        this.ᛴᛱᛲᛵ = str;
        this.ᛷᲈᛸᲀ = linkedBlockingQueue;
        this.ᲁᲈᛳᛸ = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return obj != null && ᲈᲈᲁᛳ.class == obj.getClass() && this.ᛴᛱᛲᛵ.equals(((ᲈᲈᲁᛳ) obj).ᛴᛱᛲᛵ);
        }
        return true;
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final String getName() {
        return this.ᛴᛱᛲᛵ;
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode();
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᛲᛲᛸᲈ(String str) {
        ᛲᛴᲁᛷ().ᛲᛲᛸᲈ(str);
    }

    public final ᲈᛲᛶᛱ ᛲᛴᲁᛷ() {
        if (this.ᛲᛲᛸᲈ != null) {
            return this.ᛲᛲᛸᲈ;
        }
        if (this.ᲁᲈᛳᛸ) {
            return ᲁᛴᲀᛸ.ᛴᛱᛲᛵ;
        }
        ᛵᲇᛸᲀ r0 = this.ᲀᛵᛵᲁ;
        if (r0 != null) {
            return r0;
        }
        LinkedBlockingQueue linkedBlockingQueue = this.ᛷᲈᛸᲀ;
        ᛵᲇᛸᲀ r1 = new ᛵᲇᛸᲀ();
        r1.ᛲᛲᛸᲈ = this;
        r1.ᛴᛱᛲᛵ = this.ᛴᛱᛲᛵ;
        r1.ᲁᲈᲁᛶ = linkedBlockingQueue;
        this.ᲀᛵᛵᲁ = r1;
        return r1;
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᛴᛱᛲᛵ(String str, Object... objArr) {
        ᛲᛴᲁᛷ().ᛴᛱᛲᛵ(str, objArr);
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᛶᛲᲁᲀ(String str) {
        ᛲᛴᲁᛷ().ᛶᛲᲁᲀ(str);
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᛶᛴᛵᲁ(ᛳᛷᲈᛵ r1, Boolean bool) {
        ᛲᛴᲁᛷ().ᛶᛴᛵᲁ(r1, bool);
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final boolean ᛷᲈᛸᲀ() {
        return ᛲᛴᲁᛷ().ᛷᲈᛸᲀ();
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final boolean ᛸᛲᛵᲁ() {
        return ᛲᛴᲁᛷ().ᛸᛲᛵᲁ();
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final boolean ᛸᛳᛱᛷ() {
        return ᛲᛴᲁᛷ().ᛸᛳᛱᛷ();
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final boolean ᲀᛵᛵᲁ(int i) {
        return ᛲᛴᲁᛷ().ᲀᛵᛵᲁ(i);
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final boolean ᲁᛱᲇᛳ() {
        return ᛲᛴᲁᛷ().ᲁᛱᲇᛳ();
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᲁᲈᛳᛸ(String str) {
        ᛲᛴᲁᛷ().ᲁᲈᛳᛸ(str);
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᲁᲈᲁᛶ(String str) {
        ᛲᛴᲁᛷ().ᲁᲈᲁᛶ(str);
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final boolean ᲇᛲᛲᛳ() {
        return ᛲᛴᲁᛷ().ᲇᛲᛲᛳ();
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᲇᛸᛵᛶ(String str, Throwable th) {
        ᛲᛴᲁᛷ().ᲇᛸᛵᛶ(str, th);
    }

    public final boolean ᲇᲈᛱᛵ() {
        Boolean bool;
        Boolean bool2 = this.ᲁᲈᲁᛶ;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        try {
            this.ᛸᛳᛱᛷ = this.ᛲᛲᛸᲈ.getClass().getMethod("log", ᲁᛳᲈᛵ.class);
            bool = Boolean.TRUE;
            this.ᲁᲈᲁᛶ = bool;
        } catch (NoSuchMethodException unused) {
            bool = Boolean.FALSE;
            this.ᲁᲈᲁᛶ = bool;
        }
        return bool.booleanValue();
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᲈᛵᲇᛶ(String str, Object... objArr) {
        ᛲᛴᲁᛷ().ᲈᛵᲇᛶ(str, objArr);
    }
}
