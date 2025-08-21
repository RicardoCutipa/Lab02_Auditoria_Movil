package o;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.material.snackbar.Snackbar;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.reyclerbin.DeleteHelper;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.view.EventSimpleMaterialDesignDialog;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import o.sq5;
/* loaded from: classes3.dex */
public class ak1 implements u3 {
    public static final a f = new a(null);
    public int a;
    public final Context b;
    public final long c;
    public final String d;
    public String e;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b extends Snackbar.b {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ ak1 b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;

        public b(boolean[] zArr, ak1 ak1Var, String str, String str2) {
            this.a = zArr;
            this.b = ak1Var;
            this.c = str;
            this.d = str2;
        }

        @Override // com.google.android.material.snackbar.Snackbar.b, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
        /* renamed from: c */
        public void a(Snackbar snackbar, int i) {
            cr3.f(snackbar, "transientBottomBar");
            if (!this.a[0]) {
                this.b.k(this.c);
                if (TextUtils.equals(this.d, "vault_image")) {
                    RxBus.d().g(1061, this.c);
                    return;
                }
                return;
            }
            this.b.o(this.c);
            RxBus.d().i(new RxBus.d(9, (Object) Long.MAX_VALUE));
        }
    }

    /* loaded from: classes3.dex */
    public static final class c implements sq5.b {
        public c() {
        }

        @Override // o.sq5.b
        public void a(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            RxBus.d().i(new RxBus.d(1153, ak1.this.d));
            if (TextUtils.equals(ak1.this.e, "vault_image")) {
                RxBus.d().g(1061, ak1.this.d);
            }
            ak1 ak1Var = ak1.this;
            ak1Var.k(ak1Var.d);
        }

        @Override // o.sq5.b
        public void b(View view, sq5 sq5Var) {
            sq5.b.a.b(this, view, sq5Var);
        }

        @Override // o.sq5.b
        public void c(sq5 sq5Var) {
            sq5.b.a.a(this, sq5Var);
        }
    }

    public ak1(Context context, long j, String str) {
        cr3.f(context, "context");
        cr3.f(str, "filePath");
        this.b = context;
        this.c = j;
        this.d = str;
        this.a = 2;
    }

    public static final void j(boolean[] zArr, String str, View view) {
        cr3.f(zArr, "$undo");
        cr3.f(str, "$filePath");
        zArr[0] = true;
        RxBus.d().g(1061, str);
    }

    public static final void l(String str, float f2, ak1 ak1Var, boolean z) {
        String str2;
        cr3.f(str, "$filePath");
        cr3.f(ak1Var, "this$0");
        if (!z) {
            String string = GlobalConfig.getAppContext().getString(R.string.tip_delete_file_fail);
            cr3.e(string, "getAppContext().getStrin…ing.tip_delete_file_fail)");
            q48.m(GlobalConfig.getAppContext(), string);
        } else {
            RxBus.d().g(1061, str);
        }
        int L = di2.L(str);
        String str3 = "video";
        if (L != 1 && L != 2) {
            str3 = L != 3 ? "unknown" : MimeTypes.BASE_TYPE_AUDIO;
        }
        if (z) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        ir0.y(str3, str, str2, f2, SnaptubeNativeAdModel.NETWORK_NAME);
        ak1Var.o(str);
    }

    public static final void m(ak1 ak1Var, DialogInterface dialogInterface, int i) {
        cr3.f(ak1Var, "this$0");
        ak1Var.i(ak1Var.d, ak1Var.e);
    }

    @Override // o.u3
    public void execute() {
        String str = this.e;
        cr3.c(str);
        dp4.d(str);
        int i = this.a;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    sq5.a.f654o.a(this.b).u(ContextCompat.getDrawable(this.b, R.drawable.pic_failed)).F(this.b.getString(R.string.delete_dialog_title)).D(this.b.getString(R.string.delete_dialog_subtitle)).B(this.b.getString(R.string.delete)).x(this.b.getString(R.string.cancel)).e(new c()).b().show();
                    return;
                }
                return;
            }
            new dk1(this.b, this.d).show();
            return;
        }
        new EventSimpleMaterialDesignDialog.a(this.b).q(Config.Y3(this.b)).n(this.b.getResources().getQuantityString(R.plurals.delete_item, 1, 1)).f(R.string.myfiles_delete_confirm).k(R.string.delete, new DialogInterface.OnClickListener() { // from class: o.wj1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ak1.m(ak1.this, dialogInterface, i2);
            }
        }).h(R.string.cancel, new DialogInterface.OnClickListener() { // from class: o.xj1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ak1.n(dialogInterface, i2);
            }
        }).p();
    }

    public final void i(final String str, String str2) {
        if (!no5.c()) {
            q48.l(GlobalConfig.getAppContext(), R.string.tip_delete_file_fail);
            return;
        }
        RxBus.d().i(new RxBus.d(1153, str));
        DeleteHelper.a.c().add(str);
        final boolean[] zArr = {false};
        ve7.e(GlobalConfig.getAppContext(), GlobalConfig.getAppContext().getString(R.string.delete_item_success), AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS).c(R.string.undo, new View.OnClickListener() { // from class: o.yj1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ak1.j(zArr, str, view);
            }
        }).a(new b(zArr, this, str, str2)).f();
    }

    public final void k(final String str) {
        final float H = (((float) di2.H(str)) * 1.0f) / ((float) ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
        pm4.e(str, false, new w3() { // from class: o.zj1
            @Override // o.w3
            public final void call(Object obj) {
                ak1.l(str, H, this, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void o(String str) {
        DeleteHelper.a.c().remove(str);
    }

    public ak1(Context context, long j, String str, int i, String str2) {
        cr3.f(context, "context");
        cr3.f(str, "filePath");
        this.b = context;
        this.c = j;
        this.d = str;
        this.a = i;
        this.e = str2;
    }

    public static final void n(DialogInterface dialogInterface, int i) {
    }
}
