package o;

import androidx.paging.RemoteMediator;
import androidx.paging.RemoteMediatorAccessImpl;
/* loaded from: classes.dex */
public abstract class fg6 {
    public static final eg6 a(c61 c61Var, RemoteMediator remoteMediator) {
        cr3.f(c61Var, "scope");
        cr3.f(remoteMediator, "delegate");
        return new RemoteMediatorAccessImpl(c61Var, remoteMediator);
    }
}
