package yyds;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲁᲀᛲ implements ᛴᛵᲇᛶ {
    public boolean ᛲᛲᛸᲈ;
    public Drawable ᛲᛴᲁᛷ;
    public Drawable ᛴᛱᛲᛵ;
    public ᛱᛳᲀᛳ ᛶᛲᲁᲀ;
    public Toolbar ᛶᛴᛵᲁ;
    public Window.Callback ᛷᲈᛸᲀ;
    public Drawable ᛸᛲᛵᲁ;
    public CharSequence ᛸᛳᛱᛷ;
    public CharSequence ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public boolean ᲁᲈᛳᛸ;
    public CharSequence ᲁᲈᲁᛶ;
    public View ᲇᛲᛲᛳ;
    public Drawable ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public final void ᛶᛴᛵᲁ(int i) {
        View view;
        Toolbar toolbar = this.ᛶᛴᛵᲁ;
        int i2 = this.ᲈᛵᲇᛶ ^ i;
        this.ᲈᛵᲇᛶ = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    ᲈᛵᲇᛶ();
                }
                if ((this.ᲈᛵᲇᛶ & 4) != 0) {
                    Drawable drawable = this.ᛴᛱᛲᛵ;
                    if (drawable == null) {
                        drawable = this.ᛲᛴᲁᛷ;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i2 & 3) != 0) {
                ᲇᛲᛲᛳ();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    toolbar.setTitle(this.ᲁᲈᲁᛶ);
                    toolbar.setSubtitle(this.ᛸᛳᛱᛷ);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.ᲇᛲᛲᛳ) == null) {
                return;
            }
            if ((i & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    public final void ᲇᛲᛲᛳ() {
        Drawable drawable;
        int i = this.ᲈᛵᲇᛶ;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.ᲇᛸᛵᛶ) == null) {
            drawable = this.ᛸᛲᛵᲁ;
        }
        this.ᛶᛴᛵᲁ.setLogo(drawable);
    }

    public final void ᲈᛵᲇᛶ() {
        if ((this.ᲈᛵᲇᛶ & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.ᲀᛵᛵᲁ);
            Toolbar toolbar = this.ᛶᛴᛵᲁ;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.ᲁᛱᲇᛳ);
            } else {
                toolbar.setNavigationContentDescription(this.ᲀᛵᛵᲁ);
            }
        }
    }
}
