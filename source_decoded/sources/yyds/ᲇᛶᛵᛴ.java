package yyds;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛶᛵᛴ extends EditText implements ᲇᛳᲇᛲ {
    public final ᛴᛴᛵᛳ ᛲᛲᛸᲈ;
    public final ᛲᲁᛴᲁ ᛴᛱᛲᛵ;
    public final ᛸᛴᲇ ᛸᛳᛱᛷ;
    public ᲈᲁᛶᲀ ᲀᛵᛵᲁ;
    public final ᲁᛷᲇᲁ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᛶᛵᛴ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 1711538449);
        ᛴᛳᲁᲈ.ᛶᛴᛵᲁ(context);
        ᛱᛶᲇᲇ.ᛶᛴᛵᲁ(getContext(), this);
        ᛲᲁᛴᲁ r5 = new ᛲᲁᛴᲁ(this);
        this.ᛴᛱᛲᛵ = r5;
        r5.ᛷᲈᛸᲀ(attributeSet, 1711538449);
        ᛴᛴᛵᛳ r6 = new ᛴᛴᛵᛳ(this);
        this.ᛲᛲᛸᲈ = r6;
        r6.ᛴᛱᛲᛵ(attributeSet, 1711538449);
        r6.ᲈᛵᲇᛶ();
        this.ᲁᲈᲁᛶ = new ᲁᛷᲇᲁ();
        ᛸᛴᲇ r7 = new ᛸᛴᲇ(this, (byte) 5);
        this.ᛸᛳᛱᛷ = r7;
        r7.ᲇᲀᛴᛸ(attributeSet, 1711538449);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = isFocusable();
        boolean zIsClickable = isClickable();
        boolean zIsLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener keyListener2 = r7.ᲇᲈᛷᲈ(keyListener);
        if (keyListener2 != keyListener) {
            super.setKeyListener(keyListener2);
            setRawInputType(inputType);
            setFocusable(zIsFocusable);
            setClickable(zIsClickable);
            setLongClickable(zIsLongClickable);
        }
    }

    private ᲈᲁᛶᲀ getSuperCaller() {
        ᲈᲁᛶᲀ r0 = this.ᲀᛵᛵᲁ;
        if (r0 != null) {
            return r0;
        }
        ᲈᲁᛶᲀ r1 = new ᲈᲁᛶᲀ(this);
        this.ᲀᛵᛵᲁ = r1;
        return r1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ();
        }
        ᛴᛴᛵᛳ r1 = this.ᛲᛲᛸᲈ;
        if (r1 != null) {
            r1.ᲈᛵᲇᛶ();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public ColorStateList getSupportBackgroundTintList() {
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            return r0.ᲁᲈᲁᛶ();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            return r0.ᛸᛳᛱᛷ();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.ᛲᛲᛸᲈ.ᛸᛲᛵᲁ();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.ᛲᛲᛸᲈ.ᲇᛸᛵᛶ();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return super.getTextClassifier();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArr;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.ᛲᛲᛸᲈ.getClass();
        ᛳᛴᛱᛸ.ᛶᛱᛳᛸ(editorInfo, inputConnectionOnCreateInputConnection, this);
        if (inputConnectionOnCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (strArr = ᛶᛷᛶᛵ.ᲈᛵᲇᛶ(this)) != null) {
            editorInfo.contentMimeTypes = strArr;
            inputConnectionOnCreateInputConnection = new ᲈᛷᛵᛴ(inputConnectionOnCreateInputConnection, new ᛵᛱᛵ(this, (byte) 6));
        }
        return this.ᛸᛳᛱᛷ.ᲇᛵᲀᛷ(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean z = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && ᛶᛷᛶᛵ.ᲈᛵᲇᛶ(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z = ᲈᛸᛷᛵ.ᛶᛴᛵᲁ(dragEvent, this, activity);
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        ᛱᲁᲁᛷ r0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || ᛶᛷᛶᛵ.ᲈᛵᲇᛶ(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                r0 = new ᛲᛷᲁᲈ(primaryClip, 1);
            } else {
                ᛷᛵᛸ r1 = new ᛷᛵᛸ();
                r1.ᲈᛵᲇᛶ = primaryClip;
                r1.ᲇᛲᛲᛳ = (byte) 1;
                r0 = r1;
            }
            r0.ᲇᛸᛵᛶ(i == 16908322 ? 0 : 1);
            ᛶᛷᛶᛵ.ᲇᛲᛲᛳ(this, r0.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᛶᛲᲁᲀ();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᲁᛱᲇᛳ(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.ᛸᛳᛱᛷ.ᛴᛸᲁᛷ(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.ᛸᛳᛱᛷ.ᲇᲈᛷᲈ(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᲈᛶᛱᛳ(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᛵᲇᛴᲇ(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
        r0.ᲁᲈᲁᛶ(colorStateList);
        r0.ᲈᛵᲇᛶ();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
        r0.ᛸᛳᛱᛷ(mode);
        r0.ᲈᛵᲇᛶ();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᛲᛲᛸᲈ(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        super.setTextClassifier(textClassifier);
    }

    @Override // yyds.ᲇᛳᲇᛲ
    public final ᛶᲀᛵᲈ ᛶᛴᛵᲁ(ᛶᲀᛵᲈ r2) {
        this.ᲁᲈᲁᛶ.getClass();
        return ᲁᛷᲇᲁ.ᛶᛴᛵᲁ(this, r2);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return super.getText();
    }
}
