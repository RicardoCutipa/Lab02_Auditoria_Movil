package com.snaptube.premium.action;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.action.OpenMediaFileAction;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import o.bo6;
import o.di2;
import o.e7;
import o.fb1;
import o.fu5;
import o.gn6;
import o.l74;
import o.m03;
import o.nr7;
import o.pm4;
import o.pu2;
import o.q18;
import o.q48;
import o.rb7;
import o.w3;
import o.xu5;
import o.y22;
import o.yh;
import o.yz3;
import rx.c;
/* loaded from: classes3.dex */
public abstract class e {
    public static volatile boolean a = false;

    /* loaded from: classes3.dex */
    public class a extends rb7 {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(OpenMediaFileAction openMediaFileAction) {
            e.o(this.a, openMediaFileAction);
        }
    }

    /* loaded from: classes3.dex */
    public class b extends rb7 {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(OpenMediaFileAction openMediaFileAction) {
            e.q(this.a, openMediaFileAction);
        }
    }

    /* loaded from: classes3.dex */
    public class c extends rb7 {
        @Override // o.rb7
        /* renamed from: d */
        public void c(Boolean bool) {
        }
    }

    /* loaded from: classes3.dex */
    public class d implements pu2 {
        public final /* synthetic */ boolean a;

        public d(boolean z) {
            this.a = z;
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(OpenMediaFileAction openMediaFileAction) {
            return Boolean.valueOf(!e.m(openMediaFileAction, this.a));
        }
    }

