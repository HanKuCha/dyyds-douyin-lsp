package yyds;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛷᛸᲀ implements TextWatcher, SpanWatcher {
    public final AtomicInteger ᛲᛲᛸᲈ = new AtomicInteger(0);
    public final Object ᛴᛱᛲᛵ;

    public ᛱᛷᛸᲀ(Object obj) {
        this.ᛴᛱᛲᛵ = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.ᛴᛱᛲᛵ).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ((TextWatcher) this.ᛴᛱᛲᛵ).beforeTextChanged(charSequence, i, i2, i3);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i, int i2) {
        if (this.ᛲᛲᛸᲈ.get() <= 0 || !(obj instanceof ᲀᛶᛵᲀ)) {
            ((SpanWatcher) this.ᛴᛱᛲᛵ).onSpanAdded(spannable, obj, i, i2);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i, int i2, int i3, int i4) {
        if (this.ᛲᛲᛸᲈ.get() <= 0 || !(obj instanceof ᲀᛶᛵᲀ)) {
            ((SpanWatcher) this.ᛴᛱᛲᛵ).onSpanChanged(spannable, obj, i, i2, i3, i4);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i, int i2) {
        if (this.ᛲᛲᛸᲈ.get() <= 0 || !(obj instanceof ᲀᛶᛵᲀ)) {
            ((SpanWatcher) this.ᛴᛱᛲᛵ).onSpanRemoved(spannable, obj, i, i2);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ((TextWatcher) this.ᛴᛱᛲᛵ).onTextChanged(charSequence, i, i2, i3);
    }
}
