package androidx.lifecycle;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import o.at;
import o.b61;
import o.cr3;
import o.dn7;
import o.io2;
/* loaded from: classes.dex */
public abstract class FlowLiveDataConversions {
    public static final LiveData a(io2 io2Var, CoroutineContext coroutineContext, long j) {
        cr3.f(io2Var, "<this>");
        cr3.f(coroutineContext, "context");
        LiveData a = b61.a(coroutineContext, j, new FlowLiveDataConversions$asLiveData$1(io2Var, null));
        if (io2Var instanceof dn7) {
            if (at.h().c()) {
                a.p(((dn7) io2Var).getValue());
            } else {
                a.m(((dn7) io2Var).getValue());
            }
        }
        return a;
    }

    public static /* synthetic */ LiveData b(io2 io2Var, CoroutineContext coroutineContext, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            j = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        }
        return a(io2Var, coroutineContext, j);
    }
}
