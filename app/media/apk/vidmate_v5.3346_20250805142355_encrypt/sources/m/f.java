package m;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import m.e;
/* compiled from: FragmentHostCallback.java */
/* loaded from: classes.dex */
public abstract class f<E> extends a2.a {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f2352a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f2353b;

    /* renamed from: c  reason: collision with root package name */
    public final Handler f2354c;

    /* renamed from: d  reason: collision with root package name */
    public final g f2355d;

    public f(e eVar) {
        e.a aVar = eVar.f2342b;
        this.f2355d = new g();
        this.f2352a = eVar;
        this.f2353b = eVar;
        if (aVar != null) {
            this.f2354c = aVar;
            return;
        }
        throw new NullPointerException("handler == null");
    }
}
