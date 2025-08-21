package o;

import android.text.TextUtils;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.AdapterResult;
import com.snaptube.dataadapter.model.Settings;
import com.snaptube.dataadapter.plugin.YouTubeCookieJar;
import java.util.concurrent.Callable;
/* loaded from: classes3.dex */
public class e89 {
    public IYouTubeDataAdapter a;

    /* loaded from: classes3.dex */
    public class a implements pu2 {
        public a() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public Settings call(AdapterResult adapterResult) {
            if (adapterResult != null) {
                return (Settings) adapterResult.getData();
            }
            return null;
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Callable {
        public b() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return e89.this.a.getSettings();
        }
    }

    /* loaded from: classes3.dex */
    public class c implements pu2 {
        public c() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public Settings call(AdapterResult adapterResult) {
            if (adapterResult != null) {
                return (Settings) adapterResult.getData();
            }
            return null;
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Callable {
        public final /* synthetic */ Settings a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ boolean e;

        public d(Settings settings, int i, String str, String str2, boolean z) {
            this.a = settings;
            this.b = i;
            this.c = str;
            this.d = str2;
            this.e = z;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            Settings settings = this.a;
            if (settings == null) {
                settings = e89.this.a.getSettings().getData();
            }
            if ((this.b & 1) != 0) {
                e89.this.a.updateSetting(settings.getLanguage().withValue(this.c));
            }
            if ((this.b & 2) != 0) {
                if (TextUtils.isEmpty(this.d)) {
                    YouTubeCookieJar.clearYoutubeCountrySetting();
                } else {
                    e89.this.a.updateSetting(settings.getCountry().withValue(this.d));
                }
            }
            if ((this.b & 4) != 0) {
                e89.this.a.updateSetting(settings.getSafetyMode().withValue(Boolean.valueOf(this.e)));
            }
            return e89.this.a.getSettings();
        }
    }

    public e89(IYouTubeDataAdapter iYouTubeDataAdapter) {
        this.a = iYouTubeDataAdapter;
    }

    public rx.c b() {
        return rx.c.K(new b()).x0(q18.c).S(new a());
    }

    public rx.c c(Settings settings, String str) {
        return f(settings, "", str, false, 2);
    }

    public rx.c d(Settings settings, String str) {
        return f(settings, str, "", false, 1);
    }

    public rx.c e(Settings settings, String str, String str2) {
        return f(settings, str, str2, false, 3);
    }

    public final rx.c f(Settings settings, String str, String str2, boolean z, int i) {
        return rx.c.K(new d(settings, i, str, str2, z)).x0(q18.c).S(new c());
    }
}
