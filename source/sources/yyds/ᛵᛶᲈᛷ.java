package yyds;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Switch;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛵᛶᲈᛷ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ ᛶᛴᛲᲀ ᛲᛲᛸᲈ;
    public final /* synthetic */ Context ᛴᛱᛲᛵ;
    public final /* synthetic */ EditText ᛷᲈᛸᲀ;
    public final /* synthetic */ EditText ᛸᛳᛱᛷ;
    public final /* synthetic */ Switch ᲀᛵᛵᲁ;
    public final /* synthetic */ EditText ᲁᲈᲁᛶ;

    public /* synthetic */ ᛵᛶᲈᛷ(Context context, ᛶᛴᛲᲀ r2, EditText editText, EditText editText2, Switch r5, EditText editText3) {
        this.ᛴᛱᛲᛵ = context;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = editText;
        this.ᛸᛳᛱᛷ = editText2;
        this.ᲀᛵᛵᲁ = r5;
        this.ᛷᲈᛸᲀ = editText3;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        Context context = this.ᛴᛱᛲᛵ;
        ᛶᛴᛲᲀ r0 = this.ᛲᛲᛸᲈ;
        EditText editText = this.ᲁᲈᲁᛶ;
        EditText editText2 = this.ᛸᛳᛱᛷ;
        Switch r4 = this.ᲀᛵᛵᲁ;
        EditText editText3 = this.ᛷᲈᛸᲀ;
        try {
            ᲇᲀᛶᛲ r5 = ᲀᛷᛷᛱ.ᲇᲈᛱᛵ();
            if (r5 == null) {
                ᛷᲀᛲᛶ r13 = ᛶᛶᛱᲇ.ᛶᛴᛵᲁ;
                ᛶᛶᛱᲇ.ᛶᛴᛵᲁ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294648186146816L));
            } else {
                View view = (View) r5.ᛴᛱᛲᛵ;
                ViewGroup viewGroup = (ViewGroup) r5.ᛲᛲᛸᲈ;
                ((WeakHashMap) r0.ᛲᛲᛸᲈ).put(view, new WeakReference(viewGroup));
                ᛸᲀᲈᛷ r1 = ᲀᛸᛷ.ᛶᛴᛵᲁ;
                Float f = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText.getText().toString());
                float fFloatValue = f != null ? f.floatValue() : 0.0f;
                Float f2 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText2.getText().toString());
                float fFloatValue2 = f2 != null ? f2.floatValue() : 0.0f;
                boolean zIsChecked = r4.isChecked();
                Float f3 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText3.getText().toString());
                ᲀᛸᛷ.ᛶᛲᲁᲀ(view, viewGroup, fFloatValue, fFloatValue2, zIsChecked, f3 != null ? f3.floatValue() : 1.0f);
            }
        } catch (Exception e) {
            ᛷᲀᛲᛶ r2 = ᛶᛶᛱᲇ.ᛶᛴᛵᲁ;
            ᛶᛶᛱᲇ.ᛶᛴᛵᲁ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294691135819776L) + e.getMessage());
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294721200590848L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}
