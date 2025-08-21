package o;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import retrofit2.Converter;
/* loaded from: classes3.dex */
public final class gi6 implements Converter {
    public static final fp4 b = fp4.h("application/x-protobuf");
    public final ProtoAdapter a;

    public gi6(ProtoAdapter protoAdapter) {
        this.a = protoAdapter;
    }

    @Override // retrofit2.Converter
    /* renamed from: a */
    public fi6 convert(Message message) {
        qd0 qd0Var = new qd0();
        this.a.encode((td0) qd0Var, (qd0) message);
        return fi6.create(b, qd0Var.y());
    }
}
