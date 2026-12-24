package yyds;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᛲᛶᛳ implements TextWatcher {
    public final /* synthetic */ EditText ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛴᛱᛲᛵ;
    public final /* synthetic */ TextView ᲁᲈᲁᛶ;

    public ᛷᛲᛶᛳ(ᛶᲀᛳᛲ r1, EditText editText, TextView textView) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = editText;
        this.ᲁᲈᲁᛶ = textView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String string;
        if (editable == null || (string = editable.toString()) == null) {
            string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-347914370551808L);
        }
        List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(string, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-347918665519104L)}, 6);
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(arrayList2);
        ᲈᲀᛶ.ᲀᛵᛵᲁ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
