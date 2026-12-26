package yyds;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.WeakHashMap;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛸᛷᲁᛲ {
    private static final String LOG_TAG = "AppCompatViewInflater";
    private final Object[] mConstructorArgs = new Object[2];
    private static final Class<?>[] sConstructorSignature = {Context.class, AttributeSet.class};
    private static final int[] sOnClickAttrs = {R.attr.onClick};
    private static final int[] sAccessibilityHeading = {R.attr.accessibilityHeading};
    private static final int[] sAccessibilityPaneTitle = {R.attr.accessibilityPaneTitle};
    private static final int[] sScreenReaderFocusable = {R.attr.screenReaderFocusable};
    private static final String[] sClassPrefixList = {"android.widget.", "android.view.", "android.webkit."};
    private static final ᛶᲀᲈᛳ sConstructorMap = new ᛶᲀᲈᛳ(0);

    public ᛶᲁᛵᛳ createAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        return new ᛶᲁᛵᛳ(context, attributeSet);
    }

    public ᛴᲁᛳᛴ createButton(Context context, AttributeSet attributeSet) {
        return new ᛴᲁᛳᛴ(context, attributeSet, 1711538286);
    }

    public ᛵᛲᛱᛸ createCheckBox(Context context, AttributeSet attributeSet) {
        return new ᛵᛲᛱᛸ(context, attributeSet);
    }

    public ᛶᛱᲁᛸ createCheckedTextView(Context context, AttributeSet attributeSet) {
        return new ᛶᛱᲁᛸ(context, attributeSet);
    }

    public ᲇᛶᛵᛴ createEditText(Context context, AttributeSet attributeSet) {
        return new ᲇᛶᛵᛴ(context, attributeSet);
    }

    public ᲀᛱᛷᛵ createImageButton(Context context, AttributeSet attributeSet) {
        return new ᲀᛱᛷᛵ(context, attributeSet, 1711538557);
    }

    public ᛲᲀᛸᲇ createImageView(Context context, AttributeSet attributeSet) {
        return new ᛲᲀᛸᲇ(context, attributeSet, 0);
    }

    public ᛴᛲᛵᲇ createMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        return new ᛴᛲᛵᲇ(context, attributeSet);
    }

    public ᲈᛳ createRadioButton(Context context, AttributeSet attributeSet) {
        return new ᲈᛳ(context, attributeSet);
    }

    public ᛳᛷᲈᛲ createRatingBar(Context context, AttributeSet attributeSet) {
        return new ᛳᛷᲈᛲ(context, attributeSet);
    }

    public ᲁᛴᲈᛶ createSeekBar(Context context, AttributeSet attributeSet) {
        return new ᲁᛴᲈᛶ(context, attributeSet);
    }

    public ᛱᛵᲈᛵ createSpinner(Context context, AttributeSet attributeSet) {
        return new ᛱᛵᲈᛵ(context, attributeSet);
    }

    public ᛴᛷᛲᛲ createTextView(Context context, AttributeSet attributeSet) {
        return new ᛴᛷᛲᛲ(context, attributeSet);
    }

    public ᛴᛷᛶᛲ createToggleButton(Context context, AttributeSet attributeSet) {
        return new ᛴᛷᛶᛲ(context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View createView(View view, String str, Context context, AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        View viewCreateRatingBar;
        Context context2 = (!z || view == null) ? context : view.getContext();
        if (z2 || z3) {
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, ᛵᛸᛸᛵ.ᲇᲈᛷᲈ, 0, 0);
            int resourceId = z2 ? typedArrayObtainStyledAttributes.getResourceId(0, 0) : 0;
            if (z3 && resourceId == 0 && (resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0)) != 0) {
                Log.i(LOG_TAG, "app:theme is now deprecated. Please move to using android:theme instead.");
            }
            typedArrayObtainStyledAttributes.recycle();
            if (resourceId != 0 && (!(context2 instanceof ᲁᲈᲈᲈ) || ((ᲁᲈᲈᲈ) context2).ᛶᛴᛵᲁ != resourceId)) {
                context2 = new ᲁᲈᲈᲈ(context2, resourceId);
            }
        }
        if (z4) {
            ᛴᛳᲁᲈ.ᛶᛴᛵᲁ(context2);
        }
        str.getClass();
        switch (str) {
            case "RatingBar":
                viewCreateRatingBar = createRatingBar(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            case "CheckedTextView":
                viewCreateRatingBar = createCheckedTextView(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            case "MultiAutoCompleteTextView":
                viewCreateRatingBar = createMultiAutoCompleteTextView(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            case "TextView":
                viewCreateRatingBar = createTextView(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            case "ImageButton":
                viewCreateRatingBar = createImageButton(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            case "SeekBar":
                viewCreateRatingBar = createSeekBar(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            case "Spinner":
                viewCreateRatingBar = createSpinner(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            case "RadioButton":
                viewCreateRatingBar = createRadioButton(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            case "ToggleButton":
                viewCreateRatingBar = createToggleButton(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            case "ImageView":
                viewCreateRatingBar = createImageView(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            case "AutoCompleteTextView":
                viewCreateRatingBar = createAutoCompleteTextView(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            case "CheckBox":
                viewCreateRatingBar = createCheckBox(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            case "EditText":
                viewCreateRatingBar = createEditText(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            case "Button":
                viewCreateRatingBar = createButton(context2, attributeSet);
                ᲈᛵᲇᛶ(viewCreateRatingBar, str);
                break;
            default:
                viewCreateRatingBar = createView(context2, str, attributeSet);
                break;
        }
        if (viewCreateRatingBar == null && context != context2) {
            viewCreateRatingBar = null;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, Name.LABEL);
            }
            try {
                Object[] objArr = this.mConstructorArgs;
                objArr[0] = context2;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i = 0;
                    while (true) {
                        String[] strArr = sClassPrefixList;
                        if (i < strArr.length) {
                            View view2 = ᛶᛴᛵᲁ(context2, str, strArr[i]);
                            if (view2 != null) {
                                Object[] objArr2 = this.mConstructorArgs;
                                objArr2[0] = null;
                                objArr2[1] = null;
                                viewCreateRatingBar = view2;
                                this = objArr2;
                            } else {
                                i++;
                            }
                        } else {
                            Object[] objArr3 = this.mConstructorArgs;
                            objArr3[0] = null;
                            objArr3[1] = null;
                            this = objArr3;
                        }
                    }
                } else {
                    View view3 = ᛶᛴᛵᲁ(context2, str, null);
                    Object[] objArr4 = this.mConstructorArgs;
                    objArr4[0] = null;
                    objArr4[1] = null;
                    viewCreateRatingBar = view3;
                    this = objArr4;
                }
            } catch (Exception unused) {
                Object[] objArr5 = this.mConstructorArgs;
                objArr5[0] = viewCreateRatingBar;
                objArr5[1] = viewCreateRatingBar;
            } catch (Throwable th) {
                Object[] objArr6 = this.mConstructorArgs;
                objArr6[0] = viewCreateRatingBar;
                objArr6[1] = viewCreateRatingBar;
                throw th;
            }
        }
        if (viewCreateRatingBar != null) {
            Context context3 = viewCreateRatingBar.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                if (viewCreateRatingBar.hasOnClickListeners()) {
                    TypedArray typedArrayObtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, sOnClickAttrs);
                    String string = typedArrayObtainStyledAttributes2.getString(0);
                    if (string != null) {
                        viewCreateRatingBar.setOnClickListener(new ᲈᛵᛳᛷ(viewCreateRatingBar, string));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
        }
        return viewCreateRatingBar;
    }

    public final View ᛶᛴᛵᲁ(Context context, String str, String str2) {
        String strConcat;
        ᛶᲀᲈᛳ r0 = sConstructorMap;
        Constructor constructor = (Constructor) r0.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(sConstructorSignature);
            r0.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.mConstructorArgs);
    }

    public final void ᲈᛵᲇᛶ(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    public View createView(Context context, String str, AttributeSet attributeSet) {
        return null;
    }
}
