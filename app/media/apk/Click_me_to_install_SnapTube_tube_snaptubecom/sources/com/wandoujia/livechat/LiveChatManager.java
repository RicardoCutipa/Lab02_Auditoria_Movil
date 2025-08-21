package com.wandoujia.livechat;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.messaging.RemoteMessage;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.util.ProductionEnv;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.push.IntercomPushClient;
import java.util.ArrayList;
import java.util.List;
import kotlin.b;
import o.ag2;
import o.cr3;
import o.cz4;
import o.e08;
import o.eg2;
import o.hg2;
import o.i14;
import o.og5;
import o.tq3;
import o.tu2;
import o.ua3;
import o.vb3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class LiveChatManager implements vb3 {
    public static Application b;
    public static String c;
    public static ua3 d;
    public static vb3 e;
    public static boolean h;
    public static boolean i;
    public static final LiveChatManager a = new LiveChatManager();
    public static cz4 f = new cz4();
    public static List g = new ArrayList();
    public static final i14 j = b.b(new tu2() { // from class: com.wandoujia.livechat.LiveChatManager$intercomPushClient$2
        @Override // o.tu2
        @NotNull
        public final IntercomPushClient invoke() {
            return new IntercomPushClient();
        }
    });

    /* loaded from: classes4.dex */
    public static final class a implements og5 {
        @Override // o.og5
        public void a(boolean z) {
            LiveChatManager.f.m(Boolean.valueOf(z));
            for (og5 og5Var : LiveChatManager.g) {
                og5Var.a(z);
            }
        }
    }

    public static final void n() {
        try {
            Injector.get().getSystemNotificationManager().clear();
        } catch (Exception e2) {
            ProductionEnv.w("LiveChatManager", "clearIntercomNotification exception", e2);
        }
    }

    private final IntercomPushClient o() {
        return (IntercomPushClient) j.getValue();
    }

    @Override // o.vb3
    public boolean a(Intent intent) {
        vb3 vb3Var = e;
        if (vb3Var != null) {
            return vb3Var.a(intent);
        }
        return false;
    }

    @Override // o.vb3
    public void b() {
        vb3 vb3Var = e;
        if (vb3Var != null) {
            vb3Var.b();
        }
    }

    @Override // o.vb3
    public void c(boolean z) {
        boolean z2;
        vb3 vb3Var = e;
        if (vb3Var != null) {
            if (z && ag2.j()) {
                z2 = true;
            } else {
                z2 = false;
            }
            vb3Var.c(z2);
        }
    }

    @Override // o.wb3
    public void d(Application application, RemoteMessage remoteMessage) {
        cr3.f(application, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        cr3.f(remoteMessage, "remoteMessage");
        m(false);
        vb3 vb3Var = e;
        if (vb3Var != null) {
            vb3Var.d(application, remoteMessage);
        }
    }

    @Override // o.vb3
    public void e(String str) {
        cr3.f(str, "articleId");
        if (e08.w(str)) {
            return;
        }
        m(true);
        vb3 vb3Var = e;
        if (vb3Var != null) {
            vb3Var.e(str);
        }
        eg2.a.e(str);
    }

    @Override // o.wb3
    public void f(Application application, String str) {
        cr3.f(application, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        cr3.f(str, BidResponsed.KEY_TOKEN);
        m(false);
        vb3 vb3Var = e;
        if (vb3Var != null) {
            vb3Var.f(application, str);
        }
    }

    @Override // o.vb3
    public void g(og5 og5Var) {
        cr3.f(og5Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        g.add(og5Var);
        vb3 vb3Var = e;
        if (vb3Var != null) {
            og5Var.a(vb3Var.j());
        }
    }

    @Override // o.vb3
    public void h(Context context, String str, Bundle bundle) {
        cr3.f(str, "from");
        cr3.f(bundle, SnapAdConstants.KEY_PARAMS);
        m(true);
        hg2.c();
        vb3 vb3Var = e;
        if (vb3Var != null) {
            vb3Var.h(context, str, bundle);
        }
    }

    @Override // o.vb3
    public void i() {
        throw new AssertionError();
    }

    @Override // o.vb3
    public boolean j() {
        vb3 vb3Var = e;
        if (vb3Var != null) {
            return vb3Var.j();
        }
        return false;
    }

    public final void m(boolean z) {
        String str;
        ua3 ua3Var;
        Application application = b;
        if (application != null && (str = c) != null && (ua3Var = d) != null) {
            if (!h) {
                vb3 vb3Var = null;
                if (application != null && str != null && ua3Var != null) {
                    vb3Var = a.p(application, str, ua3Var);
                }
                e = vb3Var;
                h = true;
                if (vb3Var != null) {
                    vb3Var.g(new a());
                }
                f.m(Boolean.valueOf(j()));
                ProductionEnv.d("LiveChatManager", "initialize success");
            }
            if (z && !i) {
                i = true;
                vb3 vb3Var2 = e;
                if (vb3Var2 != null) {
                    vb3Var2.i();
                    eg2.a.d("intercom_register_user");
                }
                ProductionEnv.d("LiveChatManager", "register user success");
            }
        }
    }

    public final vb3 p(Application application, String str, ua3 ua3Var) {
        IntercomLiveChat intercomLiveChat = new IntercomLiveChat(application, str, ua3Var);
        intercomLiveChat.m();
        eg2.a.d("intercom_initialize");
        return intercomLiveChat;
    }

    public final void q(Application application, String str, ua3 ua3Var, boolean z) {
        cr3.f(application, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        cr3.f(str, "udid");
        cr3.f(ua3Var, "paramsProvider");
        b = application;
        c = str;
        d = ua3Var;
        if (z) {
            m(true);
        } else if (tq3.a()) {
            m(false);
        }
    }

    public boolean r(RemoteMessage remoteMessage) {
        cr3.f(remoteMessage, "remoteMessage");
        try {
            if (o().isIntercomPush(remoteMessage.getData())) {
                return true;
            }
            return false;
        } catch (Exception e2) {
            ProductionEnv.throwExceptForDebugging("UnExpectedException", e2);
            return false;
        }
    }

    public final void s(Context context, String str) {
        cr3.f(str, "from");
        t(context, str);
    }

    public final void t(Context context, String str) {
        Bundle bundle;
        m(true);
        ua3 ua3Var = d;
        if (ua3Var != null) {
            bundle = ua3Var.a();
        } else {
            bundle = null;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("arg.source_page", str);
        hg2.c();
        vb3 vb3Var = e;
        if (vb3Var != null) {
            vb3Var.h(context, str, bundle);
        }
        eg2.a.q(str);
    }
}
