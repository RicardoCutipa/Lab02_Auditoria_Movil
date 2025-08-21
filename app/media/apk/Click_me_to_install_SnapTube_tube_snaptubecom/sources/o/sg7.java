package o;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.ThreadPool;
import net.pubnative.URLDriller;
/* loaded from: classes3.dex */
public class sg7 extends URLDriller {
    public String a;
    public String b;
    public boolean c;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            sg7.this.invokeStart(this.a);
            sg7.this.doDrill(this.a);
        }
    }

    public sg7() {
        this.a = sg7.class.getSimpleName();
        this.b = null;
        this.c = false;
    }

    public final String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Uri.parse(str).getHost();
        } catch (Exception e) {
            String str2 = this.a;
            ProductionEnv.d(str2, "getUrlHost failed: " + e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
        invokeFinish(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
        return;
     */
    @Override // net.pubnative.URLDriller
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void doDrill(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.sg7.doDrill(java.lang.String):void");
    }

    @Override // net.pubnative.URLDriller
    public void drill(String str) {
        this.mHandler = new Handler(Looper.getMainLooper());
        if (TextUtils.isEmpty(str)) {
            invokeFail(str, new IllegalArgumentException("URLDrill error: url is null or empty"));
        } else {
            ThreadPool.a(new a(str));
        }
    }

    public sg7(boolean z) {
        this.a = sg7.class.getSimpleName();
        this.b = null;
        this.c = z;
    }
}
