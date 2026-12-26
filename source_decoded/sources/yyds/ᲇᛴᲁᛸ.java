package yyds;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.EditText;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.awemes.MainActivity;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲇᛴᲁᛸ implements View.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Serializable ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public native /* synthetic */ ᲇᛴᲁᛸ(Dialog dialog, Context context, String str, String str2, Object obj, Integer num, byte b);

    public native /* synthetic */ ᲇᛴᲁᛸ(ImageUrlStruct imageUrlStruct, List list, Integer num, Context context, String str, Aweme aweme);

    @Override // android.view.View.OnClickListener
    public final native void onClick(View view);

    public /* synthetic */ ᲇᛴᲁᛸ(ᛱᛸᲁᛳ r2, ᛶᲀᛳᛲ r3, ᛶᲀᛳᛲ r4, ᛶᲀᛳᛲ r5, ᛲᲁᲇᛱ r6, AlertDialog alertDialog) {
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᲁᲈᲁᛶ = r2;
        this.ᲀᛵᛵᲁ = r3;
        this.ᛲᛲᛸᲈ = r4;
        this.ᛸᛳᛱᛷ = r5;
        this.ᲁᲈᛳᛸ = r6;
        this.ᛷᲈᛸᲀ = alertDialog;
    }

    public /* synthetic */ ᲇᛴᲁᛸ(ᲁᛴᛱᛵ r2, String str, MainActivity mainActivity, ᛶᲀᛳᛲ r5, AlertDialog alertDialog, SharedPreferences sharedPreferences) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = str;
        this.ᛸᛳᛱᛷ = mainActivity;
        this.ᲀᛵᛵᲁ = r5;
        this.ᛷᲈᛸᲀ = alertDialog;
        this.ᲁᲈᛳᛸ = sharedPreferences;
    }

    public /* synthetic */ ᲇᛴᲁᛸ(ᛶᲀᛳᛲ r2, EditText editText, ᛲᲁᛶᛱ r4, Context context, ᛶᛱᲇ r6, AlertDialog alertDialog) {
        this.ᛴᛱᛲᛵ = (byte) 5;
        this.ᲀᛵᛵᲁ = r2;
        this.ᲁᲈᲁᛶ = editText;
        this.ᛲᛲᛸᲈ = r4;
        this.ᛸᛳᛱᛷ = context;
        this.ᲁᲈᛳᛸ = r6;
        this.ᛷᲈᛸᲀ = alertDialog;
    }
}
