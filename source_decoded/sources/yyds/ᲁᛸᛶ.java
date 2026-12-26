package yyds;

import android.view.View;
import android.widget.Switch;
import android.widget.TextView;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲁᛸᛶ implements ᲀᛲᛷᛴ, ᛶᛱᛷᛲ {
    public final /* synthetic */ Serializable ᛲᛲᛸᲈ;
    public final /* synthetic */ Object ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ᲁᛸᛶ(TextView textView, String[] strArr, View view, Switch r4) {
        this.ᛴᛱᛲᛵ = textView;
        this.ᛲᛲᛸᲈ = strArr;
        this.ᲁᲈᲁᛶ = view;
        this.ᛸᛳᛱᛷ = r4;
    }

    @Override // yyds.ᲀᛲᛷᛴ
    public final void ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r4) {
        ᲇᲇᛶ.ᲀᛵᛵᲁ((AtomicBoolean) this.ᛴᛱᛲᛵ, (ᛳᲈᲁᛲ) this.ᲁᲈᲁᛶ, (AtomicBoolean) this.ᛲᛲᛸᲈ, (ᲁᛱᲀᲈ) this.ᛸᛳᛱᛷ);
    }

    @Override // yyds.ᛶᛱᛷᛲ
    public final void ᲈᛵᲇᛶ(int i, Object obj) {
        TextView textView = (TextView) this.ᛴᛱᛲᛵ;
        String[] strArr = (String[]) this.ᛲᛲᛸᲈ;
        View view = (View) this.ᲁᲈᲁᛶ;
        Switch r5 = (Switch) this.ᛸᛳᛱᛷ;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        ᛷᛸᛵᛴ.ᲇᲇᛳᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[149], Integer.valueOf(i));
        ᲇᲁᲇᲁ.ᛶᛲᲁᲀ(textView, strArr, view, r5);
        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存成功，重启抖音后生效");
    }

    public /* synthetic */ ᲁᛸᛶ(AtomicBoolean atomicBoolean, ᛳᲈᲁᛲ r2, AtomicBoolean atomicBoolean2, ᲁᛱᲀᲈ r4) {
        this.ᛴᛱᛲᛵ = atomicBoolean;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = atomicBoolean2;
        this.ᛸᛳᛱᛷ = r4;
    }
}
