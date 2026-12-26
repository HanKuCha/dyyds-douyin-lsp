package yyds;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲈᲈᛱ {
    public static final ᛲᲈᲈᛱ ᛶᛴᛵᲁ = new ᛲᲈᲈᛱ();
    public static final List ᲈᛵᲇᛶ = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ("跟随抖音", "纯色", "原始封面", "封面取色", "模糊封面", "自定义图片");
    public static final List ᲇᛲᛲᛳ = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ("裁剪铺满", "完整显示", "拉伸铺满", "居中显示", "顶部裁剪", "底部裁剪");

    public static void ᛶᛴᛵᲁ() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("未找到可用页面");
            return;
        }
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        intent.addFlags(1);
        try {
            synchronized (ᛲᛱᲈᲁ.ᲈᛵᲇᛶ) {
                ᛲᛱᲈᲁ.ᲇᛲᛲᛳ++;
            }
            topActivity.startActivityForResult(intent, 6613);
        } catch (Throwable th) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("打开视频背景图片选择器失败", th);
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("无法打开图片选择器");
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
        Drawable drawable = ᛲᛱᲈᲁ.ᲇᛸᛵᛶ(imageView.getResources());
        imageView.setImageDrawable(drawable);
        ᲈᛵᲇᛶ(r7, r8, drawable);
        TextView textView = r7.ᲇᲀᛴᛸ;
        if (drawable != null) {
            str = "已设置，点击可重新选择";
        } else {
            str = !z ? "正在加载图片…" : "尚未选择图片";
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
