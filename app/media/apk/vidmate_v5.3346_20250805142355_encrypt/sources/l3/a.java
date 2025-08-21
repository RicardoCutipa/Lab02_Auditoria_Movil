package l3;

import com.tencent.shadow.core.common.Logger;
import k3.f;
import k3.h;
import o3.g;
/* compiled from: FetchUpdate.kt */
/* loaded from: classes.dex */
public final class a implements n3.d<g> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f2250a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f2251b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d3.a f2252c;

    public a(b bVar, f.a aVar, h hVar) {
        this.f2250a = bVar;
        this.f2251b = aVar;
        this.f2252c = hVar;
    }

    @Override // n3.d
    public final void a(n3.a aVar, Throwable th) {
        y4.f.f(th, Logger.STAT_EXCEPTION);
        this.f2250a.f2253a = false;
        this.f2251b.a(this.f2252c, th);
    }
}
