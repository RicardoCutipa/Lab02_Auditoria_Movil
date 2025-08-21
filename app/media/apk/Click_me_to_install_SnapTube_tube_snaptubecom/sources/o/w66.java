package o;

import com.google.firebase.encoders.EncodingException;
/* loaded from: classes2.dex */
public class w66 implements zj8 {
    public boolean a = false;
    public boolean b = false;
    public zg2 c;
    public final com.google.firebase.encoders.proto.a d;

    public w66(com.google.firebase.encoders.proto.a aVar) {
        this.d = aVar;
    }

    @Override // o.zj8
    public zj8 a(String str) {
        b();
        this.d.n(this.c, str, this.b);
        return this;
    }

    public final void b() {
        if (!this.a) {
            this.a = true;
            return;
        }
        throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
    }

    public void c(zg2 zg2Var, boolean z) {
        this.a = false;
        this.c = zg2Var;
        this.b = z;
    }

    @Override // o.zj8
    public zj8 f(boolean z) {
        b();
        this.d.k(this.c, z, this.b);
        return this;
    }
}
