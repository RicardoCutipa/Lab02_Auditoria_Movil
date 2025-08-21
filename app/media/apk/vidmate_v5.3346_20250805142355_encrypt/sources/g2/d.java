package g2;

import java.io.Writer;
/* compiled from: JsonDataEncoderBuilder.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f1490a;

    public d(e eVar) {
        this.f1490a = eVar;
    }

    public final void a(Object obj, Writer writer) {
        e eVar = this.f1490a;
        f fVar = new f(writer, eVar.f1491a, eVar.f1492b, eVar.f1493c, eVar.f1494d);
        fVar.g(obj);
        fVar.i();
        fVar.f1497b.flush();
    }
}
