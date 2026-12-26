package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᛱᲁᛵ implements AutoCloseable {
    public final String ᛲᛲᛸᲈ;
    public final ᛶᲁᲁᲁ ᛴᛱᛲᛵ;
    public boolean ᲁᲈᲁᛶ;

    public ᛷᛱᲁᛵ(ᛶᲁᲁᲁ r1, String str) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = str;
    }

    public int getColumnCount() {
        ᲀᛵᛵᲁ();
        return 0;
    }

    public String getColumnName(int i) {
        ᲀᛵᛵᲁ();
        ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(21, "no row");
        throw null;
    }

    public long getLong(int i) {
        ᲀᛵᛵᲁ();
        ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(21, "no row");
        throw null;
    }

    public boolean isNull(int i) {
        ᲀᛵᛵᲁ();
        ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(21, "no row");
        throw null;
    }

    public abstract boolean ᛴᛱᛲᛵ();

    public String ᛸᛲᛵᲁ(int i) {
        ᲀᛵᛵᲁ();
        ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(21, "no row");
        throw null;
    }

    public void ᛸᛳᛱᛷ(int i) {
        ᲀᛵᛵᲁ();
        ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(25, "column index out of range");
        throw null;
    }

    public final void ᲀᛵᛵᲁ() {
        if (this.ᲁᲈᲁᛶ) {
            ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(21, "statement is closed");
            throw null;
        }
    }

    public void ᲁᛵᲀᛵ(int i, long j) {
        ᲀᛵᛵᲁ();
        ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(25, "column index out of range");
        throw null;
    }

    public boolean ᲇᛲᛲᛳ() {
        return getLong(0) != 0;
    }

    public void ᲇᛸᛵᛶ() {
        ᲀᛵᛵᲁ();
    }

    public void ᲈᛵᲇᛶ(int i, String str) {
        ᲀᛵᛵᲁ();
        ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(25, "column index out of range");
        throw null;
    }
}
