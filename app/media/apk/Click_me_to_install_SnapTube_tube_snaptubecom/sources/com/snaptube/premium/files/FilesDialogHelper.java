package com.snaptube.premium.files;

import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.player_guide.f;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.controller.BaseSpaceTipDialogHelper;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.files.FilesDialogHelper;
import com.snaptube.util.ProductionEnv;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.it3;
import o.j24;
import o.k24;
import o.lf5;
import o.nf1;
import o.nn1;
import o.pd1;
import o.vp1;
import o.vu2;
import o.zd0;
@Metadata(d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0001?\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001DB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u0011J\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u0011J\u000f\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u000f\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u0019J\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010\u0011J\u000f\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010\u0011J\u000f\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\u0011J\u0017\u0010+\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b+\u0010\u000fJ\u0019\u0010,\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b,\u0010\u000fJ!\u0010-\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b-\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u00107R\u0018\u0010:\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u0002060;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/snaptube/premium/files/FilesDialogHelper;", "Lcom/snaptube/premium/controller/BaseSpaceTipDialogHelper;", "Lo/lf5;", "Lcom/snaptube/premium/files/FilesFragment;", "filesFragment", "<init>", "(Lcom/snaptube/premium/files/FilesFragment;)V", "", "junkSize", "", "positionSource", "Lo/dd8;", "q0", "(JLjava/lang/String;)V", "u0", "(Ljava/lang/String;)V", "y0", "()V", "s0", "", "finishCount", "w0", "(I)I", "", "n0", "()Z", "A0", "C0", "o0", "z0", "m0", "k0", "B0", "(I)V", "p0", "(I)Z", "Landroidx/fragment/app/Fragment;", "fragment", "l0", "(Landroidx/fragment/app/Fragment;)Z", "E", "a0", "I", "x0", "C", "i", f.c, "Lcom/snaptube/premium/files/FilesFragment;", "Lo/it3;", "g", "Lo/it3;", "checkShareJob", h.a, "checkCleanJob", "Landroid/app/Dialog;", "Landroid/app/Dialog;", "shareDialog", "j", "cleanDialog", "Ljava/util/LinkedList;", CampaignEx.JSON_KEY_AD_K, "Ljava/util/LinkedList;", "dialogShowingStack", "com/snaptube/premium/files/FilesDialogHelper$b", "l", "Lcom/snaptube/premium/files/FilesDialogHelper$b;", "downloadCountListener", "m", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nFilesDialogHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilesDialogHelper.kt\ncom/snaptube/premium/files/FilesDialogHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n1#2:329\n*E\n"})
/* loaded from: classes4.dex */
public final class FilesDialogHelper extends BaseSpaceTipDialogHelper implements lf5 {
    public static final a m = new a(null);
    public final FilesFragment f;
    public it3 g;
    public it3 h;
    public Dialog i;
    public Dialog j;
    public final LinkedList k;
    public final b l;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements vp1.a {
        public b() {
        }

        @Override // o.vp1.a
        public void a(int i) {
            FilesDialogHelper.this.y0();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilesDialogHelper(FilesFragment filesFragment) {
        super(filesFragment);
        cr3.f(filesFragment, "filesFragment");
        this.f = filesFragment;
        this.k = new LinkedList();
        this.l = new b();
    }

    public static final void r0(FilesDialogHelper filesDialogHelper, DialogInterface dialogInterface) {
        cr3.f(filesDialogHelper, "this$0");
        Dialog dialog = filesDialogHelper.j;
        if (dialog != null) {
            filesDialogHelper.k.remove(dialog);
        }
        filesDialogHelper.j = null;
    }

    public static final void t0(FilesDialogHelper filesDialogHelper, DialogInterface dialogInterface) {
        cr3.f(filesDialogHelper, "this$0");
        Dialog dialog = filesDialogHelper.i;
        if (dialog != null) {
            filesDialogHelper.k.remove(dialog);
        }
        filesDialogHelper.i = null;
    }

    public static final void v0(FilesDialogHelper filesDialogHelper, DialogInterface dialogInterface) {
        cr3.f(filesDialogHelper, "this$0");
        Dialog h = filesDialogHelper.h();
        if (h != null) {
            filesDialogHelper.k.remove(h);
        }
        filesDialogHelper.y(null);
    }

    public final void A0() {
        Config.c0().edit().putLong("download_share_show_time", System.currentTimeMillis()).apply();
    }

    public final void B0(int i) {
        int w0 = w0(i);
        ProductionEnv.d("FilesDialogHelper", "updateSharePopCount " + w0);
        Config.c0().edit().putInt("download_share_flag", w0).apply();
    }

    @Override // com.snaptube.premium.controller.BaseSpaceTipDialogHelper
    public void C(String str) {
        it3 d;
        it3 g = g();
        if (g != null) {
            it3.a.a(g, null, 1, null);
        }
        d = zd0.d(k24.a(this.f), nn1.b(), null, new FilesDialogHelper$tryShowSpaceNotEnoughDialog$1(this, null), 2, null);
        t(d);
    }

    public final void C0() {
        Config.c0().edit().putLong("space_show_time", System.currentTimeMillis()).apply();
    }

    @Override // o.lf5
    public void E() {
        vp1.a.d(this.l);
    }

    @Override // o.lf5
    public void I() {
        vp1.a.j(this.l);
        it3 g = g();
        if (g != null) {
            it3.a.a(g, null, 1, null);
        }
        it3 it3Var = this.g;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
        it3 it3Var2 = this.h;
        if (it3Var2 != null) {
            it3.a.a(it3Var2, null, 1, null);
        }
    }

    @Override // o.lf5
    public void a0() {
        y0();
        C("myfiles_download");
    }

    @Override // com.snaptube.premium.controller.BaseSpaceTipDialogHelper
    public void i(long j, String str) {
        super.i(j, str);
        Dialog h = h();
        if (h != null) {
            h.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.li2
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    FilesDialogHelper.v0(FilesDialogHelper.this, dialogInterface);
                }
            });
        }
        Dialog h2 = h();
        if (h2 != null) {
            this.k.add(h2);
        }
        C0();
    }

    public final boolean k0() {
        int f = vp1.f();
        ProductionEnv.d("FilesDialogHelper", "checkFinishCountFlag finishCount = " + f);
        if (f >= 50) {
            return p0(f);
        }
        return false;
    }

    public final boolean l0(Fragment fragment) {
        if (FragmentKt.d(fragment) && fragment.isVisible() && fragment.isResumed()) {
            return true;
        }
        return false;
    }

    public final boolean m0() {
        return pd1.i(Config.c0().getLong("clean_show_time", 0L));
    }

    public final boolean n0() {
        return pd1.i(Config.c0().getLong("download_share_show_time", 0L));
    }

    public final boolean o0() {
        return pd1.i(Config.c0().getLong("space_show_time", 0L));
    }

    @Override // androidx.lifecycle.g
    public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
        lf5.a.a(this, j24Var, event);
    }

    public final boolean p0(int i) {
        int w0 = w0(i);
        int i2 = Config.c0().getInt("download_share_flag", 0);
        ProductionEnv.d("FilesDialogHelper", "matchShareFlag " + w0 + " <> " + i2);
        if (w0 <= w0(i2)) {
            return false;
        }
        return true;
    }

    public final void q0(long j, String str) {
        ProductionEnv.d("FilesDialogHelper", "onShowSpaceNotEnoughDialog");
        if (FragmentKt.d(this.f)) {
            if (!this.k.isEmpty()) {
                ProductionEnv.d("FilesDialogHelper", "onShowCleanDialog dialogShowingStack is isNotEmpty");
                return;
            }
            if (this.j == null) {
                Dialog f = DialogHelper.a.f(this.f.getContext(), j, str);
                this.j = f;
                if (f != null) {
                    f.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.ki2
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            FilesDialogHelper.r0(FilesDialogHelper.this, dialogInterface);
                        }
                    });
                }
            }
            Dialog dialog = this.j;
            if (dialog != null) {
                this.k.add(dialog);
            }
            Dialog dialog2 = this.j;
            if (dialog2 != null) {
                dialog2.show();
            }
            z0();
        }
    }

    public final void s0() {
        ProductionEnv.d("FilesDialogHelper", "onShowShareDialog");
        if (FragmentKt.d(this.f)) {
            if (!this.k.isEmpty()) {
                ProductionEnv.d("FilesDialogHelper", "onShowShareDialog dialogShowingStack is isNotEmpty");
                return;
            }
            int f = vp1.f();
            if (this.i == null) {
                Dialog g = DialogHelper.a.g(this.f.getContext(), w0(f));
                this.i = g;
                if (g != null) {
                    g.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.mi2
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            FilesDialogHelper.t0(FilesDialogHelper.this, dialogInterface);
                        }
                    });
                }
            }
            Dialog dialog = this.i;
            if (dialog != null) {
                this.k.add(dialog);
            }
            Dialog dialog2 = this.i;
            if (dialog2 != null) {
                dialog2.show();
            }
            A0();
            B0(f);
        }
    }

    public final void u0(final String str) {
        ProductionEnv.d("FilesDialogHelper", "onShowSpaceNotEnoughDialog");
        if (FragmentKt.d(this.f)) {
            o(new vu2() { // from class: com.snaptube.premium.files.FilesDialogHelper$onShowSpaceNotEnoughDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).longValue());
                    return dd8.a;
                }

                public final void invoke(long j) {
                    LinkedList linkedList;
                    linkedList = FilesDialogHelper.this.k;
                    if (!linkedList.isEmpty()) {
                        ProductionEnv.d("FilesDialogHelper", "onShowSpaceNotEnoughDialog dialogShowingStack is isNotEmpty");
                    } else {
                        FilesDialogHelper.this.i(j, str);
                    }
                }
            });
        }
    }

    public final int w0(int i) {
        if (i < 50) {
            return 0;
        }
        if (i < 100) {
            return 50;
        }
        return (i / 100) * 100;
    }

    public final void x0(String str) {
        it3 d;
        it3 it3Var = this.h;
        if (it3Var != null && it3Var.isActive()) {
            ProductionEnv.d("FilesDialogHelper", "tryShowCleanDialog checkCleanJob isActive");
            return;
        }
        it3 it3Var2 = this.h;
        if (it3Var2 != null) {
            it3.a.a(it3Var2, null, 1, null);
        }
        d = zd0.d(k24.a(this.f), null, null, new FilesDialogHelper$tryShowCleanDialog$1(this, str, null), 3, null);
        this.h = d;
    }

    public final void y0() {
        it3 d;
        it3 it3Var = this.g;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
        d = zd0.d(k24.a(this.f), null, null, new FilesDialogHelper$tryShowShareDialog$1(this, null), 3, null);
        this.g = d;
    }

    public final void z0() {
        Config.c0().edit().putLong("clean_show_time", System.currentTimeMillis()).apply();
    }
}
