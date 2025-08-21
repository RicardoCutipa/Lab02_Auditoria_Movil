package o;

import java.io.File;
import java.io.IOException;
import retrofit2.Converter;
/* loaded from: classes4.dex */
public final class th2 implements Converter {
    public static final a a = new a(null);
    public static final fp4 b = fp4.e.b("application/binary");

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // retrofit2.Converter
    /* renamed from: a */
    public fi6 convert(Object obj) {
        File file;
        if (obj instanceof String) {
            cr3.d(obj, "null cannot be cast to non-null type kotlin.String");
            file = new File((String) obj);
        } else if (obj instanceof File) {
            file = (File) obj;
        } else {
            throw new IOException("Can not convert file");
        }
        return fi6.Companion.c(b, file);
    }
}
