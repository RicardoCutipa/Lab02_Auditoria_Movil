package o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.snaptube.ads_log_v2.R$id;
/* loaded from: classes3.dex */
public class pj3 extends jk3 {
    public Context j;
    public final String k;
    public final ImageView l;
    public final String m;

    public pj3(String str, ImageView imageView, String str2) {
        super(imageView);
        this.j = imageView.getContext();
        this.k = str;
        this.l = imageView;
        this.m = str2;
        imageView.setTag(R$id.image_url, str2);
    }

    @Override // o.jk3, o.ax7
    /* renamed from: A */
    public void i(Drawable drawable, d88 d88Var) {
        if (!TextUtils.isEmpty(this.m)) {
            e54.b().a(this.m);
        }
        super.i(drawable, d88Var);
    }

    @Override // o.jk3
    /* renamed from: B */
    public void y(Drawable drawable) {
        Object obj;
        try {
            obj = this.l.getTag(R$id.image_url);
        } catch (Exception unused) {
            obj = null;
        }
        if ((obj instanceof String) && TextUtils.equals((CharSequence) obj, this.m)) {
            this.l.setImageDrawable(drawable);
        }
    }
}
