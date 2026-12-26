package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲈᛵᛵ implements ᛵᲇᛳᲀ {
    public boolean ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛶᛷᛶᲁ ᛸᛳᛱᛷ;
    public long ᛲᛲᛸᲈ = 9223372034707292159L;
    public long ᲁᲈᲁᛶ = 0;

    public ᛲᲈᛵᛵ(ᛶᛷᛶᲁ r3) {
        this.ᛸᛳᛱᛷ = r3;
    }

    public final void ᛶᛴᛵᲁ(ᛴᛲᛱᛷ r5, float f) {
        ᛶᛷᛶᲁ r4 = this.ᛸᛳᛱᛷ;
        ᛲᲁᛴᲁ r0 = r4.ᛵᛷᛶ;
        if (r0 == null) {
            r0 = new ᛲᲁᛴᲁ();
            r4.ᛵᛷᛶ = r0;
        }
        int i = ᲁᲇᲁᲈ.ᛷᲇᛲᛷ(r5, (ᛴᛲᛱᛷ[]) r0.ᲈᛵᲇᛶ);
        if (i >= 0) {
            float[] fArr = (float[]) r0.ᲇᛲᛲᛳ;
            if (fArr[i] != f) {
                fArr[i] = f;
                ((byte[]) r0.ᛸᛲᛵᲁ)[i] = 1;
                return;
            } else {
                byte[] bArr = (byte[]) r0.ᛸᛲᛵᲁ;
                if (bArr[i] == 2) {
                    bArr[i] = 0;
                    return;
                }
                return;
            }
        }
        int i2 = r0.ᛶᛴᛵᲁ;
        ᛴᛲᛱᛷ[] r2 = (ᛴᛲᛱᛷ[]) r0.ᲈᛵᲇᛶ;
        if (i2 == r2.length) {
            int i3 = i2 << 1;
            r0.ᲈᛵᲇᛶ = (ᛴᛲᛱᛷ[]) Arrays.copyOf(r2, i3);
            r0.ᲇᛲᛲᛳ = Arrays.copyOf((float[]) r0.ᲇᛲᛲᛳ, i3);
            r0.ᛸᛲᛵᲁ = Arrays.copyOf((byte[]) r0.ᛸᛲᛵᲁ, i3);
        }
        ((ᛴᛲᛱᛷ[]) r0.ᲈᛵᲇᛶ)[i2] = r5;
        ((byte[]) r0.ᛸᛲᛵᲁ)[i2] = 3;
        ((float[]) r0.ᲇᛲᛲᛳ)[i2] = f;
        r0.ᛶᛴᛵᲁ++;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲀᛵᛵᲁ() {
        return this.ᛸᛳᛱᛷ.ᲀᛵᛵᲁ();
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲈᛵᲇᛶ() {
        return this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ();
    }
}
