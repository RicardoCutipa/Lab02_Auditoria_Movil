package o;

import java.io.InputStream;
/* loaded from: classes3.dex */
public final class bc {
    public final boolean a;
    public final String b;
    public final InputStream c;

    public bc(boolean z, String str, InputStream inputStream) {
        cr3.f(str, "contentType");
        cr3.f(inputStream, "inputStream");
        this.a = z;
        this.b = str;
        this.c = inputStream;
    }

    public final String a() {
        return this.b;
    }

    public final InputStream b() {
        return this.c;
    }
}
