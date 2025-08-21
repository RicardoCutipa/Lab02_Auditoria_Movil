package o;

import android.content.Context;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.snaptube.playerv2.player.ExoPlayerImpl;
import com.snaptube.playerv2.player.IPlayer;
/* loaded from: classes3.dex */
public final class f72 {
    public static final a g = new a(null);
    public final Context a;
    public a00 b;
    public com.google.android.exoplayer2.upstream.cache.a c;
    public Cache d;
    public er8 e;
    public bb3 f;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ IPlayer b(a aVar, Context context, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return aVar.a(context, z);
        }

        public final IPlayer a(Context context, boolean z) {
            cr3.f(context, "context");
            return new f72(context, null).a(z);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ f72(Context context, nf1 nf1Var) {
        this(context);
    }

    public final IPlayer a(boolean z) {
        Context context = this.a;
        Cache cache = this.d;
        er8 er8Var = this.e;
        com.google.android.exoplayer2.upstream.cache.a aVar = this.c;
        a00 a00Var = this.b;
        ve3 r = com.snaptube.videoPlayer.preload.a.r();
        cr3.e(r, "g()");
        return new ExoPlayerImpl(context, cache, er8Var, aVar, a00Var, r, this.f, z);
    }

    public f72(Context context) {
        this.a = context;
        com.snaptube.premium.app.a aVar = (com.snaptube.premium.app.a) fb1.b(context);
        a00 t = aVar.t();
        cr3.e(t, "appComponent.bandwidthMeter()");
        this.b = t;
        com.google.android.exoplayer2.upstream.cache.a x0 = aVar.x0();
        cr3.e(x0, "appComponent.cacheDataSourceFactory()");
        this.c = x0;
        Cache c = aVar.c();
        cr3.e(c, "appComponent.exoCache()");
        this.d = c;
        er8 D = aVar.D();
        cr3.e(D, "appComponent.videoUrlExtractor()");
        this.e = D;
        bb3 G = aVar.G();
        cr3.e(G, "appComponent.formatSelector()");
        this.f = G;
    }
}
