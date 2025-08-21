package retrofit2.converter.wire;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import o.fi6;
import o.fp4;
import o.qd0;
import o.td0;
import retrofit2.Converter;
/* loaded from: classes5.dex */
final class WireRequestBodyConverter<T extends Message<T, ?>> implements Converter<T, fi6> {
    private static final fp4 MEDIA_TYPE = fp4.f("application/x-protobuf");
    private final ProtoAdapter<T> adapter;

    public WireRequestBodyConverter(ProtoAdapter<T> protoAdapter) {
        this.adapter = protoAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // retrofit2.Converter
    public /* bridge */ /* synthetic */ fi6 convert(Object obj) throws IOException {
        return convert((WireRequestBodyConverter<T>) ((Message) obj));
    }

    public fi6 convert(T t) throws IOException {
        qd0 qd0Var = new qd0();
        this.adapter.encode((td0) qd0Var, (qd0) t);
        return fi6.create(MEDIA_TYPE, qd0Var.y());
    }
}
