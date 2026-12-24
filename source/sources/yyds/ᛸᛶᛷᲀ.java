package yyds;

import android.widget.TextView;
import com.android.NativeUtil;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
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
        super(1, ᛳᛱᛶᛸ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-390808208936960L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-390885518348288L), 0);
        this.ᲁᛱᲇᛳ = textView;
        this.ᛲᛴᲁᛷ = textView2;
        this.ᲇᲈᛱᛵ = num;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final native Object ᲁᲈᲁᛶ(Object obj);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᛶᛷᲀ(Method method, Method method2, Method method3) {
        super(1, ᛳᛱᛶᛸ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1193129574666240L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1193181114273792L), 0);
        this.ᲁᛱᲇᛳ = method;
        this.ᛲᛴᲁᛷ = method2;
        this.ᲇᲈᛱᛵ = method3;
    }
}
