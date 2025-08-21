package o;

import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.g;
/* loaded from: classes2.dex */
public abstract class b78 {
    public a a;
    public a00 b;

    /* loaded from: classes2.dex */
    public interface a {
        void onTrackSelectionsInvalidated();
    }

    public final a00 a() {
        return (a00) ju.e(this.b);
    }

    public final void b(a aVar, a00 a00Var) {
        this.a = aVar;
        this.b = a00Var;
    }

    public final void c() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.onTrackSelectionsInvalidated();
        }
    }

    public abstract void d(Object obj);

    public abstract c78 e(RendererCapabilities[] rendererCapabilitiesArr, TrackGroupArray trackGroupArray, g.a aVar, com.google.android.exoplayer2.k kVar);
}
