package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛷᲀᛸ extends ᛷᛱᲁᛵ {
    public final /* synthetic */ byte ᛸᛳᛱᛷ = 1;
    public final AutoCloseable ᲀᛵᛵᲁ;

    public ᛵᛷᲀᛸ(ᛶᲁᲁᲁ r2, String str) {
        super(r2, str);
        this.ᲀᛵᛵᲁ = new ᛲᛴᛶᛳ(r2.ᛴᛱᛲᛵ.compileStatement(str));
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.ᛸᛳᛱᛷ;
        AutoCloseable autoCloseable = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲈᲀᛸᛴ) autoCloseable).close();
                break;
            default:
                ((ᛲᛴᛶᛳ) autoCloseable).close();
                this.ᲁᲈᲁᛶ = true;
                break;
        }
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final int getColumnCount() {
        switch (this.ᛸᛳᛱᛷ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲈᲀᛸᛴ) this.ᲀᛵᛵᲁ).getColumnCount();
            default:
                ᲀᛵᛵᲁ();
                return 0;
        }
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final String getColumnName(int i) {
        switch (this.ᛸᛳᛱᛷ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲈᲀᛸᛴ) this.ᲀᛵᛵᲁ).getColumnName(i);
            default:
                ᲀᛵᛵᲁ();
                ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(21, "no row");
                throw null;
        }
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final long getLong(int i) {
        switch (this.ᛸᛳᛱᛷ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲈᲀᛸᛴ) this.ᲀᛵᛵᲁ).getLong(i);
            default:
                ᲀᛵᛵᲁ();
                ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(21, "no row");
                throw null;
        }
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final boolean isNull(int i) {
        switch (this.ᛸᛳᛱᛷ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲈᲀᛸᛴ) this.ᲀᛵᛵᲁ).isNull(i);
            default:
                ᲀᛵᛵᲁ();
                ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(21, "no row");
                throw null;
        }
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final boolean ᛴᛱᛲᛵ() {
        byte b = this.ᛸᛳᛱᛷ;
        AutoCloseable autoCloseable = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛸᛴ r2 = (ᲈᲀᛸᛴ) autoCloseable;
                boolean z = r2.ᛴᛱᛲᛵ();
                boolean zEqualsIgnoreCase = r2.ᛸᛲᛵᲁ(0).equalsIgnoreCase("wal");
                ᛶᲁᲁᲁ r3 = this.ᛴᛱᛲᛵ;
                if (zEqualsIgnoreCase) {
                    r3.ᛴᛱᛲᛵ.enableWriteAheadLogging();
                } else {
                    r3.ᛴᛱᛲᛵ.disableWriteAheadLogging();
                }
                return z;
            default:
                ᲀᛵᛵᲁ();
                ((ᛲᛴᛶᛳ) autoCloseable).ᛲᛲᛸᲈ.execute();
                return false;
        }
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final String ᛸᛲᛵᲁ(int i) {
        switch (this.ᛸᛳᛱᛷ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲈᲀᛸᛴ) this.ᲀᛵᛵᲁ).ᛸᛲᛵᲁ(i);
            default:
                ᲀᛵᛵᲁ();
                ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(21, "no row");
                throw null;
        }
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final void ᛸᛳᛱᛷ(int i) {
        byte b = this.ᛸᛳᛱᛷ;
        AutoCloseable autoCloseable = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲈᲀᛸᛴ) autoCloseable).ᛸᛳᛱᛷ(i);
                break;
            default:
                ᲀᛵᛵᲁ();
                ((ᛲᛴᛶᛳ) autoCloseable).ᛸᛳᛱᛷ(i);
                break;
        }
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final void ᲁᛵᲀᛵ(int i, long j) {
        byte b = this.ᛸᛳᛱᛷ;
        AutoCloseable autoCloseable = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲈᲀᛸᛴ) autoCloseable).ᲁᛵᲀᛵ(i, j);
                break;
            default:
                ᲀᛵᛵᲁ();
                ((ᛲᛴᛶᛳ) autoCloseable).ᲁᛵᲀᛵ(i, j);
                break;
        }
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final boolean ᲇᛲᛲᛳ() {
        switch (this.ᛸᛳᛱᛷ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲈᲀᛸᛴ) this.ᲀᛵᛵᲁ).ᲇᛲᛲᛳ();
            default:
                return super.ᲇᛲᛲᛳ();
        }
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final void ᲇᛸᛵᛶ() {
        switch (this.ᛸᛳᛱᛷ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲈᲀᛸᛴ) this.ᲀᛵᛵᲁ).ᲇᛸᛵᛶ();
                break;
            default:
                super.ᲇᛸᛵᛶ();
                break;
        }
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final void ᲈᛵᲇᛶ(int i, String str) {
        byte b = this.ᛸᛳᛱᛷ;
        AutoCloseable autoCloseable = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲈᲀᛸᛴ) autoCloseable).ᲈᛵᲇᛶ(i, str);
                break;
            default:
                ᲀᛵᛵᲁ();
                ((ᛲᛴᛶᛳ) autoCloseable).ᛲᛲᛸᲈ(i, str);
                break;
        }
    }

    public ᛵᛷᲀᛸ(ᛶᲁᲁᲁ r2, String str, ᲈᲀᛸᛴ r4) {
        super(r2, str);
        this.ᲀᛵᛵᲁ = r4;
    }
}
