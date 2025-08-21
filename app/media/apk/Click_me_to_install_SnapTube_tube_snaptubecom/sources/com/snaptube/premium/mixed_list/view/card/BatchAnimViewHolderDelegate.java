package com.snaptube.premium.mixed_list.view.card;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import java.lang.ref.WeakReference;
import o.ca3;
import o.cr3;
import o.dd8;
import o.f70;
import o.j24;
import o.nf1;
import o.tu2;
/* loaded from: classes4.dex */
public final class BatchAnimViewHolderDelegate implements ca3 {
    public final View a;
    public final int b;
    public final WeakReference c;

    public BatchAnimViewHolderDelegate(j24 j24Var, View view, int i) {
        cr3.f(j24Var, "lifecycleOwner");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.a = view;
        this.b = i;
        this.c = new WeakReference(j24Var);
    }

    @Override // o.ca3
    public void o(Activity activity, ImageView imageView, View view, String str, Bitmap bitmap, final f70 f70Var) {
        cr3.f(activity, "activity");
        cr3.f(imageView, "startView");
        cr3.f(view, "endView");
        cr3.f(str, "coverUrl");
        cr3.f(f70Var, "downloadEvent");
        ViewAnimatorHelper.n(imageView, view, str, bitmap, new tu2() { // from class: com.snaptube.premium.mixed_list.view.card.BatchAnimViewHolderDelegate$startDownloadAnim$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m149invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m149invoke() {
                WeakReference weakReference;
                f70 f70Var2 = f70.this;
                weakReference = this.c;
                f70Var2.c((j24) weakReference.get());
            }
        });
    }

    @Override // o.ca3
    public ImageView v() {
        return (ImageView) this.a.findViewById(this.b);
    }

    public /* synthetic */ BatchAnimViewHolderDelegate(j24 j24Var, View view, int i, int i2, nf1 nf1Var) {
        this(j24Var, view, (i2 & 4) != 0 ? R.id.cover : i);
    }
}
