package o;

import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
/* loaded from: classes.dex */
public final class b08 extends fk6 {
    public final Resources b;
    public final WeakReference c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b08(Resources resources, WeakReference weakReference) {
        super(resources);
        cr3.f(resources, "originResource");
        cr3.f(weakReference, "langSwitchRef");
        this.b = resources;
        this.c = weakReference;
    }

    public final Resources b() {
        return this.b;
    }

    @Override // o.fk6, android.content.res.Resources
    public String getQuantityString(int i, int i2) {
        return getQuantityText(i, i2).toString();
    }

    @Override // o.fk6, android.content.res.Resources
    public CharSequence getQuantityText(int i, int i2) {
        String a;
        qb3 qb3Var = (qb3) this.c.get();
        if (qb3Var == null) {
            a = null;
        } else {
            String language = qb3Var.getCurrentLocale().getLanguage();
            cr3.e(language, "it.getCurrentLocale().language");
            a = mz3.a(language, b(), i, i2);
        }
        if (a == null) {
            CharSequence quantityText = this.b.getQuantityText(i, i2);
            cr3.e(quantityText, "originResource.getQuantityText(id, quantity)");
            return quantityText;
        }
        return a;
    }

    @Override // o.fk6, android.content.res.Resources
    public String getString(int i) {
        return getText(i).toString();
    }

    @Override // o.fk6, android.content.res.Resources
    public String[] getStringArray(int i) {
        String[] stringArray = this.b.getStringArray(i);
        cr3.e(stringArray, "originResource.getStringArray(id)");
        return stringArray;
    }

    @Override // o.fk6, android.content.res.Resources
    public CharSequence getText(int i) {
        return mz3.b(this.b, i);
    }

    @Override // o.fk6, android.content.res.Resources
    public CharSequence[] getTextArray(int i) {
        CharSequence[] textArray = this.b.getTextArray(i);
        cr3.e(textArray, "originResource.getTextArray(id)");
        return textArray;
    }

    @Override // o.fk6, android.content.res.Resources
    public String getQuantityString(int i, int i2, Object[] objArr) {
        String format;
        cr3.f(objArr, "formatArgs");
        String obj = getQuantityText(i, i2).toString();
        qb3 qb3Var = (qb3) this.c.get();
        if (qb3Var == null) {
            format = null;
        } else {
            zp7 zp7Var = zp7.a;
            Locale currentLocale = qb3Var.getCurrentLocale();
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            format = String.format(currentLocale, obj, Arrays.copyOf(copyOf, copyOf.length));
            cr3.e(format, "format(locale, format, *args)");
        }
        if (format == null) {
            String quantityString = this.b.getQuantityString(i, i2, objArr);
            cr3.e(quantityString, "originResource.getQuanti…id, quantity, formatArgs)");
            return quantityString;
        }
        return format;
    }

    @Override // o.fk6, android.content.res.Resources
    public String getString(int i, Object[] objArr) {
        String format;
        cr3.f(objArr, "formatArgs");
        String obj = getText(i).toString();
        qb3 qb3Var = (qb3) this.c.get();
        if (qb3Var == null) {
            format = null;
        } else {
            zp7 zp7Var = zp7.a;
            Locale currentLocale = qb3Var.getCurrentLocale();
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            format = String.format(currentLocale, obj, Arrays.copyOf(copyOf, copyOf.length));
            cr3.e(format, "format(locale, format, *args)");
        }
        if (format == null) {
            String string = this.b.getString(i, objArr);
            cr3.e(string, "originResource.getString(id, formatArgs)");
            return string;
        }
        return format;
    }

    @Override // o.fk6, android.content.res.Resources
    public CharSequence getText(int i, CharSequence charSequence) {
        return mz3.c(this.b, i, charSequence);
    }
}
