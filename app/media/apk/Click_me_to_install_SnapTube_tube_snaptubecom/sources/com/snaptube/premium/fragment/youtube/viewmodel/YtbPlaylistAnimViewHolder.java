package com.snaptube.premium.fragment.youtube.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.lang.ref.WeakReference;
import o.ca3;
import o.cr3;
import o.dd8;
import o.dq3;
import o.f70;
import o.j24;
import o.kq4;
import o.tu2;
import o.vc3;
import o.wu4;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class YtbPlaylistAnimViewHolder extends kq4 implements ca3 {
    public final ImageView C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YtbPlaylistAnimViewHolder(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        View findViewById = view.findViewById(R.id.cover);
        cr3.e(findViewById, "view.findViewById(R.id.cover)");
        this.C = (ImageView) findViewById;
    }

    @Override // o.wu4
    public boolean S(Context context, wu4 wu4Var, Card card, String str) {
        Intent b;
        if (TextUtils.isEmpty(str) || (b = dq3.b(str)) == null) {
            return false;
        }
        if (cr3.a("snaptube.intent.action.DOWNLOAD_ALL", b.getAction())) {
            b.putExtra("from", Z());
        }
        return R(context, wu4Var, card, b);
    }

    @Override // o.ca3
    public void o(Activity activity, ImageView imageView, View view, String str, Bitmap bitmap, final f70 f70Var) {
        cr3.f(activity, "activity");
        cr3.f(imageView, "startView");
        cr3.f(view, "endView");
        cr3.f(str, "coverUrl");
        cr3.f(f70Var, "downloadEvent");
        ViewAnimatorHelper.n(imageView, view, str, bitmap, new tu2() { // from class: com.snaptube.premium.fragment.youtube.viewmodel.YtbPlaylistAnimViewHolder$startDownloadAnim$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m135invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m135invoke() {
                WeakReference weakReference;
                f70 f70Var2 = f70.this;
                weakReference = this.d;
                f70Var2.c((j24) weakReference.get());
            }
        });
    }

    @Override // o.ca3
    public ImageView v() {
        return this.C;
    }
}
