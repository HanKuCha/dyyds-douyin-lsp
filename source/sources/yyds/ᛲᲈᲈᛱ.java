package yyds;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛲᲈᲈᛱ {
    public static final ᛲᲈᲈᛱ ᛶᛴᛵᲁ = new ᛲᲈᲈᛱ();
    public static final List ᲈᛵᲇᛶ = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-383691448127488L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-383712922963968L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-383725807865856L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-383747282702336L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-383768757538816L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-383790232375296L));
    public static final List ᲇᛲᛲᛳ = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-383816002179072L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-383837477015552L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-383858951852032L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-383880426688512L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-383901901524992L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-383923376361472L));

    public static void ᛶᛴᛵᲁ() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-380311308865536L));
            return;
        }
        Intent intent = new Intent(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-380345668603904L));
        intent.addCategory(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-380500287426560L));
        intent.setType(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-380642021347328L));
        intent.addFlags(1);
        try {
            synchronized (ᛲᛱᲈᲁ.ᲈᛵᲇᛶ) {
                ᛲᛱᲈᲁ.ᲇᛲᛲᛳ++;
            }
            topActivity.startActivityForResult(intent, 6613);
        } catch (Throwable th) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-380676381085696L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th);
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-380736510627840L));
        }
    }

    public static final void ᛸᛲᛵᲁ(ᲀᛸᛶᛱ r7, ᛷᛷᛳᛸ r8) {
        String str;
        ᛲᛱᲈᲁ r0 = ᛲᛱᲈᲁ.ᛶᛴᛵᲁ;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        boolean z = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(ᛷᛸᛵᛴ.ᛲᛱᛴᛸ());
        boolean z2 = !z;
        ImageView imageView = r7.ᛳᲈᲁᛲ;
        Button button = r7.ᛲᛲᛸᲈ;
        Resources resources = imageView.getResources();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-380981323763712L);
        Drawable drawable = ᛲᛱᲈᲁ.ᲇᛸᛵᛶ(resources);
        imageView.setImageDrawable(drawable);
        ᲈᛵᲇᛶ(r7, r8, drawable);
        TextView textView = r7.ᲇᲀᛴᛸ;
        if (drawable != null) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-381058633175040L);
        } else {
            str = !z ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-381110172782592L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-381144532520960L);
        }
        textView.setText(str);
        button.setEnabled(z2);
        button.setAlpha(!z ? 1.0f : 0.45f);
    }

    public static final boolean ᲇᛲᛲᛳ(ᛵᛶᛱᛱ r1, String str) {
        return (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) || r1.ᲇᛲᛲᛳ(str)) ? false : true;
    }

    public static final void ᲇᛸᛵᛶ(ᲀᛸᛶᛱ r5, ᛷᛷᛳᛸ r6) {
        r5.ᲇᛵᲀᛷ.setText((CharSequence) ᲈᛵᲇᛶ.get(r6.ᛴᛱᛲᛵ));
        r5.ᲈᛴᛱᲇ.setVisibility(r6.ᛴᛱᛲᛵ == 1 ? 0 : 8);
        r5.ᲇᲈᛷᲈ.setVisibility(r6.ᛴᛱᛲᛵ == 5 ? 0 : 8);
    }

    public static final void ᲈᛵᲇᛶ(ᲀᛸᛶᛱ r2, ᛷᛷᛳᛸ r3, Drawable drawable) {
        ImageView imageView = r2.ᛳᲈᲁᛲ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-380861064679424L);
        imageView.setImageMatrix(new Matrix());
        int i = r3.ᛴᛱᛲᛵ;
        if (i == 1) {
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            return;
        }
        if (i == 2) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            return;
        }
        if (i == 3) {
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        } else if (i != 4 && i != 5) {
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
            imageView.post(new ᛳᲈᛶᲀ(r3, r3.ᛴᛱᛲᛵ, imageView, drawable));
        }
    }
}
