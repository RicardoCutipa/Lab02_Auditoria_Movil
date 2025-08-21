package retrofit2.converter.gson;

import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import o.b03;
import o.fi6;
import o.hk6;
import retrofit2.Converter;
import retrofit2.Retrofit;
/* loaded from: classes5.dex */
public final class GsonConverterFactory extends Converter.Factory {
    private final b03 gson;

    private GsonConverterFactory(b03 b03Var) {
        this.gson = b03Var;
    }

    public static GsonConverterFactory create() {
        return create(new b03());
    }

    @Override // retrofit2.Converter.Factory
    public Converter<?, fi6> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return new GsonRequestBodyConverter(this.gson, this.gson.r(TypeToken.get(type)));
    }

    @Override // retrofit2.Converter.Factory
    public Converter<hk6, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new GsonResponseBodyConverter(this.gson, this.gson.r(TypeToken.get(type)));
    }

    public static GsonConverterFactory create(b03 b03Var) {
        if (b03Var != null) {
            return new GsonConverterFactory(b03Var);
        }
        throw new NullPointerException("gson == null");
    }
}
