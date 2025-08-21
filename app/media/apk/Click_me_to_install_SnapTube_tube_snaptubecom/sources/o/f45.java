package o;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.snaptube.util.ProductionEnv;
import java.util.concurrent.Callable;
/* loaded from: classes3.dex */
public class f45 extends kd8 {
    public Context a;
    public it0 b = null;
    public ClipboardManager c = null;
    public ClipboardManager.OnPrimaryClipChangedListener d = null;

    /* loaded from: classes3.dex */
    public class a implements ClipboardManager.OnPrimaryClipChangedListener {

        /* renamed from: o.f45$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public class C0517a implements w3 {
            public C0517a() {
            }

            @Override // o.w3
            /* renamed from: a */
            public void call(String str) {
                it0 it0Var = f45.this.b;
                if (it0Var != null) {
                    it0Var.a(str);
                }
            }
        }

        /* loaded from: classes3.dex */
        public class b implements w3 {
            public b() {
            }

            @Override // o.w3
            /* renamed from: a */
            public void call(Throwable th) {
                ProductionEnv.errorLog("ClipService", th.toString());
            }
        }

        /* loaded from: classes3.dex */
        public class c implements Callable {
            public c() {
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public String call() {
                return f45.this.c();
            }
        }

        public a() {
        }

        @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
        public void onPrimaryClipChanged() {
            rx.c.K(new c()).x0(pu6.d()).W(yh.c()).s0(new C0517a(), new b());
        }
    }

    public f45(Context context) {
        this.a = context;
    }

    @Override // o.kd8
    public void a() {
        if (this.d != null) {
            e().removePrimaryClipChangedListener(this.d);
            this.d = null;
            this.b = null;
        }
    }

    @Override // o.kd8
    public String c() {
        ClipData clipData;
        try {
            clipData = e().getPrimaryClip();
        } catch (Exception e) {
            ProductionEnv.logException("DeadSystemException", e);
            clipData = null;
        }
        if (clipData != null) {
            ClipData.Item itemAt = clipData.getItemAt(0);
            if (itemAt.getText() != null) {
                return itemAt.getText().toString();
            }
            return "";
        }
        return "";
    }

    @Override // o.kd8
    public void d(it0 it0Var) {
        this.b = it0Var;
        this.d = new a();
        try {
            e().addPrimaryClipChangedListener(this.d);
        } catch (Exception e) {
            ProductionEnv.logException("ClipSecurityException", e);
        }
    }

    public final ClipboardManager e() {
        if (this.c == null) {
            this.c = (ClipboardManager) this.a.getSystemService("clipboard");
        }
        return this.c;
    }
}
