package yyds;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛸᛱᲇ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public Object ᛸᛲᛵᲁ;
    public Object ᲇᛲᛲᛳ;
    public int ᲈᛵᲇᛶ;

    public ᛲᛸᛱᲇ(ArrayList arrayList, int i, MotionEvent motionEvent) {
        this.ᛶᛴᛵᲁ = (byte) 0;
        this.ᲇᛲᛲᛳ = arrayList;
        this.ᲈᛵᲇᛶ = i;
        this.ᛸᛲᛵᲁ = motionEvent;
        if (arrayList.isEmpty()) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("changes cannot be empty");
            throw null;
        }
    }

    public final String toString() {
        switch (this.ᛶᛴᛵᲁ) {
            case 3:
                StringBuilder sb = new StringBuilder("[");
                Integer num = (Integer) this.ᲇᛲᛲᛳ;
                sb.append(num == null ? "" : num.toString());
                sb.append(":");
                Integer num2 = (Integer) this.ᛸᛲᛵᲁ;
                return ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(sb, num2 != null ? num2.toString() : "", "]");
            case 8:
                StringBuilder sb2 = new StringBuilder();
                if (((ᛳᛲᲈᛸ) this.ᲇᛲᛲᛳ) == ᛳᛲᲈᛸ.ᛲᛲᛸᲈ) {
                    sb2.append("HTTP/1.0");
                } else {
                    sb2.append("HTTP/1.1");
                }
                sb2.append(' ');
                sb2.append(this.ᲈᛵᲇᛶ);
                sb2.append(' ');
                sb2.append((String) this.ᛸᛲᛵᲁ);
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public final void ᛲᛲᛸᲈ(int i, int i2, long j) {
        int i3;
        char c;
        char c2;
        long[] jArr = (long[]) this.ᲇᛲᛲᛳ;
        long[] jArr2 = (long[]) this.ᛸᛲᛵᲁ;
        jArr2[0] = j;
        int i4 = 1;
        while (i4 > 0) {
            i4--;
            long j2 = jArr2[i4];
            int i5 = 33554431;
            int i6 = ((int) j2) & 33554431;
            char c3 = 25;
            int i7 = ((int) (j2 >> 25)) & 33554431;
            char c4 = '2';
            int i8 = ((int) (j2 >> 50)) & 1023;
            int i9 = i8 == 1023 ? this.ᲈᛵᲇᛶ : (i8 * 3) + i7;
            if (i7 < 0) {
                return;
            }
            while (i7 < jArr.length - 2 && i7 < i9) {
                int i10 = i7 + 2;
                long j3 = jArr[i10];
                if ((((int) (j3 >> c3)) & i5) == i6) {
                    long j4 = jArr[i7];
                    int i11 = i7 + 1;
                    i3 = i5;
                    c = c3;
                    long j5 = jArr[i11];
                    c2 = c4;
                    jArr[i7] = (((long) (((int) (j4 >> 32)) + i)) << 32) | (((long) (((int) j4) + i2)) & 4294967295L);
                    jArr[i11] = (((long) (((int) (j5 >> 32)) + i)) << 32) | (((long) (((int) j5) + i2)) & 4294967295L);
                    jArr[i10] = (((j3 >> 63) & 1) << 60) | j3;
                    if ((((int) (j3 >> c2)) & 1023) > 0) {
                        jArr2[i4] = (j3 & (-1125899873288193L)) | (((long) ((i7 + 3) & i3)) << c);
                        i4++;
                    }
                } else {
                    i3 = i5;
                    c = c3;
                    c2 = c4;
                }
                i7 += 3;
                i5 = i3;
                c3 = c;
                c4 = c2;
            }
        }
    }

    public final void ᛴᛱᛲᛵ(int i) {
        ((Paint) this.ᲇᛲᛲᛳ).setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public final void ᛶᛴᛵᲁ() {
        ImageView imageView = (ImageView) this.ᲇᛲᛲᛳ;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            ᲀᛸᛳᛸ.ᛶᛴᛵᲁ(drawable);
            ᲈᛲᛶ r3 = (ᲈᛲᛶ) this.ᛸᛲᛵᲁ;
            if (r3 != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = ᛲᲈᛲᲇ.ᲈᛵᲇᛶ;
                ᛱᛶᛶᲇ.ᛸᛳᛱᛷ(drawable, r3, drawableState);
            }
        }
    }

    public final void ᛸᛲᛵᲁ(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.ᲇᛲᛲᛳ;
        Context context = imageView.getContext();
        int[] iArr = ᛵᛸᛸᛵ.ᛴᛱᛲᛵ;
        ᲁᛴᛱᛵ r8 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) r8.ᛲᛲᛸᲈ;
        Context context2 = imageView.getContext();
        TypedArray typedArray2 = (TypedArray) r8.ᛲᛲᛸᲈ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛷᛷᲁ.ᲈᛵᲇᛶ(imageView, context2, iArr, attributeSet, typedArray2, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = ᛶᛵᲈ.ᲁᛱᲇᛳ(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                ᲀᛸᛳᛸ.ᛶᛴᛵᲁ(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(r8.ᲇᲈᛱᛵ(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(ᲀᛸᛳᛸ.ᲈᛵᲇᛶ(typedArray.getInt(3, -1), null));
            }
        } finally {
            r8.ᲈᛴᛱᲇ();
        }
    }

    public final void ᲁᲈᲁᛶ(int i, ᛴᲇᛷᲁ r8) {
        int i2 = i & 33554431;
        long[] jArr = (long[]) this.ᲇᛲᛲᛳ;
        int i3 = this.ᲈᛵᲇᛶ;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if ((((int) jArr[i4 + 2]) & 33554431) == i2) {
                long j = jArr[i4];
                long j2 = jArr[i4 + 1];
                r8.ᲀᛵᛵᲁ(Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) j), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2));
                return;
            }
        }
    }

    public final void ᲇᛸᛵᛶ(int i) {
        if (this.ᲈᛵᲇᛶ == i) {
            return;
        }
        this.ᲈᛵᲇᛶ = i;
        ((Paint) this.ᲇᛲᛲᛳ).setBlendMode(ᛷᛴᛱᲀ.ᛵᛸᛵᛴ(i));
    }

    public final void ᲈᛵᲇᛶ(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, boolean z3, int i7) {
        long[] jArr = (long[]) this.ᲇᛲᛲᛳ;
        int i8 = this.ᲈᛵᲇᛶ;
        int i9 = i8 + 3;
        this.ᲈᛵᲇᛶ = i9;
        int length = jArr.length;
        if (length <= i9) {
            int iMax = Math.max(length << 1, i9);
            this.ᲇᛲᛲᛳ = Arrays.copyOf(jArr, iMax);
            this.ᛸᛲᛵᲁ = Arrays.copyOf((long[]) this.ᛸᛲᛵᲁ, iMax);
        }
        long[] jArr2 = (long[]) this.ᲇᛲᛲᛳ;
        jArr2[i8] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
        jArr2[i8 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
        int i10 = i6 & 33554431;
        jArr2[i8 + 2] = ((z3 ? 1L : 0L) << 63) | ((z2 ? 1L : 0L) << 62) | ((z ? 1L : 0L) << 61) | 1152921504606846976L | (((long) i10) << 25) | ((long) (i & 33554431));
        if (i6 >= 0) {
            for (int i11 = i7 != -1 ? i7 : i8 - 3; i11 >= 0; i11 -= 3) {
                int i12 = i11 + 2;
                long j = jArr2[i12];
                if ((((int) j) & 33554431) == i10) {
                    jArr2[i12] = (j & (-1151795604700004353L)) | (((long) Math.min((i8 - i11) / 3, 1023)) << 50);
                    return;
                }
            }
        }
    }

    public ᛲᛸᛱᲇ(Integer num, Integer num2, int i) {
        this.ᛶᛴᛵᲁ = (byte) 3;
        this.ᲇᛲᛲᛳ = num;
        this.ᛸᛲᛵᲁ = num2;
        this.ᲈᛵᲇᛶ = i;
    }

    public ᛲᛸᛱᲇ(ᛳᛲᲈᛸ r2, int i, String str) {
        this.ᛶᛴᛵᲁ = (byte) 8;
        this.ᲇᛲᛲᛳ = r2;
        this.ᲈᛵᲇᛶ = i;
        this.ᛸᛲᛵᲁ = str;
    }

    public /* synthetic */ ᛲᛸᛱᲇ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    public ᛲᛸᛱᲇ(ImageView imageView) {
        this.ᛶᛴᛵᲁ = (byte) 2;
        this.ᲈᛵᲇᛶ = 0;
        this.ᲇᛲᛲᛳ = imageView;
    }

    public ᛲᛸᛱᲇ(Paint paint) {
        this.ᛶᛴᛵᲁ = (byte) 1;
        this.ᲇᛲᛲᛳ = paint;
        this.ᲈᛵᲇᛶ = 3;
    }

    public ᛲᛸᛱᲇ(int i, ᲇᲈᲁᛱ r3, ᛲᛸᛱᲇ r4) {
        this.ᛶᛴᛵᲁ = (byte) 4;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = r4;
    }

    public ᛲᛸᛱᲇ(ᛳᲈᲁᛴ r3) {
        this.ᛶᛴᛵᲁ = (byte) 5;
        this.ᛸᛲᛵᲁ = ᛳᲁᛲᲁ.ᲁᛵᛵᛶ(150, new ᛷᛲᛴᛵ((Object) this, (byte) 16));
        this.ᲇᛲᛲᛳ = r3;
    }

    public ᛲᛸᛱᲇ(int i, ᲇᲈᲁᛱ r3) {
        this.ᛶᛴᛵᲁ = (byte) 9;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = r3;
    }
}
