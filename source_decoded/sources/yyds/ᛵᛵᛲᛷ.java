package yyds;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛵᛲᛷ extends Toast implements ᲇᛸᛳᛶ {
    public final Application ᛶᛴᛵᲁ;
    public TextView ᲈᛵᲇᛶ;

    public ᛵᛵᛲᛷ(Application application) {
        super(application);
        this.ᛶᛴᛵᲁ = application;
    }

    @Override // android.widget.Toast, yyds.ᲇᛸᛳᛶ
    public final void setText(CharSequence charSequence) {
        TextView textView = this.ᲈᛵᲇᛶ;
        if (textView != null) {
            textView.setText(charSequence);
            return;
        }
        try {
            super.setText(charSequence);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.Toast, yyds.ᲇᛸᛳᛶ
    public final void setView(View view) {
        super.setView(view);
        if (view == null) {
            this.ᲈᛵᲇᛶ = null;
        } else {
            this.ᲈᛵᲇᛶ = ᲇᛸᛳᛶ.ᲈᛵᲇᛶ(view);
        }
    }

    @Override // yyds.ᲇᛸᛳᛶ
    public final Context ᛶᛴᛵᲁ() {
        return this.ᛶᛴᛵᲁ;
    }
}
