package o;

import android.webkit.WebResourceResponse;
import com.snaptube.util.ProductionEnv;
import java.io.ByteArrayInputStream;
import java.net.URISyntaxException;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes4.dex */
public abstract class k0 implements n7 {
    public final Set a = new HashSet();

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Boolean bool) {
            k0.this.c();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    public k0() {
        rx.c.O(Boolean.TRUE).x0(pu6.d()).W(pu6.d()).s0(new a(), new b());
    }

    public static WebResourceResponse b() {
        return new WebResourceResponse("text/plain", "utf-8", new ByteArrayInputStream("".getBytes()));
    }

    @Override // o.n7
    public boolean a(String str) {
        d();
        try {
            return this.a.contains(aj8.a(str).toLowerCase(aj8.a));
        } catch (URISyntaxException unused) {
            return false;
        }
    }

    public abstract void c();

    public void d() {
    }
}
