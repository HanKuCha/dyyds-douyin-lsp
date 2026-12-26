package yyds;

import android.view.View;
import android.widget.ImageView;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᛵᛱᛱ implements View.OnClickListener {
    public final /* synthetic */ MainActivity ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ImageView ᲁᲈᲁᛶ;

    public /* synthetic */ ᛸᛵᛱᛱ(MainActivity mainActivity, ImageView imageView, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = mainActivity;
        this.ᲁᲈᲁᛶ = imageView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        ImageView imageView = this.ᲁᲈᲁᛶ;
        MainActivity mainActivity = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                List list = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᲇᲀᛴᛸ(imageView);
                break;
            case 1:
                List list2 = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᲇᲀᛴᛸ(imageView);
                break;
            default:
                List list3 = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᲇᲀᛴᛸ(imageView);
                break;
        }
    }
}
