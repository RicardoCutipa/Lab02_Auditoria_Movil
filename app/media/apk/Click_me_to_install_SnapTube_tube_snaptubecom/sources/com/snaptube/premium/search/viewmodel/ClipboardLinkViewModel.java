package com.snaptube.premium.search.viewmodel;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LiveData;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.search.viewmodel.ClipboardLinkViewModel;
import com.snaptube.premium.utils.CopyLinkDownloadUtils;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import kotlin.coroutines.Continuation;
import o.cp;
import o.cr3;
import o.cz4;
import o.dd8;
import o.gt8;
import o.hb9;
import o.nf1;
import o.nn1;
import o.pu2;
import o.vu2;
import o.w3;
import o.xd0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ClipboardLinkViewModel extends gt8 {
    public static final a f = new a(null);
    public boolean a;
    public final cz4 b;
    public final LiveData c;
    public String d;
    public final c e;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements pu2 {
        public final /* synthetic */ vu2 a;

        public b(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.pu2
        public final /* synthetic */ Object call(Object obj) {
            return this.a.invoke(obj);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends cp.a {
        public c() {
            super(false);
        }

        @Override // o.cp.a
        public void c(boolean z, Activity activity) {
            cr3.f(activity, "activity");
            if (z) {
                ClipboardLinkViewModel.this.a = false;
            }
        }
    }

    public ClipboardLinkViewModel() {
        cz4 cz4Var = new cz4();
        this.b = cz4Var;
        this.c = cz4Var;
        c cVar = new c();
        this.e = cVar;
        cp.a.a(cVar);
    }

    public static final void Z(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public final Object N(Context context, String str, String str2, Continuation continuation) {
        return xd0.g(nn1.b(), new ClipboardLinkViewModel$extractThumbnail$2(str, context, str2, null), continuation);
    }

    public final LiveData S() {
        return this.c;
    }

    public final String T() {
        return Config.c0().getString("prompted_clipboard", null);
    }

    public final void V(String str) {
        cr3.f(str, "url");
        Config.c0().edit().putString("prompted_clipboard", str).apply();
        this.a = false;
    }

    public final void W(String str) {
        cr3.f(str, "url");
        Config.c0().edit().putString("prompted_clipboard", str).apply();
        this.a = true;
    }

    public final void X(RxFragment rxFragment) {
        cr3.f(rxFragment, "fragment");
        rx.c g = RxBus.d().c(1134).g(RxBus.f).g(rxFragment.B2(FragmentEvent.DESTROY_VIEW));
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.search.viewmodel.ClipboardLinkViewModel$registerEvent$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull RxBus.d dVar) {
                VideoInfo h;
                String source;
                String str;
                cz4 cz4Var;
                cr3.f(dVar, NotificationCompat.CATEGORY_EVENT);
                Object obj = dVar.d;
                if (obj != null) {
                    if (!(obj instanceof StartDownloadEvent)) {
                        obj = null;
                    }
                    StartDownloadEvent startDownloadEvent = (StartDownloadEvent) obj;
                    if (startDownloadEvent == null || (h = startDownloadEvent.h()) == null || (source = h.getSource()) == null) {
                        return;
                    }
                    ClipboardLinkViewModel clipboardLinkViewModel = ClipboardLinkViewModel.this;
                    str = clipboardLinkViewModel.d;
                    if (cr3.a(source, str)) {
                        cz4Var = clipboardLinkViewModel.b;
                        cz4Var.p(Boolean.FALSE);
                    }
                }
            }
        };
        g.r0(new w3() { // from class: o.st0
            @Override // o.w3
            public final void call(Object obj) {
                ClipboardLinkViewModel.Z(vu2.this, obj);
            }
        });
    }

    public final boolean b0(String str) {
        boolean z = false;
        if (!hb9.p(GlobalConfig.getAppContext()) || cr3.a(Config.L0(), str)) {
            return false;
        }
        boolean a2 = cr3.a(T(), str);
        if (!a2) {
            this.a = true;
        }
        if (PhoenixApplication.N().e(str) && (!a2 || this.a)) {
            z = true;
        }
        if (z) {
            this.d = str;
            this.b.p(Boolean.TRUE);
        }
        return z;
    }

    public final void d0(Context context, String str, String str2) {
        cr3.f(context, "context");
        cr3.f(str, "url");
        cr3.f(str2, IntentUtil.POS);
        CopyLinkDownloadUtils.e(CopyLinkDownloadUtils.a, str, context, str2, false, false, 16, null);
    }

    @Override // o.gt8
    public void onCleared() {
        cp.a.f(this.e);
        super.onCleared();
    }
}
