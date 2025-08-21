package com.snaptube.downloader.logic;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.widget.FrameLayout;
import com.snaptube.downloader.data.DLGuideData;
import com.snaptube.downloader.data.LanguageString;
import com.snaptube.downloader.data.WindowConfig;
import com.snaptube.downloader.utils.DLGuideBanner;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import o.cr3;
import o.dd8;
import o.ew2;
import o.ho3;
import o.ka1;
import o.la1;
import o.nf1;
import o.tu2;
import o.zy2;
/* loaded from: classes3.dex */
public final class BannerDLGuide extends AbstractDLGuide {
    public static final a a = new a(null);
    public static int b;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public void a() {
        b++;
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public Intent c(Context context, Uri uri, String str, String str2) {
        cr3.f(context, "context");
        cr3.f(str, "packageName");
        return null;
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public int d() {
        return b;
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public String e() {
        return "banner";
    }

    public final void l(Context context, FrameLayout frameLayout) {
        WindowConfig windowConfig;
        if (context == null || frameLayout == null) {
            return;
        }
        DLGuideData M = Config.M();
        if (M != null) {
            windowConfig = M.getBanner();
        } else {
            windowConfig = null;
        }
        if (M != null && windowConfig != null) {
            if (ho3.k(context, M.getPackageName())) {
                frameLayout.setVisibility(8);
                return;
            } else if (Build.VERSION.SDK_INT < M.getMinSdkVersion()) {
                frameLayout.setVisibility(8);
                return;
            } else if (zy2.a(context) && zy2.b(context)) {
                if (!b(context, windowConfig.getVisibleRule())) {
                    frameLayout.setVisibility(8);
                    return;
                } else {
                    m(context, frameLayout, M, windowConfig);
                    return;
                }
            } else {
                frameLayout.setVisibility(8);
                return;
            }
        }
        frameLayout.setVisibility(8);
    }

    public final void m(final Context context, final FrameLayout frameLayout, final DLGuideData dLGuideData, WindowConfig windowConfig) {
        String str;
        String str2;
        final int type = windowConfig.getType();
        if (type != 3) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        la1.a("show", e(), type, currentTimeMillis);
        frameLayout.setVisibility(0);
        DLGuideBanner dLGuideBanner = (DLGuideBanner) frameLayout.findViewById(R.id.dl_guide_banner_view);
        if (dLGuideBanner == null) {
            dLGuideBanner = new DLGuideBanner(context, null, 0, 6, null);
            frameLayout.addView(dLGuideBanner);
        }
        DLGuideBanner dLGuideBanner2 = dLGuideBanner;
        tu2 tu2Var = new tu2() { // from class: com.snaptube.downloader.logic.BannerDLGuide$showBanner$launchGP$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m64invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m64invoke() {
                this.g(context, new ew2(DLGuideData.this, this.e(), Long.valueOf(currentTimeMillis), type, null, 16, null).a(), currentTimeMillis, type);
            }
        };
        LanguageString title = windowConfig.getTitle();
        String str3 = null;
        if (title != null) {
            str = title.get();
        } else {
            str = null;
        }
        DLGuideBanner h = dLGuideBanner2.h(str);
        LanguageString message = windowConfig.getMessage();
        if (message != null) {
            str2 = message.get();
        } else {
            str2 = null;
        }
        DLGuideBanner j = h.j(str2);
        LanguageString button = windowConfig.getButton();
        if (button != null) {
            str3 = button.get();
        }
        j.d(str3, tu2Var).i(dLGuideData.getIconUrl()).c(windowConfig.getBackgroundUrl()).f(new tu2() { // from class: com.snaptube.downloader.logic.BannerDLGuide$showBanner$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m63invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m63invoke() {
                frameLayout.setVisibility(8);
                ka1 ka1Var = ka1.a;
                ka1Var.a(context, this.e());
                ka1Var.e(context, this.e());
                this.a();
            }
        });
    }
}
