package o;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.material.R$id;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.snaptube.ui.library.R$color;
import com.wandoujia.base.R$string;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes2.dex */
public class re7 {
    public static final Handler a = new Handler(Looper.getMainLooper());

    /* loaded from: classes2.dex */
    public class a extends BaseTransientBottomBar.BaseCallback {
        public final /* synthetic */ AtomicBoolean a;
        public final /* synthetic */ Runnable b;

        public a(AtomicBoolean atomicBoolean, Runnable runnable) {
            this.a = atomicBoolean;
            this.b = runnable;
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
        /* renamed from: c */
        public void a(Snackbar snackbar, int i) {
            Runnable runnable;
            super.a(snackbar, i);
            if (this.a.get() && (runnable = this.b) != null) {
                runnable.run();
            }
        }
    }

    public static /* synthetic */ void b(AtomicBoolean atomicBoolean, Runnable runnable, View view) {
        atomicBoolean.set(false);
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void c(View view, String str, Runnable runnable, Runnable runnable2, final Runnable runnable3) {
        if (view == null) {
            return;
        }
        try {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            Snackbar d0 = Snackbar.d0(view, str, AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
            d0.l0(ContextCompat.getColor(jb1.i(), R$color.content_main));
            d0.i0(ContextCompat.getColor(jb1.i(), R$color.bg));
            d0.s(new a(atomicBoolean, runnable2));
            ((TextView) d0.G().findViewById(R$id.snackbar_action)).setTextColor(ContextCompat.getColor(view.getContext(), com.dayuwuxian.clean.R$color.clean_accent_color));
            d0.f0(R$string.undo, new View.OnClickListener() { // from class: o.qe7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    re7.b(atomicBoolean, runnable3, view2);
                }
            }).S();
            if (runnable != null) {
                runnable.run();
            }
        } catch (NullPointerException | UnsupportedOperationException e) {
            e.printStackTrace();
        }
    }
}
