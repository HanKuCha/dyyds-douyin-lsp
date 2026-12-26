package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛵᛷᛲ {
    public static ᛳᛵᛷᛲ ᛸᛲᛵᲁ;
    public long ᛶᛴᛵᲁ;
    public boolean ᲇᛲᛲᛳ;
    public long ᲈᛵᲇᛶ;

    public final void ᛶᛴᛵᲁ(long j, double d, double d2) {
        float f = (j - 946728000000L) / 8.64E7f;
        float f2 = (0.01720197f * f) + 6.24006f;
        double d3 = f2;
        double dSin = (Math.sin(f2 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * f2) * 3.4906598739326E-4d) + (Math.sin(d3) * 0.03341960161924362d) + d3 + 1.796593063d + 3.141592653589793d;
        double d4 = (-d2) / 360.0d;
        double dSin2 = (Math.sin(2.0d * dSin) * (-0.0069d)) + (Math.sin(d3) * 0.0053d) + ((double) (Math.round(((double) (f - 9.0E-4f)) - d4) + 9.0E-4f)) + d4;
        double dAsin = Math.asin(Math.sin(dSin) * 0.3979486262630266d);
        double d5 = 0.01745329238474369d * d;
        double dSin3 = ((-0.10452846616578243d) - (Math.sin(dAsin) * Math.sin(d5))) / (Math.cos(dAsin) * Math.cos(d5));
        if (dSin3 >= 1.0d) {
            this.ᲇᛲᛲᛳ = true;
            this.ᛶᛴᛵᲁ = -1L;
            this.ᲈᛵᲇᛶ = -1L;
        } else {
            if (dSin3 <= -1.0d) {
                this.ᲇᛲᛲᛳ = false;
                this.ᛶᛴᛵᲁ = -1L;
                this.ᲈᛵᲇᛶ = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin3) / 6.283185307179586d);
            this.ᛶᛴᛵᲁ = Math.round((dSin2 + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dSin2 - dAcos) * 8.64E7d) + 946728000000L;
            this.ᲈᛵᲇᛶ = jRound;
            if (jRound >= j || this.ᛶᛴᛵᲁ <= j) {
                this.ᲇᛲᛲᛳ = true;
            } else {
                this.ᲇᛲᛲᛳ = false;
            }
        }
    }
}
