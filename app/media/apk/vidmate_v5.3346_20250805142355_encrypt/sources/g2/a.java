package g2;

import g2.e;
/* compiled from: JsonDataEncoderBuilder.java */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements e2.c {

    /* renamed from: a  reason: collision with root package name */
    public static final a f1487a = new a();

    @Override // e2.a
    public final void encode(Object obj, e2.d dVar) {
        e.a aVar = e.e;
        StringBuilder c6 = c.b.c("Couldn't find encoder for type ");
        c6.append(obj.getClass().getCanonicalName());
        throw new e2.b(c6.toString());
    }
}
