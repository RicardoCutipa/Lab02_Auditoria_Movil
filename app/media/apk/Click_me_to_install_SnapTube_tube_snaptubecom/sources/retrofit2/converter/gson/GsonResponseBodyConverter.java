package retrofit2.converter.gson;

import com.google.gson.JsonIOException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import o.b03;
import o.hk6;
import o.ja8;
import o.wv3;
import retrofit2.Converter;
/* loaded from: classes5.dex */
final class GsonResponseBodyConverter<T> implements Converter<hk6, T> {
    private final ja8 adapter;
    private final b03 gson;

    public GsonResponseBodyConverter(b03 b03Var, ja8 ja8Var) {
        this.gson = b03Var;
        this.adapter = ja8Var;
    }

    @Override // retrofit2.Converter
    public T convert(hk6 hk6Var) throws IOException {
        wv3 v = this.gson.v(hk6Var.charStream());
        try {
            T t = (T) this.adapter.b(v);
            if (v.n0() == JsonToken.END_DOCUMENT) {
                return t;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            hk6Var.close();
        }
    }
}
