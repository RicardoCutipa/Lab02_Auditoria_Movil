package com.snaptube.premium.youtube;

import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.plugin.login.YTLoginUtils;
import com.snaptube.premium.LoginState;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.d;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import o.c61;
import o.cr3;
import o.d61;
import o.dd8;
import o.fb1;
import o.i14;
import o.ih3;
import o.it3;
import o.nn1;
import o.sb4;
import o.tu2;
import o.vu2;
import o.xd0;
import o.zd0;
import rx.c;
/* loaded from: classes4.dex */
public final class YtbLoginStatusHelper implements sb4 {
    public static volatile LoginState b;
    public static it3 d;
    public static final i14 e;
    public static final i14 f;
    public static final YtbLoginStatusHelper a = new YtbLoginStatusHelper();
    public static final c61 c = d61.b();

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoginState.values().length];
            try {
                iArr[LoginState.LOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    static {
        c g = RxBus.d().c(1050).g(RxBus.f);
        cr3.e(g, "getInstance()\n      .fil…s.OBSERVE_ON_MAIN_THREAD)");
        ObservableKt.i(g, new vu2() { // from class: com.snaptube.premium.youtube.YtbLoginStatusHelper.1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                ProductionEnv.debugLog("YtbLoginStatusHelper", "receive : EVENT_YOUTUBE_USER_ACCOUNT_CHANGE");
                YtbLoginStatusHelper.a.i();
            }
        });
        e = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.youtube.YtbLoginStatusHelper$youtubeDataAdapter$2
            @Override // o.tu2
            public final IYouTubeDataAdapter invoke() {
                return ((d) fb1.c(PhoenixApplication.y())).s();
            }
        });
        f = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.youtube.YtbLoginStatusHelper$userManager$2
            @Override // o.tu2
            public final ih3 invoke() {
                return ((d) fb1.c(PhoenixApplication.y())).r();
            }
        });
    }

    public static final boolean l() {
        if (a.b() == LoginState.LOGIN_INVALID) {
            return true;
        }
        return false;
    }

    @Override // o.sb4
    public LoginState a() {
        return h(true);
    }

    @Override // o.sb4
    public LoginState b() {
        return h(false);
    }

    public final Object g(Continuation continuation) {
        return xd0.g(nn1.b(), new YtbLoginStatusHelper$checkLoginStateByApi$2(null), continuation);
    }

    public final LoginState h(boolean z) {
        int i;
        ProductionEnv.debugLog("YtbLoginStatusHelper", "checkLoginStateInternal：" + z);
        if (!j().d()) {
            b = null;
            return LoginState.NOT_LOGIN;
        } else if (!YTLoginUtils.isYTLogin()) {
            return LoginState.LOGIN_INVALID;
        } else {
            LoginState loginState = b;
            if (loginState == null) {
                i = -1;
            } else {
                i = a.a[loginState.ordinal()];
            }
            if (i != -1 && i != 1) {
                return LoginState.LOGIN_INVALID;
            }
            if (z) {
                LoginState o2 = o();
                b = o2;
                return o2;
            }
            n();
            return LoginState.LOGIN;
        }
    }

    public final void i() {
        ProductionEnv.debugLog("YtbLoginStatusHelper", "clearLoginState");
        b = null;
    }

    public final ih3 j() {
        return (ih3) f.getValue();
    }

    public final IYouTubeDataAdapter k() {
        return (IYouTubeDataAdapter) e.getValue();
    }

    public final boolean m() {
        if (b == LoginState.LOGIN_INVALID) {
            return true;
        }
        return false;
    }

    public final void n() {
        it3 d2;
        it3 it3Var = d;
        if (it3Var == null || !it3Var.isActive()) {
            d2 = zd0.d(c, null, null, new YtbLoginStatusHelper$refreshLoginState$1(null), 3, null);
            d = d2;
        }
    }

    public final LoginState o() {
        Object m508constructorimpl;
        try {
            Result.a aVar = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(Boolean.valueOf(a.k().checkLogin("")));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
        }
        if (Result.m513isFailureimpl(m508constructorimpl)) {
            m508constructorimpl = null;
        }
        Boolean bool = (Boolean) m508constructorimpl;
        ProductionEnv.debugLog("YtbLoginStatusHelper", "syncCheckLoginState: " + bool);
        if (cr3.a(bool, Boolean.FALSE)) {
            return LoginState.LOGIN_INVALID;
        }
        return LoginState.LOGIN;
    }
}
