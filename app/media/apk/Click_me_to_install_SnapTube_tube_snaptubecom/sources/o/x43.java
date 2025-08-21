package o;

import android.os.Handler;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.LaunchLogger;
import o.x43;
/* loaded from: classes4.dex */
public final class x43 {
    public static final x43 a = new x43();
    public static boolean b = true;

    /* loaded from: classes4.dex */
    public static final class a extends ViewPager.l {
        public final /* synthetic */ ViewPager a;

        public a(ViewPager viewPager) {
            this.a = viewPager;
        }

        public static final void b(ViewPager viewPager, a aVar) {
            cr3.f(viewPager, "$viewPager");
            cr3.f(aVar, "this$0");
            if (ViewCompat.isAttachedToWindow(viewPager)) {
                viewPager.removeOnPageChangeListener(aVar);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.l, androidx.viewpager.widget.ViewPager.i
        public void onPageSelected(int i) {
            if (x43.b && i != 0) {
                x43.b = false;
                Handler handler = q18.a;
                final ViewPager viewPager = this.a;
                handler.post(new Runnable() { // from class: o.w43
                    @Override // java.lang.Runnable
                    public final void run() {
                        x43.a.b(ViewPager.this, this);
                    }
                });
                LaunchLogger launchLogger = PhoenixApplication.E;
                launchLogger.K("homeSwitchFirstTab");
                launchLogger.j("homeSwitchFirstTab");
                launchLogger.C("homeSwitchFirstTab");
            }
        }
    }

    public static final void c() {
        LaunchLogger launchLogger = PhoenixApplication.E;
        launchLogger.j("homePageOnViewCreated");
        launchLogger.C("homePageOnViewCreated");
    }

    public static final void d(ViewPager viewPager) {
        cr3.f(viewPager, "viewPager");
        viewPager.addOnPageChangeListener(new a(viewPager));
    }

    public static final void e() {
        PhoenixApplication.E.K("homePageOnViewCreated");
    }

    public static final void f() {
        LaunchLogger launchLogger = PhoenixApplication.E;
        launchLogger.K("homePageOnCreate");
        launchLogger.j("homePageOnCreate");
        launchLogger.C("homePageOnCreate");
    }
}
