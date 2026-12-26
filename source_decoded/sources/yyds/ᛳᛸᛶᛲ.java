package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛸᛶᛲ {
    public final int ᛶᛴᛵᲁ;
    public long ᲇᛲᛲᛳ;
    public long ᲈᛵᲇᛶ;

    public ᛳᛸᛶᛲ(int i) {
        this.ᛶᛴᛵᲁ = i;
    }

    public static void ᲈᛵᲇᛶ(ᛳᛸᛶᛲ r3, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            j2 = 0;
        }
        synchronized (r3) {
            try {
                if (j < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                if (j2 < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                long j3 = r3.ᲈᛵᲇᛶ + j;
                r3.ᲈᛵᲇᛶ = j3;
                long j4 = r3.ᲇᛲᛲᛳ + j2;
                r3.ᲇᛲᛲᛳ = j4;
                if (j4 > j3) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        return "WindowCounter(streamId=" + this.ᛶᛴᛵᲁ + ", total=" + this.ᲈᛵᲇᛶ + ", acknowledged=" + this.ᲇᛲᛲᛳ + ", unacknowledged=" + ᛶᛴᛵᲁ() + ')';
    }

    public final synchronized long ᛶᛴᛵᲁ() {
        return this.ᲈᛵᲇᛶ - this.ᲇᛲᛲᛳ;
    }
}
