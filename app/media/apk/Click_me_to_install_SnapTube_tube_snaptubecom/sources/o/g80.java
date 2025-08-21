package o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.phoenix.extensions.PagerSlidingTabStrip;
import com.snaptube.mixed_list.fragment.NetworkMixedListFragment;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes3.dex */
public class g80 implements wc3 {
    public Map a = new HashMap();

    /* loaded from: classes3.dex */
    public static class a {
        public int a;
        public Class b;
        public Constructor c;

        public a() {
        }
    }

    @Override // o.wc3
    public wu4 M0(int i, RxFragment rxFragment, View view, vc3 vc3Var) {
        a aVar = (a) this.a.get(Integer.valueOf(i));
        if (aVar == null) {
            return null;
        }
        try {
            if (aVar.c == null) {
                aVar.c = aVar.b.getConstructor(RxFragment.class, View.class, vc3.class);
            }
            return (wu4) aVar.c.newInstance(rxFragment, view, vc3Var);
        } catch (Throwable th) {
            ProductionEnv.errorLog("mixed_list", "Failed to create view holder: cardId=" + i + ", error=" + th);
            th.printStackTrace();
            return null;
        }
    }

    @Override // o.gm6
    public qw7 a(String str, Intent intent) {
        Uri data;
        List<String> pathSegments;
        Bundle bundle;
        if (intent == null || (data = intent.getData()) == null || (pathSegments = data.getPathSegments()) == null || pathSegments.size() < 1 || !TextUtils.equals("list", pathSegments.get(0))) {
            return null;
        }
        String a2 = el.a(data);
        if (intent.getExtras() != null) {
            bundle = intent.getExtras();
        } else {
            bundle = new Bundle();
        }
        bundle.putString("url", a2);
        return new qw7(str, new PagerSlidingTabStrip.f(str), NetworkMixedListFragment.class, bundle);
    }

    public g80 b(int i, int i2, Class cls) {
        if (this.a.containsKey(Integer.valueOf(i))) {
            return this;
        }
        a aVar = new a();
        aVar.a = i2;
        aVar.b = cls;
        this.a.put(Integer.valueOf(i), aVar);
        return this;
    }

    @Override // o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        throw new RuntimeException("Not implemented");
    }

    @Override // o.wc3
    public int g2(int i) {
        a aVar = (a) this.a.get(Integer.valueOf(i));
        if (aVar == null) {
            return 0;
        }
        ProductionEnv.d("InflatePool", "card: " + i + ", resId: " + aVar.a);
        return aVar.a;
    }

    @Override // o.wc3
    public void F0(Activity activity) {
    }

    @Override // o.wc3
    public void B(List list, boolean z, String str) {
    }

    @Override // o.wc3
    public void X(Fragment fragment, List list, String str, String str2, String str3, String str4, String str5) {
    }
}
