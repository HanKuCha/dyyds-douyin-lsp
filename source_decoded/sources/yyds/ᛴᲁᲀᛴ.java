package yyds;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲁᲀᛴ extends ᛵᛴᛸᛴ {
    public final /* synthetic */ byte ᛸᛲᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛴᲁᲀᛴ(ᛵᛷᲇᛶ r1, byte b) {
        super(r1);
        this.ᛸᛲᛵᲁ = b;
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final int ᛲᛲᛸᲈ(View view) {
        int i;
        int i2;
        byte b = this.ᛸᛲᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲁᲀᲀ r0 = (ᲈᲁᲀᲀ) view.getLayoutParams();
                ((ᛵᛷᲇᛶ) obj).getClass();
                i = ᛵᛷᲇᛶ.ᛳᲈᲁᛲ(view);
                i2 = ((ViewGroup.MarginLayoutParams) r0).leftMargin;
                break;
            default:
                ᲈᲁᲀᲀ r1 = (ᲈᲁᲀᲀ) view.getLayoutParams();
                ((ᛵᛷᲇᛶ) obj).getClass();
                i = ᛵᛷᲇᛶ.ᲇᲀᛴᛸ(view);
                i2 = ((ViewGroup.MarginLayoutParams) r1).topMargin;
                break;
        }
        return i - i2;
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final int ᛲᛴᲁᛷ(View view) {
        byte b = this.ᛸᛲᛵᲁ;
        Object obj = this.ᲇᛲᛲᛳ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Rect rect = (Rect) obj;
                ((ᛵᛷᲇᛶ) obj2).ᛶᛲᲈᲈ(rect, view);
                return rect.right;
            default:
                Rect rect2 = (Rect) obj;
                ((ᛵᛷᲇᛶ) obj2).ᛶᛲᲈᲈ(rect2, view);
                return rect2.bottom;
        }
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final int ᛴᛱᛲᛵ(View view) {
        byte b = this.ᛸᛲᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲁᲀᲀ r0 = (ᲈᲁᲀᲀ) view.getLayoutParams();
                ((ᛵᛷᲇᛶ) obj).getClass();
                Rect rect = ((ᲈᲁᲀᲀ) view.getLayoutParams()).ᲈᛵᲇᛶ;
                return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) r0).topMargin + ((ViewGroup.MarginLayoutParams) r0).bottomMargin;
            default:
                ᲈᲁᲀᲀ r1 = (ᲈᲁᲀᲀ) view.getLayoutParams();
                ((ᛵᛷᲇᛶ) obj).getClass();
                return ᛵᛷᲇᛶ.ᛲᲀᛳᛶ(view) + ((ViewGroup.MarginLayoutParams) r1).leftMargin + ((ViewGroup.MarginLayoutParams) r1).rightMargin;
        }
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final void ᛵᛷᛶ(int i) {
        switch (this.ᛸᛲᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛵᛷᲇᛶ) this.ᲈᛵᲇᛶ).ᛳᲁᲇ(i);
                break;
            default:
                ((ᛵᛷᲇᛶ) this.ᲈᛵᲇᛶ).ᛶᛱᛸᛲ(i);
                break;
        }
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final int ᛶᛲᲁᲀ() {
        switch (this.ᛸᛲᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛵᛷᲇᛶ) this.ᲈᛵᲇᛶ).ᲀᲈᛳᲁ();
            default:
                return ((ᛵᛷᲇᛶ) this.ᲈᛵᲇᛶ).ᛵᛸᛵᛴ();
        }
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final int ᛷᲈᛸᲀ() {
        switch (this.ᛸᛲᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛵᛷᲇᛶ) this.ᲈᛵᲇᛶ).ᲁᲈᛳᛸ;
            default:
                return ((ᛵᛷᲇᛶ) this.ᲈᛵᲇᛶ).ᛶᛲᲁᲀ;
        }
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final int ᛸᛲᛵᲁ(View view) {
        int i;
        int i2;
        byte b = this.ᛸᛲᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲁᲀᲀ r0 = (ᲈᲁᲀᲀ) view.getLayoutParams();
                ((ᛵᛷᲇᛶ) obj).getClass();
                i = ᛵᛷᲇᛶ.ᲁᛵᛵᛶ(view);
                i2 = ((ViewGroup.MarginLayoutParams) r0).rightMargin;
                break;
            default:
                ᲈᲁᲀᲀ r1 = (ᲈᲁᲀᲀ) view.getLayoutParams();
                ((ᛵᛷᲇᛶ) obj).getClass();
                i = ᛵᛷᲇᛶ.ᲇᲈᛷᲈ(view);
                i2 = ((ViewGroup.MarginLayoutParams) r1).bottomMargin;
                break;
        }
        return i + i2;
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final int ᛸᛳᛱᛷ() {
        int i;
        int i2;
        byte b = this.ᛸᛲᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛵᛷᲇᛶ r1 = (ᛵᛷᲇᛶ) obj;
                i = r1.ᲁᛱᲇᛳ;
                i2 = r1.ᛶᲈᛸ();
                break;
            default:
                ᛵᛷᲇᛶ r2 = (ᛵᛷᲇᛶ) obj;
                i = r2.ᛲᛴᲁᛷ;
                i2 = r2.ᲇᛵᲀᛷ();
                break;
        }
        return i - i2;
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final int ᲀᛵᛵᲁ() {
        switch (this.ᛸᛲᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛵᛷᲇᛶ) this.ᲈᛵᲇᛶ).ᛶᲈᛸ();
            default:
                return ((ᛵᛷᲇᛶ) this.ᲈᛵᲇᛶ).ᲇᛵᲀᛷ();
        }
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final int ᲁᛱᲇᛳ() {
        int i;
        int i2;
        byte b = this.ᛸᛲᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛵᛷᲇᛶ r2 = (ᛵᛷᲇᛶ) obj;
                i = r2.ᲁᛱᲇᛳ - r2.ᲀᲈᛳᲁ();
                i2 = r2.ᛶᲈᛸ();
                break;
            default:
                ᛵᛷᲇᛶ r3 = (ᛵᛷᲇᛶ) obj;
                i = r3.ᛲᛴᲁᛷ - r3.ᛵᛸᛵᛴ();
                i2 = r3.ᲇᛵᲀᛷ();
                break;
        }
        return i - i2;
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final int ᲁᲈᛳᛸ() {
        switch (this.ᛸᛲᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛵᛷᲇᛶ) this.ᲈᛵᲇᛶ).ᛶᛲᲁᲀ;
            default:
                return ((ᛵᛷᲇᛶ) this.ᲈᛵᲇᛶ).ᲁᲈᛳᛸ;
        }
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final int ᲁᲈᲁᛶ() {
        switch (this.ᛸᛲᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛵᛷᲇᛶ) this.ᲈᛵᲇᛶ).ᲁᛱᲇᛳ;
            default:
                return ((ᛵᛷᲇᛶ) this.ᲈᛵᲇᛶ).ᛲᛴᲁᛷ;
        }
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final int ᲇᛸᛵᛶ(View view) {
        byte b = this.ᛸᛲᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲁᲀᲀ r0 = (ᲈᲁᲀᲀ) view.getLayoutParams();
                ((ᛵᛷᲇᛶ) obj).getClass();
                return ᛵᛷᲇᛶ.ᛲᲀᛳᛶ(view) + ((ViewGroup.MarginLayoutParams) r0).leftMargin + ((ViewGroup.MarginLayoutParams) r0).rightMargin;
            default:
                ᲈᲁᲀᲀ r1 = (ᲈᲁᲀᲀ) view.getLayoutParams();
                ((ᛵᛷᲇᛶ) obj).getClass();
                Rect rect = ((ᲈᲁᲀᲀ) view.getLayoutParams()).ᲈᛵᲇᛶ;
                return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) r1).topMargin + ((ViewGroup.MarginLayoutParams) r1).bottomMargin;
        }
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final int ᲇᲈᛱᛵ(View view) {
        byte b = this.ᛸᛲᛵᲁ;
        Object obj = this.ᲇᛲᛲᛳ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Rect rect = (Rect) obj;
                ((ᛵᛷᲇᛶ) obj2).ᛶᛲᲈᲈ(rect, view);
                return rect.left;
            default:
                Rect rect2 = (Rect) obj;
                ((ᛵᛷᲇᛶ) obj2).ᛶᛲᲈᲈ(rect2, view);
                return rect2.top;
        }
    }
}
