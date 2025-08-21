package o;

import android.text.Editable;
/* loaded from: classes.dex */
public final class w12 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile Editable.Factory b;
    public static Class c;

    public w12() {
        try {
            c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, w12.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (b == null) {
            synchronized (a) {
                try {
                    if (b == null) {
                        b = new w12();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        if (cls != null) {
            return hi7.c(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
