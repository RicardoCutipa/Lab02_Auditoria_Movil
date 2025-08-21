package com.snaptube.premium.playback.feed;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.premium.app.d;
import kotlin.Pair;
import kotlin.b;
import o.bi;
import o.cr3;
import o.cz4;
import o.i14;
import o.l66;
import o.qr7;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class FeedPlaybackViewModel extends bi {
    public final i14 b;
    public qr7 c;
    public l66 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlaybackViewModel(@NotNull Application application) {
        super(application);
        cr3.f(application, MimeTypes.BASE_TYPE_APPLICATION);
        this.b = b.b(new tu2() { // from class: com.snaptube.premium.playback.feed.FeedPlaybackViewModel$mNextVideo$2
            @Override // o.tu2
            @NotNull
            public final cz4 invoke() {
                return new cz4();
            }
        });
        if (application instanceof d.b) {
            l66 m = ((d.b) application).b().m();
            cr3.e(m, "application.userComponent.protoBufDataSource()");
            S(m);
        }
    }

    public final LiveData C() {
        return y();
    }

    public final void N(Pair pair) {
        y().p(pair);
    }

    public final void S(l66 l66Var) {
        cr3.f(l66Var, "<set-?>");
        this.d = l66Var;
    }

    public final void t() {
        qr7 qr7Var;
        qr7 qr7Var2 = this.c;
        if (qr7Var2 != null && !qr7Var2.isUnsubscribed() && (qr7Var = this.c) != null) {
            qr7Var.unsubscribe();
        }
        this.c = null;
    }

    public final cz4 y() {
        return (cz4) this.b.getValue();
    }
}
