package yyds;

import android.view.View;
import android.widget.Switch;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᛳᲁᲇ implements View.OnClickListener {
    public final /* synthetic */ Switch ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᛳᲁᲇ(Switch r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        Switch r0 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r0.toggle();
                break;
            case 1:
                r0.toggle();
                break;
            case 2:
                r0.toggle();
                break;
            case 3:
                r0.toggle();
                break;
            case 4:
                r0.toggle();
                break;
            case 5:
                r0.toggle();
                break;
            case 6:
                r0.toggle();
                break;
            case 7:
                r0.setChecked(!r0.isChecked());
                break;
            default:
                r0.setChecked(!r0.isChecked());
                break;
        }
    }
}