    /* renamed from: com.snaptube.premium.action.e$e  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class C0399e implements c.a {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ OpenMediaFileAction.From d;

        public C0399e(String str, String str2, boolean z, OpenMediaFileAction.From from) {
            this.a = str;
            this.b = str2;
            this.c = z;
            this.d = from;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            nr7Var.onNext(Boolean.valueOf(e.s(this.a, this.b, this.c, this.d, false)));
            nr7Var.onCompleted();
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class f {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[OpenMediaFileAction.From.values().length];
            a = iArr;
            try {
                iArr[OpenMediaFileAction.From.MEDIA_CARD_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[OpenMediaFileAction.From.VAULT_SEARCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[OpenMediaFileAction.From.VAULT_PLAY_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[OpenMediaFileAction.From.VAULT_PLAY_MUSIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[OpenMediaFileAction.From.MYFILES_SEARCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[OpenMediaFileAction.From.NOTIFICATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static fu5 f(Context context, boolean z, String str, String str2) {
        String absolutePath;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(str2);
        String str3 = (String) gn6.e(((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).j().Y(str));
        File g = yz3.g(context, str3, arrayList);
        if (g == null) {
            absolutePath = "";
        } else {
            absolutePath = g.getAbsolutePath();
        }
        fu5 fu5Var = new fu5(z, str, str3, absolutePath, di2.E(str));
        m03.c0(fu5Var);
        return fu5Var;
    }

    public static void g(Context context, boolean z, String str) {
        String absolutePath;
        String str2 = (String) gn6.e(((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).j().Y(str));
        m03.c0(new fu5(z, str, str2, "", di2.E(str)));
        ArrayList arrayList = new ArrayList(2);
        if (m03.W(m03.D("larkplayer"))) {
            arrayList.add(m03.D("larkplayer"));
        }
        if (m03.W("video.player.free.offline.downloader.movie.social.larkplayer.media.mp4")) {
            arrayList.add("video.player.free.offline.downloader.movie.social.larkplayer.media.mp4");
        }
        if (m03.W("com.larkvideo.player")) {
            arrayList.add("com.larkvideo.player");
        }
        if (!TextUtils.isEmpty(str) && !arrayList.isEmpty()) {
            File g = yz3.g(context, str2, arrayList);
            if (g == null) {
                absolutePath = "";
            } else {
                absolutePath = g.getAbsolutePath();
            }
            m03.c0(new fu5(z, str, str2, absolutePath, di2.E(str)));
        }
    }

    public static String h(OpenMediaFileAction.From from, boolean z) {
        switch (f.a[from.ordinal()]) {
            case 1:
                if (z) {
                    return "myfiles_video";
                }
                return "myfiles_music";
            case 2:
            case 3:
            case 4:
            case 5:
                return from.getName().toLowerCase(Locale.getDefault());
            case 6:
                return "download_ok_notification";
            default:
                return "myfiles_download";
        }
    }

    public static boolean i(OpenMediaFileAction.From from) {
        if (from != OpenMediaFileAction.From.VAULT_PLAY_MUSIC && from != OpenMediaFileAction.From.VAULT_PLAY_VIDEO && from != OpenMediaFileAction.From.VAULT_SEARCH) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ void j(OpenMediaFileAction openMediaFileAction) {
        int i;
        if (!TextUtils.isEmpty(openMediaFileAction.c) && TextUtils.isEmpty(openMediaFileAction.a)) {
            openMediaFileAction.a = pm4.j(openMediaFileAction.c);
        }
        if (openMediaFileAction.a == null) {
            openMediaFileAction.a = "";
        }
        String C = di2.C(openMediaFileAction.a);
        if (!TextUtils.isEmpty(openMediaFileAction.c)) {
            i = pm4.m(openMediaFileAction.c);
        } else {
            i = -1;
        }
        if (i == 2) {
            openMediaFileAction.e = MediaUtil.MediaType.AUDIO;
        } else if (i == 3) {
            openMediaFileAction.e = MediaUtil.MediaType.VIDEO;
        } else {
            openMediaFileAction.e = MediaUtil.r(C);
        }
    }

    public static void k(Intent intent) {
        String str;
        try {
            str = intent.toUri(1);
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        bo6.K().g(new ReportPropertyBuilder().setEventName("AppError").setAction("MediaPlayHelper").setProperty("error", str));
    }

    public static void l(Context context, String str, String str2, String str3, boolean z, OpenMediaFileAction.From from) {
        rx.c.m(new C0399e(str2, str3, z, from)).x0(q18.b).W(yh.c()).v0(new y22());
    }

    public static boolean m(OpenMediaFileAction openMediaFileAction, boolean z) {
        String str = openMediaFileAction.a;
        String str2 = openMediaFileAction.c;
        OpenMediaFileAction.From from = openMediaFileAction.d;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return s(str, str2, z, from, openMediaFileAction.h);
    }

    public static void n(Context context, Intent intent) {
        Bundle bundle;
        OpenMediaFileAction openMediaFileAction;
        if (intent == null) {
            return;
        }
        try {
            bundle = intent.getExtras();
        } catch (IllegalArgumentException | NullPointerException e) {
            k(intent);
            ProductionEnv.throwExceptForDebugging(e);
            bundle = null;
        }
        if (bundle == null || (openMediaFileAction = (OpenMediaFileAction) bundle.getParcelable("open_media_param")) == null) {
            return;
        }
        openMediaFileAction.h = a;
        rx.c.O(openMediaFileAction).w(new w3() { // from class: o.rn4
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.premium.action.e.j((OpenMediaFileAction) obj);
            }
        }).x0(q18.b).W(yh.c()).v0(new a(context));
    }

    public static void o(Context context, OpenMediaFileAction openMediaFileAction) {
        rx.c.O(openMediaFileAction).W(yh.c()).v0(new b(context));
    }

    public static void p(OpenMediaFileAction openMediaFileAction, boolean z) {
        rx.c.O(openMediaFileAction).S(new d(z)).x0(q18.b).W(yh.c()).v0(new c());
    }

    public static void q(Context context, OpenMediaFileAction openMediaFileAction) {
        if (!openMediaFileAction.d()) {
            r(openMediaFileAction);
        } else {
            p(openMediaFileAction, openMediaFileAction.e());
        }
    }

    public static void r(OpenMediaFileAction openMediaFileAction) {
        String str = openMediaFileAction.a;
        if (e7.m(str, di2.D(str), openMediaFileAction.b) && !TextUtils.isEmpty(openMediaFileAction.a)) {
            l74.i().q(openMediaFileAction.a);
        }
    }

    public static boolean s(String str, String str2, boolean z, OpenMediaFileAction.From from, boolean z2) {
        boolean g;
        if (!di2.v(str)) {
            q48.l(PhoenixApplication.y(), R.string.file_can_not_play);
            return false;
        }
        PhoenixApplication.B().C().j(str, false);
        Bundle bundle = new Bundle();
        bundle.putString("position_source", h(from, z));
        yz3.a(z);
        if (from == OpenMediaFileAction.From.PLAY_AS_MUSIC) {
            g = xu5.e(str, false, bundle);
        } else if (!TextUtils.isEmpty(str2)) {
            g = xu5.h(str, str2, !z2, i(from), bundle);
        } else {
            g = xu5.g(str, true, i(from), bundle);
        }
        g(PhoenixApplication.y(), z, str);
        if (g) {
            l74.i().q(str);
        } else {
            q48.l(PhoenixApplication.y(), R.string.file_can_not_play);
        }
        return g;
    }
}
