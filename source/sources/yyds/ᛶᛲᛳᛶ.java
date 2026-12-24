package yyds;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛲᛳᛶ extends Drawable {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final RectF ᛸᛲᛵᲁ;
    public final Paint ᲇᛲᛲᛳ;
    public final float ᲈᛵᲇᛶ;

    public ᛶᛲᛳᛶ(float f, byte b) {
        this.ᛶᛴᛵᲁ = b;
        switch (b) {
            case 1:
                this.ᲈᛵᲇᛶ = f;
                this.ᲇᛲᛲᛳ = new Paint(1);
                this.ᛸᛲᛵᲁ = new RectF();
                break;
            default:
                this.ᲈᛵᲇᛶ = f;
                this.ᲇᛲᛲᛳ = new Paint(1);
                this.ᛸᛲᛵᲁ = new RectF();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.ᛶᛴᛵᲁ;
        float f = this.ᲈᛵᲇᛶ;
        Paint paint = this.ᲇᛲᛲᛳ;
        RectF rectF = this.ᛸᛲᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394007959572480L);
                rectF.set(getBounds());
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(-14408668);
                canvas.drawRoundRect(rectF, f, f, paint);
                int iSave = canvas.save();
                canvas.clipRect(rectF.centerX(), rectF.top, rectF.right, rectF.bottom);
                paint.setColor(-1513240);
                canvas.drawRoundRect(rectF, f, f, paint);
                canvas.restoreToCount(iSave);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(1.0f);
                paint.setColor(855638016);
                canvas.drawRoundRect(rectF, f, f, paint);
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-313842394992640L);
                rectF.set(getBounds());
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(-14408668);
                canvas.drawRoundRect(rectF, f, f, paint);
                int iSave2 = canvas.save();
                canvas.clipRect(rectF.centerX(), rectF.top, rectF.right, rectF.bottom);
                paint.setColor(-1513240);
                canvas.drawRoundRect(rectF, f, f, paint);
                canvas.restoreToCount(iSave2);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(1.0f);
                paint.setColor(855638016);
                canvas.drawRoundRect(rectF, f, f, paint);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        byte b = this.ᛶᛴᛵᲁ;
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                this.ᲇᛲᛲᛳ.setAlpha(i);
                break;
            default:
                this.ᲇᛲᛲᛳ.setAlpha(i);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                this.ᲇᛲᛲᛳ.setColorFilter(colorFilter);
                break;
            default:
                this.ᲇᛲᛲᛳ.setColorFilter(colorFilter);
                break;
        }
    }
}
