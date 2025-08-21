package g3;

import g3.c;
import java.util.TimerTask;
/* compiled from: Analytics.java */
/* loaded from: classes.dex */
public final class b extends TimerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.a f1502a;

    public b(c.a aVar) {
        this.f1502a = aVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        c.a aVar = this.f1502a;
        aVar.e.execute(new e(aVar));
    }
}
