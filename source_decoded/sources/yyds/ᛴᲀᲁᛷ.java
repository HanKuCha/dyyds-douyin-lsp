package yyds;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᲁᛷ extends ᛷᲈᛱᛶ {
    public final /* synthetic */ long ᛶᛲᲁᲀ;
    public final /* synthetic */ ImageView ᛷᲈᛸᲀ;
    public final /* synthetic */ String ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛷᲈᛳᛸ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᛱᲇᛳ;
    public final /* synthetic */ String ᲁᲈᛳᛸ;

    static {
        NativeUtil.classesInit0(217);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛴᲀᲁᛷ(String str, ᛷᲈᛳᛸ r2, ImageView imageView, String str2, long j, ᛶᲀᛳᛲ r7) {
        super(64, 64);
        this.ᛸᛳᛱᛷ = str;
        this.ᲀᛵᛵᲁ = r2;
        this.ᛷᲈᛸᲀ = imageView;
        this.ᲁᲈᛳᛸ = str2;
        this.ᛶᛲᲁᲀ = j;
        this.ᲁᛱᲇᛳ = r7;
    }

    @Override // yyds.ᛷᲈᛱᛶ, yyds.ᛶᲈᲁᛱ
    public final native void ᛴᛱᛲᛵ(Drawable drawable);

    @Override // yyds.ᛶᲈᲁᛱ
    public final native void ᲁᛵᲀᛵ(Drawable drawable);

    @Override // yyds.ᛶᲈᲁᛱ
    public final native void ᲈᛵᲇᛶ(Object obj);
}
