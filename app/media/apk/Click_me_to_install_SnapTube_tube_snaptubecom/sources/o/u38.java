package o;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class u38 extends ContextWrapper {
    public static final Object c = new Object();
    public static ArrayList d;
    public final Resources a;
    public final Resources.Theme b;

    public u38(Context context) {
        super(context);
        if (hl8.d()) {
            hl8 hl8Var = new hl8(this, context.getResources());
            this.a = hl8Var;
            Resources.Theme newTheme = hl8Var.newTheme();
            this.b = newTheme;
            newTheme.setTo(context.getTheme());
            return;
        }
        this.a = new w38(this, context.getResources());
        this.b = null;
    }

    public static boolean a(Context context) {
        if (!(context instanceof u38) && !(context.getResources() instanceof w38) && !(context.getResources() instanceof hl8)) {
            return hl8.d();
        }
        return false;
    }

    public static Context b(Context context) {
        u38 u38Var;
        if (a(context)) {
            synchronized (c) {
                try {
                    ArrayList arrayList = d;
                    if (arrayList == null) {
                        d = new ArrayList();
                    } else {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            WeakReference weakReference = (WeakReference) d.get(size);
                            if (weakReference == null || weakReference.get() == null) {
                                d.remove(size);
                            }
                        }
                        for (int size2 = d.size() - 1; size2 >= 0; size2--) {
                            WeakReference weakReference2 = (WeakReference) d.get(size2);
                            if (weakReference2 != null) {
                                u38Var = (u38) weakReference2.get();
                            } else {
                                u38Var = null;
                            }
                            if (u38Var != null && u38Var.getBaseContext() == context) {
                                return u38Var;
                            }
                        }
                    }
                    u38 u38Var2 = new u38(context);
                    d.add(new WeakReference(u38Var2));
                    return u38Var2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return context;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.b;
        if (theme == null) {
            return super.getTheme();
        }
        return theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.b;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }
}
