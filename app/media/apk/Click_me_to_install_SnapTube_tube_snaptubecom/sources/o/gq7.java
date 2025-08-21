package o;

import android.net.Uri;
import o.bi4;
/* loaded from: classes.dex */
public final class gq7 implements bi4 {
    @Override // o.bi4
    /* renamed from: c */
    public boolean a(String str) {
        return bi4.a.a(this, str);
    }

    @Override // o.bi4
    /* renamed from: d */
    public Uri b(String str) {
        cr3.f(str, "data");
        Uri parse = Uri.parse(str);
        cr3.e(parse, "parse(this)");
        return parse;
    }
}
