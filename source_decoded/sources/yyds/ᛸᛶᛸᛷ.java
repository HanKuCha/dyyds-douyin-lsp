package yyds;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Switch;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛶᛸᛷ extends ᲈᲇᛱᲀ {
    public final /* synthetic */ byte ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛸᛶᛸᛷ(ᛷᛵᲇᛴ r1, byte b) {
        super(r1);
        this.ᲀᛵᛵᲁ = b;
    }

    @Override // yyds.ᲈᲇᛱᲀ
    public final void ᛸᛳᛱᛷ(ᛱᛴᲀᲁ r11, View view, ᛷᛵᲇᛴ r13) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            case 1:
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛵᲇᛴᲇ(view);
                break;
            case 2:
                ᲁᛱᲇᛸ r14 = (ᲁᛱᲇᛸ) r13;
                LinearLayout linearLayout = r14.ᛶᛲᲁᲀ;
                Switch r12 = r14.ᲁᛱᲇᛳ;
                ᛷᛸᛵᛴ r4 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                ᛲᲈᛴᛵ.ᲈᛵᲇᛶ(linearLayout, r12, new ᛸᲀᲀᲁ(r4, ᛷᛸᛵᛴ.class, "profileMorePanelUid", "getProfileMorePanelUid()Z", 0, (byte) 0));
                ᛲᲈᛴᛵ.ᲈᛵᲇᛶ(r14.ᛸᛳᛱᛷ, r14.ᲀᛵᛵᲁ, new ᛸᲀᲀᲁ(r4, ᛷᛸᛵᛴ.class, "profileMorePanelCommand", "getProfileMorePanelCommand()Z", 0, (byte) 1));
                ᛲᲈᛴᛵ.ᲈᛵᲇᛶ(r14.ᛲᛴᲁᛷ, r14.ᲇᲈᛱᛵ, new ᛸᲀᲀᲁ(r4, ᛷᛸᛵᛴ.class, "profileMorePanelWard", "getProfileMorePanelWard()Z", 0, (byte) 2));
                ᛲᲈᛴᛵ.ᲈᛵᲇᛶ(r14.ᛲᛲᛸᲈ, r14.ᲁᲈᲁᛶ, new ᛸᲀᲀᲁ(r4, ᛷᛸᛵᛴ.class, "profileMorePanelBatchDownload", "getProfileMorePanelBatchDownload()Z", 0, (byte) 3));
                ᛲᲈᛴᛵ.ᲈᛵᲇᛶ(r14.ᛷᲈᛸᲀ, r14.ᲁᲈᛳᛸ, new ᛸᲀᲀᲁ(r4, ᛷᛸᛵᛴ.class, "profileMorePanelScrollToBottom", "getProfileMorePanelScrollToBottom()Z", 0, (byte) 4));
                break;
            default:
                ᛸᛵᛱ r15 = (ᛸᛵᛱ) r13;
                EditText editText = r15.ᛲᛲᛸᲈ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                editText.setText((String) ᛷᛸᛵᛴ.ᛲᲈᛷᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[102]));
                r15.ᲀᛵᛵᲁ.setText(String.valueOf(ᛷᛸᛵᛴ.ᛵᛸᛵᛴ()));
                r15.ᲁᲈᛳᛸ.setText(String.valueOf(ᛷᛸᛵᛴ.ᛷᲀᛴᛱ()));
                r15.ᲁᲈᲁᛶ.setText(String.valueOf(ᛷᛸᛵᛴ.ᲀᲈᛳᲁ()));
                r15.ᛸᛳᛱᛷ.setText(String.valueOf(ᛷᛸᛵᛴ.ᛶᲈᛸ()));
                r15.ᛷᲈᛸᲀ.setText(String.valueOf(ᛷᛸᛵᛴ.ᲁᛱᲀᲈ()));
                break;
        }
    }
}
