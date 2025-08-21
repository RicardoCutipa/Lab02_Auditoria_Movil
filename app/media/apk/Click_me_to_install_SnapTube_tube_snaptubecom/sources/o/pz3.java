package o;

import java.util.Locale;
/* loaded from: classes4.dex */
public final class pz3 implements rb3 {
    @Override // o.rb3
    public Locale f() {
        Locale b = rz3.b(rz3.a());
        cr3.e(b, "getLocaleByLanguage(LanguageUtil.getLanguage())");
        return b;
    }

    @Override // o.hc3
    public String getName() {
        return "ILanguageProvider";
    }
}
