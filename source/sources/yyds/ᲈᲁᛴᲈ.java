package yyds;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes.dex */
public final class ᲈᲁᛴᲈ extends Drawable {
    public static final /* synthetic */ int ᛲᲀᛳᛶ = 0;
    public final Paint ᛲᛲᛸᲈ;
    public final float ᛲᛴᲁᛷ;
    public boolean ᛳᲈᲁᛲ;
    public final Paint ᛴᛱᛲᛵ;
    public float ᛵᛷᛶ;
    public float ᛵᲇᛴᲇ;
    public ValueAnimator ᛶᛱᛳᛸ;
    public final float ᛶᛲᲁᲀ;
    public final float ᛶᛴᛵᲁ;
    public final Path ᛷᲈᛸᲀ;
    public final int ᛸᛲᛵᲁ;
    public final RectF ᛸᛳᛱᛷ;
    public float ᛸᛳᛶᲁ;
    public float ᛸᛴᲈᛳ;
    public final Paint ᲀᛵᛵᲁ;
    public final float ᲁᛱᲇᛳ;
    public int ᲁᛵᲀᛵ;
    public final float ᲁᲈᛳᛸ;
    public final Paint ᲁᲈᲁᛶ;
    public final int ᲇᛲᛲᛳ;
    public final Paint ᲇᛸᛵᛶ;
    public final float ᲇᲈᛱᛵ;
    public float ᲇᲈᛷᲈ;
    public ValueAnimator ᲈᛴᛱᲇ;
    public final int ᲈᛵᲇᛶ;
    public boolean ᲈᛶᛱᛳ;

    static {
        NativeUtil.classesInit0(116);
    }

    public ᲈᲁᛴᲈ(Context context) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1023684524904448L);
        float f = context.getResources().getDisplayMetrics().density;
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = -119723;
        this.ᲇᛲᛲᛳ = -14289682;
        this.ᛸᛲᛵᲁ = -15329245;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.ᲇᛸᛵᛶ = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(-1);
        this.ᛴᛱᛲᛵ = paint2;
        Paint paint3 = new Paint(1);
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        this.ᛲᛲᛸᲈ = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        this.ᲁᲈᲁᛶ = paint4;
        this.ᛸᛳᛱᛷ = new RectF();
        Paint paint5 = new Paint(1);
        paint5.setColor(-1);
        paint5.setStyle(style);
        this.ᲀᛵᛵᲁ = paint5;
        Path path = new Path();
        path.moveTo(-3.0f, -8.0f);
        path.lineTo(-12.0f, 0.0f);
        path.lineTo(-3.0f, 8.0f);
        path.lineTo(-3.0f, 3.5f);
        path.cubicTo(5.0f, 3.5f, 9.0f, 6.0f, 12.0f, 11.0f);
        path.cubicTo(11.0f, 2.0f, 6.0f, -3.5f, -3.0f, -3.5f);
        path.close();
        this.ᛷᲈᛸᲀ = path;
        this.ᲁᲈᛳᛸ = 48.0f * f;
        this.ᛶᛲᲁᲀ = 17.0f * f;
        this.ᲁᛱᲇᛳ = 18.5f * f;
        this.ᛲᛴᲁᛷ = 24.0f * f;
        this.ᲇᲈᛱᛵ = f * 4.0f;
        this.ᛸᛳᛶᲁ = 1.0f;
        this.ᲁᛵᲀᛵ = 1;
        this.ᛸᛴᲈᛳ = 1.0f;
    }

    public static native int ᛶᛴᛵᲁ(float f, int i, int i2);

    @Override // android.graphics.drawable.Drawable
    public final native void draw(Canvas canvas);

    @Override // android.graphics.drawable.Drawable
    public final native int getOpacity();

    @Override // android.graphics.drawable.Drawable
    public final native void setAlpha(int i);

    @Override // android.graphics.drawable.Drawable
    public final native void setColorFilter(ColorFilter colorFilter);

    public final native void ᲇᛲᛲᛳ(Rect rect, float f, float f2, boolean z, int i, int i2, int i3, int i4, float f3);

    public final native void ᲈᛵᲇᛶ();
}
