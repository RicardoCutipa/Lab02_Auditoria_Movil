package o;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.snaptube.ads.R$id;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.ym7;
/* loaded from: classes3.dex */
public abstract class o1 {
    public static boolean i = true;
    public final Activity a;
    public final View b;
    public final ViewGroup c;
    public boolean d = false;
    public ym7.b e;
    public String f;
    public b g;
    public final View.OnClickListener h;

    /* loaded from: classes3.dex */
    public interface b extends kk7 {
        void a();

        void i();

        void j();

        void k();
    }

    public o1(Activity activity) {
        a aVar = new a();
        this.h = aVar;
        this.a = activity;
        View findViewById = activity.findViewById(R$id.ad_splash_cover);
        this.b = findViewById;
        findViewById.setOnClickListener(aVar);
        this.c = (ViewGroup) activity.findViewById(R$id.ad_splash_container);
    }

    public void a() {
        this.b.setVisibility(8);
    }

    public final ym7.b b(String str) {
        if (this.e == null) {
            this.e = ym7.c(str);
        }
        return this.e;
    }

    public void c(boolean z) {
        this.d = z;
    }

    public boolean d(String str, PubnativeAdModel pubnativeAdModel, b bVar) {
        this.f = str;
        this.g = bVar;
        return f(str);
    }

    public void e() {
        this.b.setVisibility(0);
    }

    public abstract boolean f(String str);

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }
}
