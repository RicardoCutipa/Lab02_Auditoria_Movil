package o;

import android.os.LocaleList;
import java.util.Locale;
/* loaded from: classes.dex */
public final class i84 implements b84 {
    public final LocaleList a;

    public i84(Object obj) {
        this.a = h84.a(obj);
    }

    @Override // o.b84
    public String a() {
        String languageTags;
        languageTags = this.a.toLanguageTags();
        return languageTags;
    }

    @Override // o.b84
    public Object b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        boolean equals;
        equals = this.a.equals(((b84) obj).b());
        return equals;
    }

    @Override // o.b84
    public Locale get(int i) {
        Locale locale;
        locale = this.a.get(i);
        return locale;
    }

    public int hashCode() {
        int hashCode;
        hashCode = this.a.hashCode();
        return hashCode;
    }

    @Override // o.b84
    public boolean isEmpty() {
        boolean isEmpty;
        isEmpty = this.a.isEmpty();
        return isEmpty;
    }

    @Override // o.b84
    public int size() {
        int size;
        size = this.a.size();
        return size;
    }

    public String toString() {
        String localeList;
        localeList = this.a.toString();
        return localeList;
    }
}
