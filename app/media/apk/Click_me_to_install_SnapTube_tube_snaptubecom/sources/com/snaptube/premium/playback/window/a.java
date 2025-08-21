package com.snaptube.premium.playback.window;

import android.content.Intent;
import android.net.Uri;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.util.IntentDecoder;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.em.common.protomodel.Card;
import o.bf7;
import o.cr3;
import o.im6;
import o.nf1;
import o.p22;
import o.w93;
/* loaded from: classes4.dex */
public final class a implements w93 {
    public static final C0427a b = new C0427a(null);
    public final /* synthetic */ w93 a;

    /* renamed from: com.snaptube.premium.playback.window.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0427a {
        public C0427a() {
        }

        public final a a(Intent intent) {
            w93 similarVideosProvider;
            cr3.f(intent, "intent");
            Uri data = intent.getData();
            if (data == null) {
                similarVideosProvider = p22.a;
            } else {
                String path = data.getPath();
                if (path != null && path.equals("/watch")) {
                    similarVideosProvider = PhoenixApplication.B().b().C();
                } else {
                    VideoDetailInfo a = IntentDecoder.a(intent);
                    cr3.e(a, "decodeVideo(intent)");
                    String uri = im6.a.a(a, data).toString();
                    cr3.e(uri, "Router.buildFeedVideoSim…ar(video, uri).toString()");
                    similarVideosProvider = new SimilarVideosProvider(uri);
                }
            }
            cr3.e(similarVideosProvider, "dataProvider");
            return new a(similarVideosProvider, null);
        }

        public final a b(String str) {
            w93 w93Var;
            cr3.f(str, "url");
            Uri parse = Uri.parse(str);
            cr3.e(parse, "parse(this)");
            String path = parse.getPath();
            if (path != null && path.equals("/watch")) {
                w93Var = PhoenixApplication.B().b().C();
            } else {
                String path2 = parse.getPath();
                if (path2 != null && path2.equals("/list/feed/video/similar")) {
                    String uri = parse.toString();
                    cr3.e(uri, "uri.toString()");
                    w93Var = new SimilarVideosProvider(uri);
                } else {
                    w93Var = p22.a;
                }
            }
            cr3.e(w93Var, "dataProvider");
            return new a(w93Var, null);
        }

        public /* synthetic */ C0427a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ a(w93 w93Var, nf1 nf1Var) {
        this(w93Var);
    }

    @Override // o.x93
    public boolean a() {
        return this.a.a();
    }

    @Override // o.x93
    public bf7 b() {
        return this.a.b();
    }

    @Override // o.x93
    public rx.c c(boolean z) {
        return this.a.c(z);
    }

    @Override // o.x93
    public void clear() {
        this.a.clear();
    }

    @Override // o.x93
    public void d() {
        this.a.d();
    }

    @Override // o.rh3
    public String e() {
        return this.a.e();
    }

    @Override // o.x93
    public void f(Intent intent) {
        this.a.f(intent);
    }

    @Override // o.rh3
    public Card r() {
        return this.a.r();
    }

    public a(w93 w93Var) {
        this.a = w93Var;
    }
}
