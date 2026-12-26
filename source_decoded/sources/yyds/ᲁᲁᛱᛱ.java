package yyds;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲁᛱᛱ implements ᛸᛳᛴᛲ {
    public final String ᛲᛲᛸᲈ;
    public final Context ᛴᛱᛲᛵ;
    public final ᛷᲀᛲᛶ ᛸᛳᛱᛷ = new ᛷᲀᛲᛶ(new ᛷᲀᛴᛱ(this, 10));
    public boolean ᲀᛵᛵᲁ;
    public final ᛳᲇᲈᛲ ᲁᲈᲁᛶ;

    public ᲁᲁᛱᛱ(Context context, String str, ᛳᲇᲈᛲ r3) {
        this.ᛴᛱᛲᛵ = context;
        this.ᛲᛲᛸᲈ = str;
        this.ᲁᲈᲁᛶ = r3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.ᛸᛳᛱᛷ.ᛲᛲᛸᲈ != ᛱᲇᛵ.ᲇᲈᛱᛵ) {
            ((ᛳᲈᲇᛴ) this.ᛸᛳᛱᛷ.getValue()).close();
        }
    }

    @Override // yyds.ᛸᛳᛴᛲ
    public final String getDatabaseName() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛸᛳᛴᛲ
    public final void setWriteAheadLoggingEnabled(boolean z) {
        if (this.ᛸᛳᛱᛷ.ᛲᛲᛸᲈ != ᛱᲇᛵ.ᲇᲈᛱᛵ) {
            ((ᛳᲈᲇᛴ) this.ᛸᛳᛱᛷ.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.ᲀᛵᛵᲁ = z;
    }

    @Override // yyds.ᛸᛳᛴᛲ
    public final ᛶᲁᲁᲁ ᲇᲈᛷᲈ() {
        return ((ᛳᲈᲇᛴ) this.ᛸᛳᛱᛷ.getValue()).ᲈᛵᲇᛶ(true);
    }
}
