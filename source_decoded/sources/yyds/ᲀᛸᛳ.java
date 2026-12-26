package yyds;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.WindowInsets;
import androidx.appcompat.widget.SearchView;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛸᛳ implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᲀᛸᛳ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                WindowInsets rootWindowInsets = view.getRootView().getRootWindowInsets();
                ᲁᛸᛳᲁ r0 = (ᲁᛸᛳᲁ) obj;
                ᛷᲈᛵᛲ r2 = (ᛷᲈᛵᛲ) r0.ᲁᲈᲁᛶ;
                if (rootWindowInsets == null) {
                    int i9 = DialogXBaseRelativeLayout.ᲇᲈᛷᲈ;
                } else {
                    int i10 = DialogXBaseRelativeLayout.ᲇᲈᛷᲈ;
                    r2.ᲈᛵᲇᛶ(ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(null, rootWindowInsets), new ᛶᲈᲈᛶ((ᛶᲈᲈᛶ) r0.ᛲᛲᛸᲈ));
                }
                break;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.ᛵᲇᛴᲇ;
                View view2 = searchView.ᲇᲀᛴᛸ;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.ᲈᛴᛱᲇ.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean z = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ(searchView);
                    int dimensionPixelSize = searchView.ᛶᛱᛸᛲ ? resources.getDimensionPixelSize(1711734826) + resources.getDimensionPixelSize(1711734825) : 0;
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    int i11 = rect.left;
                    searchAutoComplete.setDropDownHorizontalOffset(z ? -i11 : paddingLeft - (i11 + dimensionPixelSize));
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
                }
                break;
        }
    }
}
