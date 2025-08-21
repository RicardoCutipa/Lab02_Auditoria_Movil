package o;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.phoenix.slog.SnapTubeLoggerManager;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.view.EventSimpleMaterialDesignDialog;
import com.wandoujia.base.view.c;
import o.ih3;
import o.mw4;
/* loaded from: classes3.dex */
public class o {
    public final Context a;
    public com.wandoujia.base.view.c b;
    public final EventSimpleMaterialDesignDialog.a c;
    public final View d;

    /* loaded from: classes3.dex */
    public class a implements mw4.b {
        public a() {
        }

        @Override // o.mw4.b
        public void a() {
            o.this.b.dismiss();
            o.this.d();
            SnapTubeLoggerManager.Instance.reportForce();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements DialogInterface.OnClickListener {
        public final /* synthetic */ StringBuilder a;

        public b(StringBuilder sb) {
            this.a = sb;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            String sb = this.a.toString();
            tt0.a(sb);
            ProductionEnv.d("AboutDialog", sb);
        }
    }

    public o(Context context, boolean z) {
        this.a = context;
        EventSimpleMaterialDesignDialog.a q = new EventSimpleMaterialDesignDialog.a(context).q(z);
        this.c = q;
        View a2 = a();
        this.d = a2;
        q.o(a2).h(R.string.dialog_close, null);
    }

    public static String b(Context context) {
        ih3.b c = tg8.a(context).c();
        if (c != null) {
            return c.getUserId();
        }
        return null;
    }

    public final View a() {
        View b2 = bv8.b(this.a, R.layout.about_dialog);
        ((TextView) b2.findViewById(R.id.copy_right_tv)).setText(this.a.getString(R.string.about_dialog_declaration, pd1.d()));
        return b2;
    }

    public void c() {
        this.b = this.c.p();
        new mw4((ImageView) this.d.findViewById(R.id.icon_image_view), new a());
        CheckSelfUpgradeManager.s(this.a, this.d, this.b, "MeAboutActivity");
    }

    public void d() {
        c.e eVar = new c.e(this.a);
        eVar.n("恭喜你，中得一颗彩蛋!!!");
        StringBuilder sb = new StringBuilder();
        sb.append("UDID: ");
        sb.append(eb8.g(this.a));
        sb.append("\n");
        sb.append("UID: ");
        sb.append(b(this.a));
        sb.append("\n");
        sb.append("手机制造商: ");
        sb.append(Build.MANUFACTURER);
        sb.append("\n");
        sb.append("手机品牌: ");
        sb.append(Build.BRAND);
        sb.append("\n");
        sb.append("手机型号: ");
        sb.append(Build.MODEL);
        sb.append("\n");
        sb.append("安卓版本: ");
        sb.append(Build.VERSION.SDK_INT);
        sb.append("\n");
        sb.append("Application Id: ");
        sb.append("com.snaptube.premium");
        sb.append("\n");
        sb.append("版本: ");
        sb.append(vv7.Q(this.a));
        sb.append(".");
        sb.append(vv7.P(this.a));
        sb.append("\n");
        sb.append("初始渠道: ");
        sb.append(Config.T());
        sb.append("\n");
        sb.append("渠道: ");
        sb.append(Config.u0());
        sb.append("\n");
        sb.append("插件版本: ");
        sb.append("\n");
        sb.append(PluginId.getPluginCurrentVersions().replace('|', '\n'));
        sb.append("FCM TokenID: ");
        sb.append(GlobalConfig.getFcmToken());
        sb.append("\n");
        sb.append("GMS Available: ");
        sb.append(je2.a(this.a));
        sb.append("\n");
        sb.append("Random Id: ");
        sb.append(Config.q4());
        sb.append("\n");
        sb.append("shine enable: ");
        sb.append(Config.s3());
        sb.append("\n");
        sb.append("region : ");
        sb.append(i56.c(this.a));
        sb.append("\n");
        sb.append("RandomId: ");
        sb.append(Config.x1());
        sb.append("\n");
        sb.append("ApkComment: ");
        sb.append(fm.d(this.a));
        eVar.g(sb.toString()).l("复制到剪贴板", new b(sb)).i("取消", null).p();
    }
}
