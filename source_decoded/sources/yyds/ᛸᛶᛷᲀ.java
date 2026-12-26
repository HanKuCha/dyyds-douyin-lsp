package yyds;

import android.widget.TextView;
import com.android.NativeUtil;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᛶᛷᲀ extends ᛵᛴᲇ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Object ᛲᛴᲁᛷ;
    public final /* synthetic */ byte ᛶᛲᲁᲀ = 1;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;
    public final /* synthetic */ Object ᲇᲈᛱᛵ;

    static {
        NativeUtil.classesInit0(176);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᛶᛷᲀ(TextView textView, TextView textView2, Integer num) {
        super(1, ᛳᛱᛶᛸ.class, "updateSelectionUi", "showEmojiSelectionDialog$updateSelectionUi(Landroid/widget/TextView;Landroid/widget/TextView;Ljava/lang/Integer;I)V", 0);
        this.ᲁᛱᲇᛳ = textView;
        this.ᛲᛴᲁᛷ = textView2;
        this.ᲇᲈᛱᛵ = num;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final native Object ᲁᲈᲁᛶ(Object obj);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᛶᛷᲀ(Method method, Method method2, Method method3) {
        super(1, ᛳᛱᛶᛸ.class, "pagerIsIdle", "hook$pagerIsIdle(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Landroid/view/ViewGroup;)Z", 0);
        this.ᲁᛱᲇᛳ = method;
        this.ᛲᛴᲁᛷ = method2;
        this.ᲇᲈᛱᛵ = method3;
    }
}
