package o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.Collections;
import java.util.List;
/* loaded from: classes4.dex */
public class yy6 extends qz6 implements ca3 {
    public final ImageView z;

    public yy6(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.z = (ImageView) view.findViewById(R.id.cover);
    }

    @Override // o.wu4
    public boolean S(Context context, wu4 wu4Var, Card card, String str) {
        Intent b;
        if (TextUtils.isEmpty(str) || (b = dq3.b(str)) == null) {
            return false;
        }
        if ("snaptube.intent.action.DOWNLOAD_ALL".equals(b.getAction())) {
            b.putExtra("from", Z());
        }
        return R(context, wu4Var, card, b);
    }

    @Override // o.qz6
    public List a1() {
        return Collections.emptyList();
    }

    public final /* synthetic */ dd8 f1(f70 f70Var) {
        f70Var.c((j24) this.d.get());
        return null;
    }

    @Override // o.qz6, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        d1(false);
    }

    public void o(Activity activity, ImageView imageView, View view, String str, Bitmap bitmap, final f70 f70Var) {
        ViewAnimatorHelper.n(imageView, view, str, bitmap, new tu2() { // from class: o.xy6
            @Override // o.tu2
            public final Object invoke() {
                dd8 f1;
                f1 = yy6.this.f1(f70Var);
                return f1;
            }
        });
    }

    public ImageView v() {
        return this.z;
    }
}
