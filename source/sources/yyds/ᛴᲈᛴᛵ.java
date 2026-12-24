package yyds;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᲈᛴᛵ extends View {
    public final RectF ᛲᛲᛸᲈ;
    public final Paint ᛴᛱᛲᛵ;
    public final /* synthetic */ MainActivity ᛶᛲᲁᲀ;
    public float ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public float ᲀᛵᛵᲁ;
    public boolean ᲁᲈᛳᛸ;
    public final Path ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛴᲈᛴᛵ(MainActivity mainActivity, Context context) {
        super(context);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343728307933184L);
        this.ᛶᛲᲁᲀ = mainActivity;
        this.ᛴᛱᛲᛵ = new Paint(1);
        this.ᛲᛲᛸᲈ = new RectF();
        this.ᲁᲈᲁᛶ = new Path();
        List list = MainActivity.ᛴᛸᲁᛷ;
        this.ᛸᛳᛱᛷ = mainActivity.ᛷᲀᛴᛱ(true);
        this.ᲀᛵᛵᲁ = -1.0f;
        this.ᛷᲈᛸᲀ = -1.0f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343762667671552L);
        super.onDraw(canvas);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        List list = MainActivity.ᛴᛸᲁᛷ;
        MainActivity mainActivity = this.ᛶᛲᲁᲀ;
        float f = mainActivity.ᛵᛷᛶ(25);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.ᛲᛲᛸᲈ;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.ᲁᲈᲁᛶ;
        path.reset();
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(path);
        boolean z = this.ᲁᲈᛳᛸ;
        Paint paint = this.ᛴᛱᛲᛵ;
        if (z && this.ᲀᛵᛵᲁ >= 0.0f && this.ᛷᲈᛸᲀ >= 0.0f) {
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(new RadialGradient(this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, Math.max(getWidth(), getHeight()) * 0.78f, new int[]{MainActivity.ᲀᛵᛵᲁ(-1, 86), MainActivity.ᲀᛵᛵᲁ(this.ᛸᛳᛱᛷ, 48), 0}, new float[]{0.0f, 0.32f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawRect(rectF, paint);
            paint.setShader(null);
        }
        canvas.restore();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.ᲁᲈᛳᛸ ? mainActivity.ᲇᲈᛱᛵ(1.4f) : mainActivity.ᛵᛷᛶ(1));
        paint.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), getHeight(), new int[]{MainActivity.ᲀᛵᛵᲁ(-1, this.ᲁᲈᛳᛸ ? 190 : 106), MainActivity.ᲀᛵᛵᲁ(this.ᛸᛳᛱᛷ, this.ᲁᲈᛳᛸ ? 150 : 82), MainActivity.ᲀᛵᛵᲁ(-1, this.ᲁᲈᛳᛸ ? 48 : 26)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawRoundRect(new RectF(0.7f, 0.7f, getWidth() - 0.7f, getHeight() - 0.7f), f, f, paint);
        paint.setShader(null);
    }
}
