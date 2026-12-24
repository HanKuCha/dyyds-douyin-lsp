package yyds;

import android.R;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᲀᛴᛸ extends ArrayAdapter {
    public final /* synthetic */ Context ᛴᛱᛲᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᲀᛴᛸ(Context context, ArrayList arrayList) {
        super(context, R.layout.simple_spinner_item, arrayList);
        this.ᛴᛱᛲᛵ = context;
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i, View view, ViewGroup viewGroup) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-110806406008832L);
        View dropDownView = super.getDropDownView(i, view, viewGroup);
        TextView textView = dropDownView instanceof TextView ? (TextView) dropDownView : null;
        if (textView != null) {
            Context context = this.ᛴᛱᛲᛵ;
            textView.setTextColor(context.getColor(1711669495));
            textView.setBackgroundColor(context.getColor(1711669444));
            textView.setPadding(24, 18, 24, 18);
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-110836470779904L);
        return dropDownView;
    }
}
