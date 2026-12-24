package yyds;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᲀᛶᲀ implements TextWatcher {
    public final /* synthetic */ ᲇᲇᛱᛱ ᛲᛲᛸᲈ;
    public final /* synthetic */ View ᛴᛱᛲᛵ;
    public final /* synthetic */ TextView ᛷᲈᛸᲀ;
    public final /* synthetic */ TextView ᛸᛳᛱᛷ;
    public final /* synthetic */ ArrayList ᲀᛵᛵᲁ;
    public final /* synthetic */ Set ᲁᲈᛳᛸ;
    public final /* synthetic */ View ᲁᲈᲁᛶ;

    public ᲈᲀᛶᲀ(View view, ᲇᲇᛱᛱ r2, View view2, TextView textView, ArrayList arrayList, TextView textView2, Set set) {
        this.ᛴᛱᛲᛵ = view;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = view2;
        this.ᛸᛳᛱᛷ = textView;
        this.ᲀᛵᛵᲁ = arrayList;
        this.ᛷᲈᛸᲀ = textView2;
        this.ᲁᲈᛳᛸ = set;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String lowerCase;
        String string;
        String string2;
        this.ᛴᛱᛲᛵ.setVisibility((editable == null || editable.length() == 0) ? 8 : 0);
        if (editable == null || BaseInputConnection.getComposingSpanStart(editable) == BaseInputConnection.getComposingSpanEnd(editable)) {
            if (editable == null || (string = editable.toString()) == null || (string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string).toString()) == null) {
                lowerCase = null;
            } else {
                Locale locale = Locale.ROOT;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-342107574767616L);
                lowerCase = string2.toLowerCase(locale);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-342129049604096L);
            }
            if (lowerCase == null) {
                lowerCase = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-342202064048128L);
            }
            int length = lowerCase.length();
            ᲇᲇᛱᛱ r3 = this.ᛲᛲᛸᲈ;
            View view = this.ᲁᲈᲁᛶ;
            TextView textView = this.ᛸᛳᛱᛷ;
            ArrayList<ᛷᛸᛲᲁ> arrayList = this.ᲀᛵᛵᲁ;
            if (length == 0) {
                r3.ᛴᛱᛲᛵ = false;
                view.setVisibility(8);
                textView.setVisibility(8);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ᛱᛶᲀᲁ.ᲇᲀᛴᛸ(this.ᲁᲈᛳᛸ, (ᛷᛸᛲᲁ) it.next());
                }
                return;
            }
            r3.ᛴᛱᛲᛵ = true;
            boolean z = false;
            int i = 0;
            for (ᛷᛸᛲᲁ r8 : arrayList) {
                boolean z2 = false;
                for (ᲀᲇᛸᛳ r11 : r8.ᲇᛲᛲᛳ) {
                    boolean z3 = r11.ᲈᛵᲇᛶ == 0 && !r11.ᲇᛲᛲᛳ && ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(r11.ᛸᛲᛵᲁ, lowerCase, false);
                    r11.ᛶᛴᛵᲁ.setVisibility(z3 ? 0 : 8);
                    if (z3) {
                        i++;
                        z2 = true;
                    }
                }
                r8.ᲈᛵᲇᛶ.setVisibility(z2 ? 0 : 8);
                r8.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ.setRotation(90.0f);
                if (z2) {
                    z = true;
                }
            }
            if (z) {
                view.setVisibility(8);
                textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97328798633984L) + i + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97345978503168L));
                textView.setVisibility(0);
                return;
            }
            textView.setVisibility(8);
            this.ᛷᲈᛸᲀ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97367453339648L) + lowerCase + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97393223143424L));
            view.setVisibility(0);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
