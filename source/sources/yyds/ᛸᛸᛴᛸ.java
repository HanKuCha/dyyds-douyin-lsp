package yyds;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛸᛴᛸ extends Drawable {
    public final short ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ;
    public final float ᛶᛴᛵᲁ;
    public final RectF ᛸᛲᛵᲁ;
    public final Path ᲇᛲᛲᛳ;
    public float ᲇᛸᛵᛶ;
    public final Paint ᲈᛵᲇᛶ;

    public ᛸᛸᛴᛸ(float f) {
        this.ᛶᛴᛵᲁ = f;
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.ᲈᛵᲇᛶ = paint;
        this.ᲇᛲᛲᛳ = new Path();
        this.ᛸᛲᛵᲁ = new RectF();
        this.ᲇᛸᛵᛶ = -1.0f;
        this.ᛲᛲᛸᲈ = (short) 650;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1390010875514880L);
        float f = this.ᲇᛸᛵᛶ;
        if (f < 0.0f || f > 1.0f) {
            return;
        }
        float fWidth = getBounds().width();
        float fHeight = getBounds().height();
        if (fWidth <= 0.0f || fHeight <= 0.0f) {
            return;
        }
        Path path = this.ᲇᛲᛲᛳ;
        path.reset();
        RectF rectF = this.ᛸᛲᛵᲁ;
        rectF.set(0.0f, 0.0f, fWidth, fHeight);
        float f2 = this.ᛶᛴᛵᲁ;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(path);
        float f3 = 0.4f * fWidth;
        float f4 = ((fWidth + f3) * this.ᲇᛸᛵᛶ) + ((-f3) / 2.0f);
        float f5 = f3 / 2.0f;
        LinearGradient linearGradient = new LinearGradient(f4 - f5, 0.0f, f4 + f5, 0.0f, new int[]{16777215, 872415231, 1728053247, 872415231, 16777215}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
        Paint paint = this.ᲈᛵᲇᛶ;
        paint.setShader(linearGradient);
        paint.setAlpha(255);
        canvas.drawRect(0.0f, 0.0f, fWidth, fHeight, paint);
        paint.setShader(null);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.ᲈᛵᲇᛶ.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.ᲈᛵᲇᛶ.setColorFilter(colorFilter);
    }
}
