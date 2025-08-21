package o;

import android.content.res.Resources;
/* loaded from: classes2.dex */
public final class mz3 {
    public static final mz3 a = new mz3();

    public static final String a(String str, Resources resources, int i, int i2) {
        cr3.f(str, "language");
        cr3.f(resources, "originResource");
        try {
            String resourceEntryName = resources.getResourceEntryName(i);
            String c = uy5.a.c(str, i2);
            String str2 = (String) hz3.a.b().get(resourceEntryName + '_' + ((Object) c));
            if (str2 == null) {
                String quantityString = resources.getQuantityString(i, i2);
                cr3.e(quantityString, "originResource.getQuantityString(id, quantity)");
                return quantityString;
            }
            return str2;
        } catch (Exception unused) {
            String quantityString2 = resources.getQuantityString(i, i2);
            cr3.e(quantityString2, "{\n      originResource.g…tring(id, quantity)\n    }");
            return quantityString2;
        }
    }

    public static final String b(Resources resources, int i) {
        cr3.f(resources, "originResource");
        try {
            String str = (String) hz3.a.b().get(resources.getResourceEntryName(i));
            if (str == null) {
                String string = resources.getString(i);
                cr3.e(string, "originResource.getString(id)");
                return string;
            }
            return str;
        } catch (Exception unused) {
            String string2 = resources.getString(i);
            cr3.e(string2, "{\n      originResource.getString(id)\n    }");
            return string2;
        }
    }

    public static final String c(Resources resources, int i, CharSequence charSequence) {
        cr3.f(resources, "originResource");
        try {
            String str = (String) hz3.a.b().get(resources.getResourceEntryName(i));
            if (str == null) {
                String string = resources.getString(i);
                cr3.e(string, "originResource.getString(id)");
                return string;
            }
            return str;
        } catch (Exception unused) {
            String string2 = resources.getString(i, charSequence);
            cr3.e(string2, "{\n      originResource.getString(id, def)\n    }");
            return string2;
        }
    }
}
