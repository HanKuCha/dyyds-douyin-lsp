package yyds;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲈᲈᲈ extends ContextWrapper {
    public static Configuration ᛴᛱᛲᛵ;
    public int ᛶᛴᛵᲁ;
    public Configuration ᛸᛲᛵᲁ;
    public LayoutInflater ᲇᛲᛲᛳ;
    public Resources ᲇᛸᛵᛶ;
    public Resources.Theme ᲈᛵᲇᛶ;

    public ᲁᲈᲈᲈ(Context context, int i) {
        super(context);
        this.ᛶᛴᛵᲁ = i;
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resources = this.ᲇᛸᛵᛶ;
        if (resources != null) {
            return resources;
        }
        Configuration configuration = this.ᛸᛲᛵᲁ;
        if (configuration != null) {
            Configuration configuration2 = ᛴᛱᛲᛵ;
            if (configuration2 == null) {
                configuration2 = new Configuration();
                configuration2.fontScale = 0.0f;
                ᛴᛱᛲᛵ = configuration2;
            }
            if (!configuration.equals(configuration2)) {
                Resources resources2 = ᛶᛴᛷ.ᛶᛴᛵᲁ(this, this.ᛸᛲᛵᲁ).getResources();
                this.ᲇᛸᛵᛶ = resources2;
                return resources2;
            }
        }
        Resources resources3 = super.getResources();
        this.ᲇᛸᛵᛶ = resources3;
        return resources3;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        LayoutInflater layoutInflater = this.ᲇᛲᛲᛳ;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        this.ᲇᛲᛲᛳ = layoutInflaterCloneInContext;
        return layoutInflaterCloneInContext;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.ᲈᛵᲇᛶ;
        if (theme != null) {
            return theme;
        }
        if (this.ᛶᛴᛵᲁ == 0) {
            this.ᛶᛴᛵᲁ = 1712259407;
        }
        ᛶᛴᛵᲁ();
        return this.ᲈᛵᲇᛶ;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        if (this.ᛶᛴᛵᲁ != i) {
            this.ᛶᛴᛵᲁ = i;
            ᛶᛴᛵᲁ();
        }
    }

    public final void ᛶᛴᛵᲁ() {
        if (this.ᲈᛵᲇᛶ == null) {
            this.ᲈᛵᲇᛶ = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.ᲈᛵᲇᛶ.setTo(theme);
            }
        }
        this.ᲈᛵᲇᛶ.applyStyle(this.ᛶᛴᛵᲁ, true);
    }
}
