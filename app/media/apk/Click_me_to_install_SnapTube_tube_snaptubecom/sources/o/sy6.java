package o;

import android.content.Context;
import dagger.Provides;
import javax.inject.Named;
import javax.inject.Singleton;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
/* loaded from: classes4.dex */
public class sy6 {
    public final Context a;

    public sy6(Context context) {
        this.a = context;
    }

    @Provides
    @Singleton
    public an3 a(@Named("app") ee5 ee5Var) {
        return (an3) new Retrofit.Builder().client(ee5Var).baseUrl("https://www.instagram.com").addConverterFactory(GsonConverterFactory.create()).build().create(an3.class);
    }

    @Provides
    public cn3 b(an3 an3Var) {
        return new dn3(an3Var);
    }

    @Provides
    @Singleton
    public th3 c(@Named("app") ee5 ee5Var) {
        com.snaptube.search.b bVar = new com.snaptube.search.b(this.a, ee5Var);
        bVar.w();
        return bVar;
    }
}
