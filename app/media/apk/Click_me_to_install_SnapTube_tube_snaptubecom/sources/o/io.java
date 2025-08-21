package o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app_guide_tnb.AppGuideInfo;
import com.snaptube.premium.configs.Config;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public final class io {
    public AppGuideInfo a;
    public FrameLayout b;
    public ArrayList c = new ArrayList();
    public jo d;
    public ImageView e;
    public TextView f;
    public TextView g;

    public static final void j(io ioVar, View view) {
        cr3.f(ioVar, "this$0");
        cr3.e(view, "v");
        ioVar.m(view);
    }

    public static final void k(io ioVar, View view) {
        cr3.f(ioVar, "this$0");
        cr3.e(view, "v");
        ioVar.l(view);
    }

    public final void c(AppGuideInfo appGuideInfo, View view) {
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.share_ad_area);
        if (frameLayout.getChildCount() == 0) {
            frameLayout.addView(LayoutInflater.from(view.getContext()).inflate(R.layout.share_popup_for_app_guide, (ViewGroup) frameLayout, false));
        }
        this.b = frameLayout;
        cr3.e(frameLayout, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        i(frameLayout);
        String imgIcon = appGuideInfo.getImgIcon();
        if (imgIcon.length() != 0) {
            hj3.f(g(), imgIcon);
        }
        f().setText(appGuideInfo.getTextTitle());
        h().setText(appGuideInfo.getBtnInstall());
        jo joVar = this.d;
        if (joVar != null) {
            joVar.c();
        }
    }

    public final void d(View view, String str) {
        cr3.f(view, "contentView");
        AppGuideInfo e = e(str);
        if (e == null) {
            return;
        }
        this.c.addAll(fo.a.a(e));
        this.d = new jo(e, "share_popup");
        this.a = e;
        c(e, view);
    }

    public final AppGuideInfo e(String str) {
        AppGuideInfo appGuideInfo = (AppGuideInfo) e03.a().k(Config.n("key.app_guide_tnb_share"), AppGuideInfo.class);
        if (appGuideInfo != null && appGuideInfo.getEnable()) {
            try {
                if (!Pattern.compile(appGuideInfo.getRegex()).matcher(str).find() || !(!wq7.A(appGuideInfo.getPackageName())) || ho3.k(PhoenixApplication.y(), appGuideInfo.getPackageName()) || Config.V2(appGuideInfo.getPackageName())) {
                    return null;
                }
                return appGuideInfo;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public final TextView f() {
        TextView textView = this.f;
        if (textView != null) {
            return textView;
        }
        cr3.w("appGuideTitle");
        return null;
    }

    public final ImageView g() {
        ImageView imageView = this.e;
        if (imageView != null) {
            return imageView;
        }
        cr3.w("appIcon");
        return null;
    }

    public final TextView h() {
        TextView textView = this.g;
        if (textView != null) {
            return textView;
        }
        cr3.w("btnInstall");
        return null;
    }

    public final void i(View view) {
        View findViewById = view.findViewById(R.id.app_icon);
        cr3.e(findViewById, "view.findViewById(R.id.app_icon)");
        o((ImageView) findViewById);
        View findViewById2 = view.findViewById(R.id.share_app_guide_ad);
        cr3.e(findViewById2, "view.findViewById(R.id.share_app_guide_ad)");
        n((TextView) findViewById2);
        View findViewById3 = view.findViewById(R.id.btn_install);
        cr3.e(findViewById3, "view.findViewById(R.id.btn_install)");
        p((TextView) findViewById3);
        f().setOnClickListener(new View.OnClickListener() { // from class: o.go
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                io.j(io.this, view2);
            }
        });
        view.findViewById(R.id.close).setOnClickListener(new View.OnClickListener() { // from class: o.ho
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                io.k(io.this, view2);
            }
        });
    }

    public final void l(View view) {
        String packageName;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        AppGuideInfo appGuideInfo = this.a;
        if (appGuideInfo != null && (packageName = appGuideInfo.getPackageName()) != null) {
            Config.i5(packageName);
        }
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        jo joVar = this.d;
        if (joVar != null) {
            joVar.d();
        }
    }

    public final void m(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        AppGuideInfo appGuideInfo = this.a;
        if (appGuideInfo == null) {
            return;
        }
        Iterator it2 = this.c.iterator();
        while (it2.hasNext()) {
            Context context = view.getContext();
            cr3.e(context, "view.context");
            if (((u83) it2.next()).a(appGuideInfo, context)) {
                jo joVar = this.d;
                if (joVar != null) {
                    joVar.b();
                    return;
                }
                return;
            }
        }
    }

    public final void n(TextView textView) {
        cr3.f(textView, "<set-?>");
        this.f = textView;
    }

    public final void o(ImageView imageView) {
        cr3.f(imageView, "<set-?>");
        this.e = imageView;
    }

    public final void p(TextView textView) {
        cr3.f(textView, "<set-?>");
        this.g = textView;
    }
}
