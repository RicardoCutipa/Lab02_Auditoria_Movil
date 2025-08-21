package o;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import com.mbridge.msdk.MBridgeConstans;
/* loaded from: classes4.dex */
public final class un4 implements MediaScannerConnection.MediaScannerConnectionClient {
    public static final a d = new a(null);
    public final String a;
    public final tu2 b;
    public final MediaScannerConnection c;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Context context, String str, tu2 tu2Var) {
            cr3.f(context, "context");
            cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            cr3.f(tu2Var, "block");
            new un4(context, str, tu2Var, null).b();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ un4(Context context, String str, tu2 tu2Var, nf1 nf1Var) {
        this(context, str, tu2Var);
    }

    public static final void c(Context context, String str, tu2 tu2Var) {
        d.a(context, str, tu2Var);
    }

    public final void b() {
        this.c.connect();
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        this.c.scanFile(this.a, null);
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String str, Uri uri) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        cr3.f(uri, "uri");
        this.c.disconnect();
        this.b.invoke();
    }

    public un4(Context context, String str, tu2 tu2Var) {
        this.a = str;
        this.b = tu2Var;
        this.c = new MediaScannerConnection(context, this);
    }
}
