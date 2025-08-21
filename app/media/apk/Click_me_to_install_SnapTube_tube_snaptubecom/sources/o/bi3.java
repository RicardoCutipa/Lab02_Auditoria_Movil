package o;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import com.snaptube.downloader.data.DLGuideData;
import com.snaptube.downloader.logic.AbstractDLGuide;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.VideoWebViewActivity;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes3.dex */
public final class bi3 extends AbstractDLGuide {
    public static final void n(VideoWebViewActivity videoWebViewActivity, bi3 bi3Var, Context context, DLGuideData dLGuideData, long j, View view) {
        Uri uri;
        cr3.f(videoWebViewActivity, "$container");
        cr3.f(bi3Var, "this$0");
        cr3.f(context, "$context");
        cr3.f(dLGuideData, "$guideData");
        try {
            uri = Uri.parse(videoWebViewActivity.L0());
        } catch (Exception e) {
            ProductionEnv.logException("DownloaderGuide", e);
            uri = null;
        }
        if (!bi3Var.k(context, uri, dLGuideData.getBootablePackages()) && zy2.a(context) && zy2.b(context)) {
            bi3Var.g(context, new ew2(dLGuideData, bi3Var.e(), Long.valueOf(j), 0, bi3Var.c(context, uri, dLGuideData.getPackageName(), "gp_install")).a(), j, 0);
        }
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public Intent c(Context context, Uri uri, String str, String str2) {
        cr3.f(context, "context");
        cr3.f(str, "packageName");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.putExtra("key_start_from", str2);
        intent.setData(uri);
        intent.setPackage(str);
        return intent;
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public int d() {
        return 0;
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public String e() {
        return "icon";
    }

    public final void m(final Context context, final VideoWebViewActivity videoWebViewActivity, Menu menu) {
        cr3.f(context, "context");
        cr3.f(videoWebViewActivity, "container");
        cr3.f(menu, "menu");
        final DLGuideData M = Config.M();
        if (M != null && Build.VERSION.SDK_INT >= M.getMinSdkVersion() && M.getBrowser() != null) {
            final long currentTimeMillis = System.currentTimeMillis();
            la1.a("show", e(), 0, currentTimeMillis);
            ImageView imageView = new ImageView(context);
            MenuItem add = menu.add(0, R.id.menu_guide_downloader, 0, M.getPackageName());
            add.setActionView(imageView);
            add.setShowAsAction(2);
            com.bumptech.glide.a.v(context).y(M.getIconUrl()).a(((xi6) new xi6().e0(R.drawable.ic_downloaded_popup_larkbrowser)).c0(jk1.a(context, 30.0f))).H0(imageView);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.ai3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    bi3.n(VideoWebViewActivity.this, this, context, M, currentTimeMillis, view);
                }
            });
        }
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public void a() {
    }
}
