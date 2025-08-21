package com.snaptube.premium.dialog;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.dialog.ChooseSocialMediaDialog;
import com.snaptube.premium.views.PopupFragment;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.view.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import o.e08;
import o.lj3;
/* loaded from: classes4.dex */
public class ChooseSocialMediaDialog extends PopupFragment implements a.c {
    public static final String u = PhoenixApplication.y().getResources().getString(R.string.follow_snaptube_ins);
    public static final String v = PhoenixApplication.y().getResources().getString(R.string.follow_snaptube_fb);
    public Context q;
    public boolean r;
    public String s;
    public List t = new ArrayList(3);

    /* loaded from: classes4.dex */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(b bVar, b bVar2) {
            return Long.signum(bVar.d - bVar2.d);
        }
    }

    public static List Z2(Context context) {
        int i;
        ArrayList arrayList = new ArrayList(3);
        b bVar = new b("instagram", u, 1, "http://img.snaptube.in/social/instagram@2x.png", "intent://instagram.com/_u/snaptubeapp#Intent;package=com.instagram.android;scheme=https;end;", "https://instagram.com/snaptubeapp", true, true, R.drawable.ic_instagram_colored);
        b bVar2 = new b("facebook", v, 2, "http://img.snaptube.in/social/share-fb@2x.png", "intent://page/746438775443012#Intent;package=com.facebook.katana;scheme=fb;end;", "https://m.facebook.com/snaptubeapp", true, true, R.drawable.ic_facebook_colored);
        b bVar3 = new b("twitter", "Twitter", 3, "http://img.snaptube.in/social/share-twitter@2x.png", "intent://user?user_id=snaptubeapp#Intent;package=com.twitter.android;scheme=twitter;end;", "https://m.twitter.com/snaptubeapp", true);
        arrayList.add(bVar);
        arrayList.add(bVar2);
        arrayList.add(bVar3);
        SharedPreferences sharedPreferences = context.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        b3(sharedPreferences, bVar);
        b3(sharedPreferences, bVar2);
        b3(sharedPreferences, bVar3);
        int i2 = bVar.d;
        int i3 = bVar2.d;
        if (i2 == i3 || i2 == (i = bVar3.d) || i3 == i) {
            bVar.d = 1;
            bVar2.d = 2;
            bVar3.d = 3;
        }
        Collections.sort(arrayList, new a());
        return arrayList;
    }

    public static void b3(SharedPreferences sharedPreferences, b bVar) {
        bVar.a = sharedPreferences.getBoolean("/" + bVar.b + "/enabled", bVar.a);
        bVar.d = sharedPreferences.getInt("/" + bVar.b + "/order", bVar.d);
        bVar.e = sharedPreferences.getString("/" + bVar.b + "/icon", bVar.e);
        bVar.f = sharedPreferences.getString("/" + bVar.b + "/intent", bVar.f);
        String string = sharedPreferences.getString("/" + bVar.b + "/fallback_link", bVar.g);
        if (!TextUtils.isEmpty(string)) {
            bVar.g = string;
        }
    }

    public final void X2(final b bVar, View view) {
        if (bVar != null && view != null) {
            if (!bVar.a) {
                view.setEnabled(false);
                view.setVisibility(8);
                return;
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.iv_platform_logo);
            ((TextView) view.findViewById(R.id.tv_platform_name)).setText(e08.G(bVar.b));
            ((TextView) view.findViewById(R.id.tv_platform_tip)).setText(e08.G(bVar.c));
            if (bVar.h) {
                imageView.setImageResource(bVar.i);
            } else {
                lj3.b(imageView).u(bVar.e).w(R.color.bg_image_default).q(imageView);
            }
            view.setOnClickListener(new View.OnClickListener() { // from class: o.fo0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChooseSocialMediaDialog.this.a3(bVar, view2);
                }
            });
        }
    }

    public final void Y2(View view) {
        String str;
        S2(false);
        this.t = Z2(view.getContext());
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("trigger_pos");
        } else {
            str = "";
        }
        this.s = str;
        X2((b) this.t.get(0), view.findViewById(R.id.vg_platform_one));
        X2((b) this.t.get(1), view.findViewById(R.id.vg_platform_two));
        X2((b) this.t.get(2), view.findViewById(R.id.vg_platform_three));
        this.q = view.getContext();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(9:23|24|(1:22)|7|8|9|(2:11|(1:13)(1:17))(1:18)|14|15)|3|(1:5)|22|7|8|9|(0)(0)|14|15) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
        com.snaptube.util.ProductionEnv.throwExceptForDebugging(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ void a3(com.snaptube.premium.dialog.ChooseSocialMediaDialog.b r3, android.view.View r4) {
        /*
            r2 = this;
            java.lang.String r4 = r3.f
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L14
            java.lang.String r4 = r3.f     // Catch: java.net.URISyntaxException -> L10
            r0 = 1
            android.content.Intent r4 = android.content.Intent.parseUri(r4, r0)     // Catch: java.net.URISyntaxException -> L10
            goto L15
        L10:
            r4 = move-exception
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r4)
        L14:
            r4 = 0
        L15:
            if (r4 == 0) goto L21
            android.content.Context r0 = r2.getContext()
            boolean r0 = o.e7.j(r0, r4)
            if (r0 != 0) goto L2e
        L21:
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r0 = r3.g
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r1 = "android.intent.action.VIEW"
            r4.<init>(r1, r0)
        L2e:
            android.content.Context r0 = r2.getContext()     // Catch: java.lang.Exception -> L36
            com.snaptube.premium.NavigationManager.q1(r0, r4)     // Catch: java.lang.Exception -> L36
            goto L3a
        L36:
            r4 = move-exception
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r4)
        L3a:
            java.lang.String r3 = r3.b
            r3.hashCode()
            java.lang.String r4 = "instagram"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L55
            java.lang.String r4 = "facebook"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L52
            java.lang.String r3 = ""
            goto L57
        L52:
            java.lang.String r3 = "click_follow_us_popup_facebook"
            goto L57
        L55:
            java.lang.String r3 = "click_follow_us_popup_instagram"
        L57:
            o.nf3 r4 = com.snaptube.premium.log.ReportPropertyBuilder.e()
            java.lang.String r0 = "Click"
            o.nf3 r4 = r4.setEventName(r0)
            o.nf3 r3 = r4.setAction(r3)
            java.lang.String r4 = "trigger_pos"
            java.lang.String r0 = r2.s
            o.nf3 r3 = r3.setProperty(r4, r0)
            r3.reportEvent()
            r2.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.dialog.ChooseSocialMediaDialog.a3(com.snaptube.premium.dialog.ChooseSocialMediaDialog$b, android.view.View):void");
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.wandoujia.base.view.a.c
    public void close() {
        if (this.r) {
            dismiss();
        }
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.choose_social_media_dialog, viewGroup);
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Y2(view);
    }

    /* loaded from: classes4.dex */
    public static class b {
        public boolean a;
        public String b;
        public String c;
        public int d;
        public String e;
        public String f;
        public String g;
        public boolean h;
        public int i;

        public b(String str, String str2, int i, String str3, String str4, String str5, boolean z, boolean z2, int i2) {
            this.b = str;
            this.c = str2;
            this.d = i;
            this.e = str3;
            this.f = str4;
            this.g = str5;
            this.a = z;
            this.h = z2;
            this.i = i2;
        }

        public b(String str, String str2, int i, String str3, String str4, String str5, boolean z) {
            this(str, str2, i, str3, str4, str5, z, false, 0);
        }
    }
}
