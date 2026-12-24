package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.awemes.MainActivity;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛴᲀᲈᲀ implements View.OnLongClickListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛴᲀᲈᲀ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws NoSuchAlgorithmException {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲁᛸᛲᛶ) obj).ᛶᛴᛵᲁ();
                return true;
            case 1:
                ᛷᛴᛸᛴ.ᛸᛲᛵᲁ(obj);
                return true;
            case 2:
                MainActivity mainActivity = (MainActivity) obj;
                ᛶᛵᲀᛱ r8 = mainActivity.ᛱᛸᛷᛸ;
                if (r8 != null) {
                    SharedPreferences sharedPreferences = r8.ᛴᛱᛲᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-415375421870080L));
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-415388306771968L);
                    ᲈᛳᛷᛷ.ᛶᲈᛸ(mainActivity, sharedPreferences, Boolean.TRUE);
                }
                return true;
            case 3:
                ᛲᛸᛳᛱ r7 = (ᛲᛸᛳᛱ) ᲈᛴᛸᛸ.ᲁᲈᲁᛶ.get((TextView) obj);
                if (r7 == null || !((String) r7.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ).equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1039898026446848L))) {
                    return false;
                }
                ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                if (!r7.ᛶᛴᛵᲁ(ᛵᛸᛶᛳ.ᲁᛱᲇᛳ())) {
                    return false;
                }
                Context context = view.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1039919501283328L);
                ᛴᛳᛳᛵ.ᲈᛴᛸᲀ(context, null);
                return true;
            case 4:
                Context context2 = (Context) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-397641501904896L);
                LinearLayout linearLayout = new LinearLayout(context2);
                linearLayout.setOrientation(1);
                linearLayout.setPadding(0, ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(8), 0, ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(4));
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-397675861643264L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                linearLayout.addView(ᲁᛲᲇᛳ.ᲇᲀᛴᛸ(context2, str, ᛷᛸᛵᛴ.ᛶᛱᛳᛸ(), new ᛴᲈᛶᛱ((byte) 4)));
                linearLayout.addView(ᲁᛲᲇᛳ.ᲇᲀᛴᛸ(context2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-397705926414336L), ((Boolean) ᛷᛸᛵᛴ.ᛲᛶᲀᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[67])).booleanValue(), new ᛴᲈᛶᛱ((byte) 5)));
                new AlertDialog.Builder(context2).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-397744581120000L)).setView(linearLayout).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-397766055956480L), (DialogInterface.OnClickListener) null).show();
                return true;
            case 5:
                Context context3 = view.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-891463956697088L);
                ᛴᛳᛳᛵ.ᲈᛴᛸᲀ(context3, new ᛷᲀᛴᛱ((LinkedHashMap) obj, (byte) 28));
                return true;
            default:
                Context context4 = ((ᛶᛳᛴᛴ) obj).getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-380002071220224L);
                ᛴᛳᛳᛵ.ᲀᛱᛶ(context4);
                return true;
        }
    }
}
