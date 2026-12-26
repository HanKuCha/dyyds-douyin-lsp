package yyds;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛲᛳᛲ extends SpannableStringBuilder {
    public final ArrayList ᛲᛲᛸᲈ;
    public final Class ᛴᛱᛲᛵ;

    public ᲇᛲᛳᛲ(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.ᛲᛲᛸᲈ = new ArrayList();
        ᛶᛱᛱᛸ.ᲇᛸᛵᛶ(cls, "watcherClass cannot be null");
        this.ᛴᛱᛲᛵ = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        ᛱᛷᛸᲀ r0;
        if (ᛸᛲᛵᲁ(obj) && (r0 = ᲇᛲᛲᛳ(obj)) != null) {
            obj = r0;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        ᛱᛷᛸᲀ r0;
        if (ᛸᛲᛵᲁ(obj) && (r0 = ᲇᛲᛲᛳ(obj)) != null) {
            obj = r0;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        ᛱᛷᛸᲀ r0;
        if (ᛸᛲᛵᲁ(obj) && (r0 = ᲇᛲᛲᛳ(obj)) != null) {
            obj = r0;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        if (this.ᛴᛱᛲᛵ != cls) {
            return super.getSpans(i, i2, cls);
        }
        ᛱᛷᛸᲀ[] r1 = (ᛱᛷᛸᲀ[]) super.getSpans(i, i2, ᛱᛷᛸᲀ.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, r1.length);
        for (int i3 = 0; i3 < r1.length; i3++) {
            objArr[i3] = r1[i3].ᛴᛱᛲᛵ;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        if (cls == null || this.ᛴᛱᛲᛵ == cls) {
            cls = ᛱᛷᛸᲀ.class;
        }
        return super.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        ᛱᛷᛸᲀ r0;
        if (ᛸᛲᛵᲁ(obj)) {
            r0 = ᲇᛲᛲᛳ(obj);
            if (r0 != null) {
                obj = r0;
            }
        } else {
            r0 = null;
        }
        super.removeSpan(obj);
        if (r0 != null) {
            this.ᛲᛲᛸᲈ.remove(r0);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence) {
        ᛶᛴᛵᲁ();
        super.replace(i, i2, charSequence);
        ᲇᛸᛵᛶ();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        if (ᛸᛲᛵᲁ(obj)) {
            ᛱᛷᛸᲀ r0 = new ᛱᛷᛸᲀ(obj);
            this.ᛲᛲᛸᲈ.add(r0);
            obj = r0;
        }
        super.setSpan(obj, i, i2, i3);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return new ᲇᛲᛳᛲ(this.ᛴᛱᛲᛵ, this, i, i2);
    }

    public final void ᛶᛴᛵᲁ() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.ᛲᛲᛸᲈ;
            if (i >= arrayList.size()) {
                return;
            }
            ((ᛱᛷᛸᲀ) arrayList.get(i)).ᛲᛲᛸᲈ.incrementAndGet();
            i++;
        }
    }

    public final boolean ᛸᛲᛵᲁ(Object obj) {
        if (obj != null) {
            return this.ᛴᛱᛲᛵ == obj.getClass();
        }
        return false;
    }

    public final ᛱᛷᛸᲀ ᲇᛲᛲᛳ(Object obj) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.ᛲᛲᛸᲈ;
            if (i >= arrayList.size()) {
                return null;
            }
            ᛱᛷᛸᲀ r1 = (ᛱᛷᛸᲀ) arrayList.get(i);
            if (r1.ᛴᛱᛲᛵ == obj) {
                return r1;
            }
            i++;
        }
    }

    public final void ᲇᛸᛵᛶ() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.ᛲᛲᛸᲈ;
            if (i >= arrayList.size()) {
                return;
            }
            ((ᛱᛷᛸᲀ) arrayList.get(i)).ᛲᛲᛸᲈ.decrementAndGet();
            i++;
        }
    }

    public final void ᲈᛵᲇᛶ() {
        ᲇᛸᛵᛶ();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.ᛲᛲᛸᲈ;
            if (i >= arrayList.size()) {
                return;
            }
            ((ᛱᛷᛸᲀ) arrayList.get(i)).onTextChanged(this, 0, length(), length());
            i++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        replace(i, i2, charSequence, i3, i4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence) {
        replace(i, i2, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i) {
        super.append(charSequence, obj, i);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        ᛶᛴᛵᲁ();
        super.replace(i, i2, charSequence, i3, i4);
        ᲇᛸᛵᛶ();
        return this;
    }

    public ᲇᛲᛳᛲ(Class cls, ᲇᛲᛳᛲ r2, int i, int i2) {
        super(r2, i, i2);
        this.ᛲᛲᛸᲈ = new ArrayList();
        ᛶᛱᛱᛸ.ᲇᛸᛵᛶ(cls, "watcherClass cannot be null");
        this.ᛴᛱᛲᛵ = cls;
    }
}
