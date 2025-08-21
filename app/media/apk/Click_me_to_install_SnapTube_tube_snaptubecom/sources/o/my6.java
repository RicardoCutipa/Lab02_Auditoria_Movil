package o;

import com.snaptube.premium.home.viewmodel.SearchHomeViewModel;
import dagger.Lazy;
import dagger.internal.InjectedFieldSignature;
/* loaded from: classes4.dex */
public abstract class my6 implements yp4 {
    @InjectedFieldSignature("com.snaptube.premium.home.viewmodel.SearchHomeViewModel.dataSource")
    public static void a(SearchHomeViewModel searchHomeViewModel, Lazy<p34> lazy) {
        searchHomeViewModel.b = lazy;
    }
}
