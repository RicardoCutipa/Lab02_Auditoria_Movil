package com.wandoujia.livechat;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.messaging.RemoteMessage;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.wandoujia.base.R$dimen;
import io.intercom.android.sdk.Intercom;
import io.intercom.android.sdk.UnreadConversationCountListener;
import io.intercom.android.sdk.UserAttributes;
import io.intercom.android.sdk.identity.Registration;
import io.intercom.android.sdk.push.IntercomPushClient;
import java.util.Set;
import kotlin.b;
import o.ag2;
import o.cr3;
import o.i14;
import o.jk1;
import o.og5;
import o.sq3;
import o.tu2;
import o.ua3;
import o.vb3;
import o.wq7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class IntercomLiveChat implements vb3 {
    public final Application a;
    public final String b;
    public final ua3 c;
    public final i14 d;

    /* loaded from: classes4.dex */
    public static final class a implements UnreadConversationCountListener {
        public final og5 a;

        public a(og5 og5Var) {
            cr3.f(og5Var, "unreadMsgListener");
            this.a = og5Var;
        }

        @Override // io.intercom.android.sdk.UnreadConversationCountListener
        public void onCountUpdate(int i) {
            boolean z;
            og5 og5Var = this.a;
            if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            og5Var.a(z);
        }
    }

    public IntercomLiveChat(Application application, String str, ua3 ua3Var) {
        cr3.f(application, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        cr3.f(str, "udid");
        cr3.f(ua3Var, "paramsProvider");
        this.a = application;
        this.b = str;
        this.c = ua3Var;
        this.d = b.b(new tu2() { // from class: com.wandoujia.livechat.IntercomLiveChat$intercomPushClient$2
            @Override // o.tu2
            @NotNull
            public final IntercomPushClient invoke() {
                return new IntercomPushClient();
            }
        });
    }

    @Override // o.vb3
    public boolean a(Intent intent) {
        Uri data;
        if (intent == null || (data = intent.getData()) == null) {
            return false;
        }
        String uri = data.toString();
        cr3.e(uri, "data.toString()");
        if (!wq7.M(uri, "intercom_sdk/conversation_id=", false, 2, null)) {
            String uri2 = data.toString();
            cr3.e(uri2, "data.toString()");
            if (!wq7.M(uri2, "intercom_sdk/multiple_notifications", false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    @Override // o.vb3
    public void b() {
        Intercom.client().handlePushMessage();
    }

    @Override // o.vb3
    public void c(boolean z) {
        Intercom.Visibility visibility;
        Intercom client = Intercom.client();
        if (z) {
            visibility = Intercom.Visibility.VISIBLE;
        } else {
            visibility = Intercom.Visibility.GONE;
        }
        client.setInAppMessageVisibility(visibility);
    }

    @Override // o.wb3
    public void d(Application application, RemoteMessage remoteMessage) {
        cr3.f(application, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        cr3.f(remoteMessage, "remoteMessage");
        k().handlePush(application, remoteMessage.getData());
    }

    @Override // o.vb3
    public void e(String str) {
        cr3.f(str, "articleId");
        Intercom.client().displayArticle(str);
    }

    @Override // o.wb3
    public void f(Application application, String str) {
        cr3.f(application, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        cr3.f(str, BidResponsed.KEY_TOKEN);
        k().sendTokenToIntercom(application, str);
    }

    @Override // o.vb3
    public void g(og5 og5Var) {
        cr3.f(og5Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Intercom.client().addUnreadConversationCountListener(new a(og5Var));
    }

    @Override // o.vb3
    public void h(Context context, String str, Bundle bundle) {
        cr3.f(str, "from");
        cr3.f(bundle, SnapAdConstants.KEY_PARAMS);
        if (ag2.k()) {
            Intercom.client().updateUser(l(bundle));
        }
        Intercom.client().displayMessenger();
    }

    @Override // o.vb3
    public void i() {
        Intercom.client().registerIdentifiedUser(Registration.create().withUserId(this.b).withUserAttributes(l(this.c.b())));
        Intercom.client().setInAppMessageVisibility(Intercom.Visibility.GONE);
        Intercom.client().setBottomPadding(this.a.getResources().getDimensionPixelSize(R$dimen.bottom_bar_height) + jk1.b(this.a, 24));
    }

    @Override // o.vb3
    public boolean j() {
        if (Intercom.client().getUnreadConversationCount() > 0) {
            return true;
        }
        return false;
    }

    public final IntercomPushClient k() {
        return (IntercomPushClient) this.d.getValue();
    }

    public final UserAttributes l(Bundle bundle) {
        UserAttributes.Builder builder = new UserAttributes.Builder();
        Set<String> keySet = bundle.keySet();
        cr3.e(keySet, "params.keySet()");
        for (String str : keySet) {
            builder.withCustomAttribute(str, bundle.get(str));
        }
        UserAttributes build = builder.build();
        cr3.e(build, "attributeBuilder.build()");
        return build;
    }

    public void m() {
        sq3.a.a(this.a);
    }
}
