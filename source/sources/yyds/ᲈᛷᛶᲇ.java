package yyds;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛷᛶᲇ extends View {
    public final RectF ᛲᛲᛸᲈ;
    public final Paint ᛴᛱᛲᛵ;
    public boolean ᛸᛳᛱᛷ;
    public final /* synthetic */ MainActivity ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᛷᛶᲇ(MainActivity mainActivity, Context context) {
        super(context);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-424854414692352L);
        this.ᲀᛵᛵᲁ = mainActivity;
        this.ᛴᛱᛲᛵ = new Paint(1);
        this.ᛲᛲᛸᲈ = new RectF();
        List list = MainActivity.ᛴᛸᲁᛷ;
        this.ᲁᲈᲁᛶ = mainActivity.ᛷᲀᛴᛱ(true);
        this.ᛸᛳᛱᛷ = mainActivity.ᛸᛳᛶᲁ();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-424888774430720L);
        super.onDraw(canvas);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        List list = MainActivity.ᛴᛸᲁᛷ;
        MainActivity mainActivity = this.ᲀᛵᛵᲁ;
        float f = mainActivity.ᛵᛷᛶ(25);
        float width = getWidth() - 0.5f;
        float height = getHeight() - 0.5f;
        RectF rectF = this.ᛲᛲᛸᲈ;
        rectF.set(0.5f, 0.5f, width, height);
        if (this.ᛸᛳᛱᛷ) {
            i = -1139533788;
            i2 = -1676733922;
        } else {
            i = -721420289;
            i2 = -1191905285;
        }
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.ᛴᛱᛲᛵ;
        paint.setStyle(style);
        float width2 = getWidth() * 0.82f;
        float height2 = getHeight();
        int i3 = this.ᲁᲈᲁᛶ;
        int i4 = this.ᛸᛳᛱᛷ ? 68 : 42;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, width2, height2, new int[]{MainActivity.ᲀᛵᛵᲁ(i3, i4), i, i2}, new float[]{0.0f, 0.34f, 1.0f}, tileMode));
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setShader(null);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(mainActivity.ᛵᛷᛶ(1));
        paint.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), getHeight() * 0.35f, new int[]{MainActivity.ᲀᛵᛵᲁ(-1, this.ᛸᛳᛱᛷ ? 126 : 178), MainActivity.ᲀᛵᛵᲁ(this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ ? 104 : 74), MainActivity.ᲀᛵᛵᲁ(-1, this.ᛸᛳᛱᛷ ? 30 : 82)}, (float[]) null, tileMode));
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setShader(null);
        paint.setStyle(style);
        RectF rectF2 = new RectF((-getWidth()) * 0.18f, (-getHeight()) * 0.16f, getWidth() * 0.92f, getHeight() * 0.54f);
        paint.setShader(new RadialGradient(getWidth() * 0.12f, getHeight() * 0.02f, getWidth() * 0.86f, new int[]{MainActivity.ᲀᛵᛵᲁ(-1, this.ᛸᛳᛱᛷ ? 50 : 84), MainActivity.ᲀᛵᛵᲁ(this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ ? 26 : 18), 0}, new float[]{0.0f, 0.46f, 1.0f}, tileMode));
        canvas.drawOval(rectF2, paint);
        paint.setShader(null);
    }
}
