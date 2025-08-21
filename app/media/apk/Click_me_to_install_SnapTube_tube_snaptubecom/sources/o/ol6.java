package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.sites.Youtube;
import com.snaptube.extractor.pluginlib.youtube.ClientConfig;
import com.snaptube.extractor.pluginlib.youtube.Parser;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public class ol6 implements qf3 {
    public final Context a;

    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ClientConfig.values().length];
            a = iArr;
            try {
                iArr[ClientConfig.YOUTUBEWEB_HTML_MOBILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ClientConfig.YOUTUBEWEB_HTML_PC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ol6(Context context) {
        this.a = context;
    }

    public static boolean c(String str) {
        return !TextUtils.isEmpty(hb9.i(str, "rc_rgm_st"));
    }

    public static boolean d(String str) {
        ClientConfig config = ClientConfig.getConfig(str);
        if (config == null) {
            return false;
        }
        int i = a.a[config.ordinal()];
        if (i != 1 && i != 2) {
            return false;
        }
        return true;
    }

    @Override // o.qf3
    public void a(PageContext pageContext, List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Youtube.b bVar = (Youtube.b) it2.next();
            if (d(bVar.a()) && om2.t(bVar.b())) {
                e(om2.n(pageContext, pageContext.c("from_player")), c(pageContext.j()), hb9.H(pageContext.j()));
                return;
            }
        }
    }

    public boolean b(String str) {
        return Parser.isCookieValid(p73.a(str, this.a));
    }

    public void e(boolean z, boolean z2, String str) {
        String format = String.format("%s%s&%s=%s", "https://m.youtube.com/watch?v=", str, "rc_rgm_st", Long.valueOf(System.currentTimeMillis()));
        boolean b = b(format);
        if (z && !z2 && !b) {
            om2.z(this.a, "youtube", format);
        }
    }
}
