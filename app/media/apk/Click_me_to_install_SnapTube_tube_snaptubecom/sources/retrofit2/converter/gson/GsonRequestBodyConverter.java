package retrofit2.converter.gson;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import o.b03;
import o.fi6;
import o.fp4;
import o.ja8;
import o.qd0;
import o.sw3;
import retrofit2.Converter;
/* loaded from: classes5.dex */
final class GsonRequestBodyConverter<T> implements Converter<T, fi6> {
    private static final fp4 MEDIA_TYPE = fp4.f("application/json; charset=UTF-8");
    private final ja8 adapter;
    private final b03 gson;

    public GsonRequestBodyConverter(b03 b03Var, ja8 ja8Var) {
        this.gson = b03Var;
        this.adapter = ja8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // retrofit2.Converter
    public /* bridge */ /* synthetic */ fi6 convert(Object obj) throws IOException {
        return convert2((GsonRequestBodyConverter<T>) obj);
    }

    @Override // retrofit2.Converter
    /* renamed from: convert  reason: avoid collision after fix types in other method */
    public fi6 convert2(T t) throws IOException {
        qd0 qd0Var = new qd0();
        sw3 w = this.gson.w(new OutputStreamWriter(qd0Var.outputStream(), StandardCharsets.UTF_8));
        this.adapter.d(w, t);
        w.close();
        return fi6.create(MEDIA_TYPE, qd0Var.readByteString());
    }
}
