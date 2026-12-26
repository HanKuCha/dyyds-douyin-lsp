package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᲈᲀᛳ {
    public static final Object[] ᲇᛲᛲᛳ;
    public static final float[] ᛶᛴᛵᲁ = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile ᛶᛸᛷᲈ ᲈᛵᲇᛶ = new ᛶᛸᛷᲈ(0);

    static {
        Object[] objArr = new Object[0];
        ᲇᛲᛲᛳ = objArr;
        synchronized (objArr) {
            ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(115, new ᲇᛲᛴᛸ(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(130, new ᲇᛲᛴᛸ(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(150, new ᲇᛲᛴᛸ(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(180, new ᲇᛲᛴᛸ(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(200, new ᲇᛲᛴᛸ(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((ᲈᛵᲇᛶ.ᛴᛱᛲᛵ[0] / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        ᛷᛴᛸᲀ.ᲈᛵᲇᛶ("You should only apply non-linear scaling to font scales > 1");
    }

    public static ᲀᛷᛱᛵ ᛶᛴᛵᲁ(float f) {
        float f2;
        ᲀᛷᛱᛵ r4;
        float[] fArr = ᛶᛴᛵᲁ;
        if (f < 1.03f) {
            return null;
        }
        ᛶᛸᛷᲈ r1 = ᲈᛵᲇᛶ;
        int i = (int) (f * 100.0f);
        r1.getClass();
        ᲀᛷᛱᛵ r2 = (ᲀᛷᛱᛵ) ᛲᲈᛴᛵ.ᛴᛱᛲᛵ(r1, i);
        if (r2 != null) {
            return r2;
        }
        ᛶᛸᛷᲈ r3 = ᲈᛵᲇᛶ;
        int i2 = ᛵᛳᲁᲈ.ᛶᛴᛵᲁ(r3.ᲁᲈᲁᛶ, i, r3.ᛴᛱᛲᛵ);
        ᛶᛸᛷᲈ r5 = ᲈᛵᲇᛶ;
        if (i2 >= 0) {
            return (ᲀᛷᛱᛵ) r5.ᲇᛲᛲᛳ(i2);
        }
        int i3 = -(i2 + 1);
        int i4 = i3 - 1;
        if (i3 >= r5.ᲁᲈᲁᛶ) {
            ᲇᛲᛴᛸ r0 = new ᲇᛲᛴᛸ(new float[]{1.0f}, new float[]{f});
            ᲈᛵᲇᛶ(f, r0);
            return r0;
        }
        if (i4 < 0) {
            r4 = new ᲇᛲᛴᛸ(fArr, fArr);
            f2 = 1.0f;
        } else {
            f2 = ᲈᛵᲇᛶ.ᛴᛱᛲᛵ[i4] / 100.0f;
            r4 = (ᲀᛷᛱᛵ) ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(i4);
        }
        float f3 = ᲈᛵᲇᛶ.ᛴᛱᛲᛵ[i3] / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, f2 == f3 ? 0.0f : (f - f2) / (f3 - f2))) * 1.0f) + 0.0f;
        ᲀᛷᛱᛵ r6 = (ᲀᛷᛱᛵ) ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(i3);
        float[] fArr2 = new float[9];
        for (int i5 = 0; i5 < 9; i5++) {
            float f4 = fArr[i5];
            float f5 = r4.ᲈᛵᲇᛶ(f4);
            fArr2[i5] = ((r6.ᲈᛵᲇᛶ(f4) - f5) * fMax) + f5;
        }
        ᲇᛲᛴᛸ r7 = new ᲇᛲᛴᛸ(fArr, fArr2);
        ᲈᛵᲇᛶ(f, r7);
        return r7;
    }

    public static void ᲈᛵᲇᛶ(float f, ᲇᛲᛴᛸ r4) {
        synchronized (ᲇᛲᛲᛳ) {
            ᛶᛸᛷᲈ r1 = ᲈᛵᲇᛶ.clone();
            r1.ᲈᛵᲇᛶ((int) (f * 100.0f), r4);
            ᲈᛵᲇᛶ = r1;
        }
    }
}
