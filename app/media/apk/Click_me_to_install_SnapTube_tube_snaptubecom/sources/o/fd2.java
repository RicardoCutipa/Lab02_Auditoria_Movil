package o;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import retrofit2.Converter;
import retrofit2.Retrofit;
/* loaded from: classes2.dex */
public final class fd2 extends Converter.Factory {
    public final fp4 a;
    public final y37 b;

    public fd2(fp4 fp4Var, y37 y37Var) {
        cr3.f(fp4Var, "contentType");
        cr3.f(y37Var, "serializer");
        this.a = fp4Var;
        this.b = y37Var;
    }

    @Override // retrofit2.Converter.Factory
    public Converter requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        cr3.f(type, "type");
        cr3.f(annotationArr, "parameterAnnotations");
        cr3.f(annotationArr2, "methodAnnotations");
        cr3.f(retrofit, "retrofit");
        return new u37(this.a, this.b.c(type), this.b);
    }

    @Override // retrofit2.Converter.Factory
    public Converter responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        cr3.f(type, "type");
        cr3.f(annotationArr, "annotations");
        cr3.f(retrofit, "retrofit");
        return new wk1(this.b.c(type), this.b);
    }
}
