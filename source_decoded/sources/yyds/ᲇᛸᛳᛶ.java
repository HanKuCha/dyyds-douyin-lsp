package yyds;

import android.R;
import android.content.Context;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public interface ᲇᛸᛳᛶ {
    static TextView ᲈᛵᲇᛶ(View view) {
        if (!(view instanceof TextView)) {
            View viewFindViewById = view.findViewById(R.id.message);
            if (viewFindViewById instanceof TextView) {
                return (TextView) viewFindViewById;
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("You must include a TextView with an ID value of message (xml code: android:id=\"@android:id/message\", java code: view.setId(android.R.id.message))");
            return null;
        }
        if (view.getId() == -1) {
            view.setId(R.id.message);
        } else if (view.getId() != 16908299) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("You must set the ID value of TextView to android.R.id.message");
            return null;
        }
        return (TextView) view;
    }

    void cancel();

    void setDuration(int i);

    void setGravity(int i, int i2, int i3);

    void setMargin(float f, float f2);

    void setText(CharSequence charSequence);

    void setView(View view);

    void show();

    Context ᛶᛴᛵᲁ();
}
