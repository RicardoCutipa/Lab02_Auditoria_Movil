package o;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.dialog.ChooseSocialMediaDialog;
import com.snaptube.util.ProductionEnv;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class vj4 {
    public List a = new ArrayList(3);
    public Context b;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ ChooseSocialMediaDialog.b a;

        public a(ChooseSocialMediaDialog.b bVar) {
            this.a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent parseUri;
            try {
                if (!TextUtils.isEmpty(this.a.f)) {
                    try {
                        parseUri = Intent.parseUri(this.a.f, 1);
                    } catch (URISyntaxException e) {
                        ProductionEnv.throwExceptForDebugging(e);
                    }
                    if (parseUri != null || !e7.j(vj4.this.b, parseUri)) {
                        parseUri = new Intent("android.intent.action.VIEW", Uri.parse(this.a.g));
                    }
                    NavigationManager.q1(vj4.this.b, parseUri);
                    return;
                }
                NavigationManager.q1(vj4.this.b, parseUri);
                return;
            } catch (Exception e2) {
                ProductionEnv.throwExceptForDebugging(e2);
                return;
            }
            parseUri = null;
            if (parseUri != null) {
            }
            parseUri = new Intent("android.intent.action.VIEW", Uri.parse(this.a.g));
        }
    }

    public final void b(ChooseSocialMediaDialog.b bVar, ImageView imageView) {
        if (bVar != null && imageView != null) {
            if (!bVar.a) {
                imageView.setEnabled(false);
                imageView.setVisibility(8);
                return;
            }
            ib8.b(imageView, 10);
            lj3.b(imageView).u(bVar.e).w(R.color.bg).q(imageView);
            imageView.setOnClickListener(new a(bVar));
        }
    }

    public void c(View view) {
        this.b = view.getContext();
        List a2 = uj4.a(view.getContext());
        this.a = a2;
        b((ChooseSocialMediaDialog.b) a2.get(0), (ImageView) view.findViewById(R.id.vg_platform_icon_one));
        b((ChooseSocialMediaDialog.b) this.a.get(1), (ImageView) view.findViewById(R.id.vg_platform_icon_two));
        b((ChooseSocialMediaDialog.b) this.a.get(2), (ImageView) view.findViewById(R.id.vg_platform_icon_three));
    }
}
