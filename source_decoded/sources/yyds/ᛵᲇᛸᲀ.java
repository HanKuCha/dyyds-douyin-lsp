package yyds;

import java.io.Serializable;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲇᛸᲀ implements ᲈᛲᛶᛱ, Serializable {
    public ᲈᲈᲁᛳ ᛲᛲᛸᲈ;
    public String ᛴᛱᛲᛵ;
    public LinkedBlockingQueue ᲁᲈᲁᛶ;

    @Override // yyds.ᲈᛲᛶᛱ
    public final String getName() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᛲᛲᛸᲈ(String str) {
        ᲇᲈᛱᛵ(4, null);
    }

    public final void ᛲᛴᲁᛷ(int i, String str, Object[] objArr) {
        Throwable th = null;
        if (objArr.length != 0) {
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                th = (Throwable) obj;
            }
        }
        if (th == null) {
            ᲇᲈᛱᛵ(i, objArr);
            return;
        }
        if (objArr.length == 0) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("non-sensical empty or null argument array");
            return;
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        if (length > 0) {
            System.arraycopy(objArr, 0, objArr2, 0, length);
        }
        ᲇᲈᛱᛵ(i, objArr2);
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᛴᛱᛲᛵ(String str, Object... objArr) {
        ᛲᛴᲁᛷ(5, str, objArr);
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᛶᛲᲁᲀ(String str) {
        ᲇᲈᛱᛵ(4, null);
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᛶᛴᛵᲁ(ᛳᛷᲈᛵ r2, Boolean bool) {
        ᲇᲈᛱᛵ(5, new Object[]{r2, bool});
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final boolean ᛷᲈᛸᲀ() {
        return true;
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final boolean ᛸᛲᛵᲁ() {
        return true;
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final boolean ᛸᛳᛱᛷ() {
        return true;
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final boolean ᲁᛱᲇᛳ() {
        return true;
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᲁᲈᛳᛸ(String str) {
        ᲇᲈᛱᛵ(4, new Object[]{str});
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᲁᲈᲁᛶ(String str) {
        ᲇᲈᛱᛵ(5, new Object[]{str});
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final boolean ᲇᛲᛲᛳ() {
        return true;
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᲇᛸᛵᛶ(String str, Throwable th) {
        ᲇᲈᛱᛵ(2, null);
    }

    public final void ᲇᲈᛱᛵ(int i, Object[] objArr) {
        ᲁᛳᲈᛵ r0 = new ᲁᛳᲈᛵ();
        System.currentTimeMillis();
        r0.ᛶᛴᛵᲁ = i;
        r0.ᲈᛵᲇᛶ = this.ᛲᛲᛸᲈ;
        Thread.currentThread().getName();
        r0.ᲇᛲᛲᛳ = objArr;
        this.ᲁᲈᲁᛶ.add(r0);
    }

    @Override // yyds.ᲈᛲᛶᛱ
    public final void ᲈᛵᲇᛶ(String str, Object... objArr) {
        ᛲᛴᲁᛷ(4, str, objArr);
    }
}
