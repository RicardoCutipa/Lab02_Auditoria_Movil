package com.snaptube.premium.mixed_list.view.card;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.trello.rxlifecycle.components.RxFragment;
import java.lang.ref.WeakReference;
import o.cr3;
import o.dd8;
import o.f70;
import o.j24;
import o.tu2;
import o.vc3;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public class YtbVideoAnimViewHolder extends YouTubeVideoCardViewHolder {
    public YtbVideoAnimViewHolder(@Nullable RxFragment rxFragment, @Nullable View view, @Nullable vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.O = (ImageView) this.itemView.findViewById(R.id.cover);
    }

    @Override // com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder, o.ca3
    public void o(Activity activity, ImageView imageView, View view, String str, Bitmap bitmap, final f70 f70Var) {
        cr3.f(activity, "activity");
        cr3.f(imageView, "startView");
        cr3.f(view, "endView");
        cr3.f(str, "coverUrl");
        cr3.f(f70Var, "downloadEvent");
        ViewAnimatorHelper.n(imageView, view, str, bitmap, new tu2() { // from class: com.snaptube.premium.mixed_list.view.card.YtbVideoAnimViewHolder$startDownloadAnim$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m154invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m154invoke() {
                WeakReference weakReference;
                f70 f70Var2 = f70.this;
                weakReference = this.d;
                f70Var2.c((j24) weakReference.get());
            }
        });
    }
}
