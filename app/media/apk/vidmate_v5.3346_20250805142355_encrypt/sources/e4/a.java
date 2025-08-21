package e4;
/* compiled from: AbstractFlowableWithUpstream.java */
/* loaded from: classes.dex */
public abstract class a<T, R> extends v3.a<R> {

    /* renamed from: b  reason: collision with root package name */
    public final v3.a<T> f1209b;

    public a(v3.a<T> aVar) {
        if (aVar != null) {
            this.f1209b = aVar;
            return;
        }
        throw new NullPointerException("source is null");
    }
}
