package yyds;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛸᛷᛵ {
    public static boolean ᛶᛴᛵᲁ(DragEvent dragEvent, TextView textView, Activity activity) {
        ᛱᲁᲁᛷ r4;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                r4 = new ᛲᛷᲁᲈ(clipData, 3);
            } else {
                ᛷᛵᛸ r5 = new ᛷᛵᛸ();
                r5.ᲈᛵᲇᛶ = clipData;
                r5.ᲇᛲᛲᛳ = (byte) 3;
                r4 = r5;
            }
            ᛶᛷᛶᛵ.ᲇᛲᛲᛳ(textView, r4.build());
            return true;
        } finally {
            textView.endBatchEdit();
        }
    }

    public static boolean ᲈᛵᲇᛶ(DragEvent dragEvent, View view, Activity activity) {
        ᛱᲁᲁᛷ r4;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            r4 = new ᛲᛷᲁᲈ(clipData, 3);
        } else {
            ᛷᛵᛸ r5 = new ᛷᛵᛸ();
            r5.ᲈᛵᲇᛶ = clipData;
            r5.ᲇᛲᛲᛳ = (byte) 3;
            r4 = r5;
        }
        ᛶᛷᛶᛵ.ᲇᛲᛲᛳ(view, r4.build());
        return true;
    }
}
