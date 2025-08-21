package e5;

import java.nio.charset.Charset;
/* compiled from: Charsets.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f1228a;

    static {
        Charset forName = Charset.forName("UTF-8");
        y4.f.e(forName, "forName(...)");
        f1228a = forName;
        y4.f.e(Charset.forName("UTF-16"), "forName(...)");
        y4.f.e(Charset.forName("UTF-16BE"), "forName(...)");
        y4.f.e(Charset.forName("UTF-16LE"), "forName(...)");
        y4.f.e(Charset.forName("US-ASCII"), "forName(...)");
        y4.f.e(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
