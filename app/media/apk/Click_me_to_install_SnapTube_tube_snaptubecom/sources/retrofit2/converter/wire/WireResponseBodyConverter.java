package retrofit2.converter.wire;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import o.hk6;
import retrofit2.Converter;
/* loaded from: classes5.dex */
final class WireResponseBodyConverter<T extends Message<T, ?>> implements Converter<hk6, T> {
    private final ProtoAdapter<T> adapter;

    public WireResponseBodyConverter(ProtoAdapter<T> protoAdapter) {
        this.adapter = protoAdapter;
    }

    @Override // retrofit2.Converter
    public T convert(hk6 hk6Var) throws IOException {
        try {
            return this.adapter.decode(hk6Var.source());
        } finally {
            hk6Var.close();
        }
    }
}
