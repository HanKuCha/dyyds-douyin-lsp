package yyds;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛱᛳᛷ {
    public final Path ᛶᛴᛵᲁ;
    public float[] ᲇᛲᛲᛳ;
    public RectF ᲈᛵᲇᛶ;

    public ᲀᛱᛳᛷ(Path path) {
        this.ᛶᛴᛵᲁ = path;
    }

    public static void ᛶᛴᛵᲁ(ᲀᛱᛳᛷ r4, ᲀᛸᛱᲇ r5) {
        Path.Direction direction;
        float f = r5.ᛶᛴᛵᲁ;
        float f2 = r5.ᛸᛲᛵᲁ;
        float f3 = r5.ᲇᛲᛲᛳ;
        float f4 = r5.ᲈᛵᲇᛶ;
        if (Float.isNaN(f) || Float.isNaN(f4) || Float.isNaN(f3) || Float.isNaN(f2)) {
            ᛷᛲᛳᛷ.ᲈᛵᲇᛶ("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = r4.ᲈᛵᲇᛶ;
        if (rectF == null) {
            rectF = new RectF();
            r4.ᲈᛵᲇᛶ = rectF;
        }
        rectF.set(f, f4, f3, f2);
        Path path = r4.ᛶᛴᛵᲁ;
        RectF rectF2 = r4.ᲈᛵᲇᛶ;
        int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(1);
        if (i == 0) {
            direction = Path.Direction.CCW;
        } else {
            if (i != 1) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
            direction = Path.Direction.CW;
        }
        path.addRect(rectF2, direction);
    }

    public static void ᲈᛵᲇᛶ(ᲀᛱᛳᛷ r14, ᛸᛷᛶᲈ r15) {
        Path.Direction direction;
        RectF rectF = r14.ᲈᛵᲇᛶ;
        if (rectF == null) {
            rectF = new RectF();
            r14.ᲈᛵᲇᛶ = rectF;
        }
        float f = r15.ᛶᛴᛵᲁ;
        long j = r15.ᲁᲈᲁᛶ;
        long j2 = r15.ᛲᛲᛸᲈ;
        long j3 = r15.ᛴᛱᛲᛵ;
        long j4 = r15.ᲇᛸᛵᛶ;
        rectF.set(f, r15.ᲈᛵᲇᛶ, r15.ᲇᛲᛲᛳ, r15.ᛸᛲᛵᲁ);
        float[] fArr = r14.ᲇᛲᛲᛳ;
        if (fArr == null) {
            fArr = new float[8];
            r14.ᲇᛲᛲᛳ = fArr;
        }
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = r14.ᛶᛴᛵᲁ;
        RectF rectF2 = r14.ᲈᛵᲇᛶ;
        float[] fArr2 = r14.ᲇᛲᛲᛳ;
        int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(1);
        if (i == 0) {
            direction = Path.Direction.CCW;
        } else {
            if (i != 1) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
            direction = Path.Direction.CW;
        }
        path.addRoundRect(rectF2, fArr2, direction);
    }

    public final ᲀᛸᛱᲇ ᲇᛲᛲᛳ() {
        RectF rectF = this.ᲈᛵᲇᛶ;
        if (rectF == null) {
            rectF = new RectF();
            this.ᲈᛵᲇᛶ = rectF;
        }
        this.ᛶᛴᛵᲁ.computeBounds(rectF, true);
        return new ᲀᛸᛱᲇ(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
