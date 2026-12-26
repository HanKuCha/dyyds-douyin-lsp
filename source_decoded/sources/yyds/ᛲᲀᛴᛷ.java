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
/* JADX INFO: loaded from: classes_strings_decoded.dex */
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
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᲈᛳᛴᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[92], Boolean.valueOf(z));
                ((ᛷᲇᛷᛴ) obj).ᛶᛵ.setVisibility(z ? 0 : 8);
                break;
            case 2:
                EditText editText = ((ᲁᲀᛵᲇ) obj).ᲁᛱᲇᛳ;
                editText.setEnabled(z);
                if (z) {
                    Editable text = editText.getText();
                    if (text == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(text)) {
                        editText.setText(new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date()));
                    }
                }
                break;
            case 3:
                final MainActivity mainActivity = (MainActivity) obj;
                List list = MainActivity.ᛴᛸᲁᛷ;
                if (!mainActivity.ᲇᲀᛴᛸ && compoundButton.isPressed()) {
                    ᛳᲇᲇᛶ r6 = ᛳᲇᲇᛶ.ᲁᛳᛵᲀ(mainActivity);
                    r6.ᲁᛱᲀᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -413300952666112L : -413331017437184L);
                    r6.ᛶᛱᛸᛲ();
                    r6.ᛷᲀᛴᛱ = z ? "确定要显示桌面图标吗？" : "隐藏后仍可从框架模块页进入，确定要隐藏桌面图标吗？";
                    r6.ᛶᛱᛸᛲ();
                    r6.ᛸᛲᲁᲀ("确定", new ᲀᲀᛳᛴ() { // from class: yyds.ᛶᛸᛸᛱ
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
                                String message = th2.getMessage();
                                if (message == null) {
                                    message = "未知错误";
                                }
                                Toast.makeText(mainActivity2, "切换桌面图标失败：".concat(message), 0).show();
                            }
                            return false;
                        }
                    });
                    ᛶᲇᛶᲈ r0 = new ᛶᲇᛶᲈ((byte) 5);
                    r6.ᛶᛲᲈᲈ = "取消";
                    r6.ᛶᛷᛷᛶ = r0;
                    r6.ᛶᛱᛸᛲ();
                    r6.ᲀᛵᛵᲁ = new ᲇᛳᲁᛶ(mainActivity);
                    r6.ᛶᛷᛷᛶ(mainActivity);
                    break;
                }
                break;
            case 4:
                ((ᛶᛲᛱᲁ) obj).ᛷᲈᛸᲀ(Boolean.valueOf(z));
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存成功");
                break;
            case 5:
                ((ᲀᛸᲁᛱ) obj).ᲁᲈᲁᛶ(Boolean.valueOf(z));
                break;
            case 6:
                View view = (View) obj;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᛴᛸᲈᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[154], Boolean.valueOf(z));
                view.setEnabled(z);
                view.setAlpha(z ? 1.0f : 0.45f);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存成功");
                break;
            default:
                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                SharedPreferences.Editor editorEdit = ᛸᛶᛴᛶ.ᲈᛵᲇᛶ((Context) obj).edit();
                editorEdit.putBoolean("auto_backup", z);
                editorEdit.apply();
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -102521414094848L : -102555773833216L));
                break;
        }
    }
}
