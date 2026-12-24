package yyds;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.Editable;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.ss.android.ugc.awemes.MainActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛲᲀᛴᛷ implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛲᲀᛴᛷ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, final boolean z) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                LinearLayout linearLayout = (LinearLayout) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-317261188960256L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᛵᛸᲈᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[84], Boolean.valueOf(z));
                linearLayout.setVisibility(z ? 8 : 0);
                if (ᛷᛸᛵᛴ.ᲈᛶᛱᛳ()) {
                    if (!z) {
                        ᛵᛲᛴᛵ r5 = ᛵᛲᛴᛵ.ᛶᛴᛵᲁ;
                        r5.getClass();
                        ᛵᛲᛴᛵ.ᛸᛲᛵᲁ();
                        ᛵᛲᛴᛵ.ᲈᛵᲇᛶ(r5);
                    } else {
                        ᛵᛲᛴᛵ.ᛶᛴᛵᲁ.getClass();
                        ᛵᛲᛴᛵ.ᲇᛲᛲᛳ(null);
                    }
                }
                break;
            case 1:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1327416022142976L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᲈᛳᛴᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[92], Boolean.valueOf(z));
                ((ᛷᲇᛷᛴ) obj).ᛶᛵ.setVisibility(z ? 0 : 8);
                break;
            case 2:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338589996552192L);
                EditText editText = ((ᲁᲀᛵᲇ) obj).ᲁᛱᲇᛳ;
                editText.setEnabled(z);
                if (z) {
                    Editable text = editText.getText();
                    if (text == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(text)) {
                        editText.setText(new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338645831127040L), Locale.getDefault()).format(new Date()));
                    }
                }
                break;
            case 3:
                final MainActivity mainActivity = (MainActivity) obj;
                List list = MainActivity.ᛴᛸᲁᛷ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-415499975921664L);
                if (!mainActivity.ᲇᲀᛴᛸ && compoundButton.isPressed()) {
                    ᛳᲇᲇᛶ r6 = ᛳᲇᲇᛶ.ᲁᛳᛵᲀ(mainActivity);
                    r6.ᲁᛱᲀᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -413300952666112L : -413331017437184L);
                    r6.ᛶᛱᛸᛲ();
                    r6.ᛷᲀᛴᛱ = z ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-413361082208256L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-413412621815808L);
                    r6.ᛶᛱᛸᛲ();
                    r6.ᛸᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-413524290965504L), new ᲀᲀᛳᛴ() { // from class: yyds.ᛶᛸᛸᛱ
                        @Override // yyds.ᲀᲀᛳᛴ
                        public final boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r7) {
                            Object obj2;
                            MainActivity mainActivity2 = mainActivity;
                            List list2 = MainActivity.ᛴᛸᲁᛷ;
                            try {
                                mainActivity2.getPackageManager().setComponentEnabledSetting((ComponentName) mainActivity2.ᲇᛱᲈᛵ.getValue(), z ? 1 : 2, 1);
                                obj2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                            } catch (Throwable th) {
                                obj2 = new ᛴᲇᛴᛶ(th);
                            }
                            Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                            if (th2 != null) {
                                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-413550060769280L);
                                String message = th2.getMessage();
                                if (message == null) {
                                    message = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-413593010442240L);
                                }
                                Toast.makeText(mainActivity2, str.concat(message), 0).show();
                            }
                            return false;
                        }
                    });
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-413537175867392L);
                    ᛶᲇᛶᲈ r0 = new ᛶᲇᛶᲈ((byte) 5);
                    r6.ᛶᛲᲈᲈ = str;
                    r6.ᛶᛷᛷᛶ = r0;
                    r6.ᛶᛱᛸᛲ();
                    r6.ᲀᛵᛵᲁ = new ᲇᛳᲁᛶ(mainActivity);
                    r6.ᛶᛷᛷᛶ(mainActivity);
                    break;
                }
                break;
            case 4:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-84473961517056L);
                ((ᛶᛲᛱᲁ) obj).ᛷᲈᛸᲀ(Boolean.valueOf(z));
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-84529796091904L));
                break;
            case 5:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-397778940858368L);
                ((ᲀᛸᲁᛱ) obj).ᲁᲈᲁᛶ(Boolean.valueOf(z));
                break;
            case 6:
                View view = (View) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329630694772736L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᛴᛸᲈᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[154], Boolean.valueOf(z));
                view.setEnabled(z);
                view.setAlpha(z ? 1.0f : 0.45f);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329686529347584L));
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-102465579520000L);
                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704770318274560L);
                SharedPreferences sharedPreferences = ᛸᛶᛴᛶ.ᲈᛵᲇᛶ((Context) obj);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704804678012928L);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704864807555072L), z);
                editorEdit.apply();
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -102521414094848L : -102555773833216L));
                break;
        }
    }
}
