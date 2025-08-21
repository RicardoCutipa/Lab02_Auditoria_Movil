package com.snaptube.premium.campaign.floating;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bumptech.glide.a;
import com.snaptube.premium.R;
import com.snaptube.premium.campaign.floating.ScreenShotFloatingView;
import com.snaptube.premium.campaign.floating.base.BaseFloatingView;
import o.xi6;
/* loaded from: classes4.dex */
public class ScreenShotFloatingView extends BaseFloatingView {
    public final ImageView b;

    public ScreenShotFloatingView(@NonNull Context context) {
        super(context, null);
        View.inflate(context, R.layout.floating_share_view, this);
        ImageView imageView = (ImageView) findViewById(R.id.iv_screen);
        this.b = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.iv_background_back);
        a.v(context).y("").a(xi6.C0(R.drawable.ic_share)).H0((ImageView) findViewById(R.id.iv_share_icon));
        findViewById(R.id.vg_share_content).setClickable(false);
        imageView.setClickable(true);
        imageView2.setClickable(true);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: o.kv6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScreenShotFloatingView.this.a(view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: o.lv6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScreenShotFloatingView.this.a(view);
            }
        });
    }

    @Override // com.snaptube.premium.campaign.floating.base.BaseFloatingView
    public FrameLayout.LayoutParams getParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        layoutParams.gravity = 8388629;
        layoutParams.setMargins(0, layoutParams.topMargin, layoutParams.rightMargin, 56);
        return layoutParams;
    }

    @Override // com.snaptube.premium.campaign.floating.base.BaseFloatingView
    public void setImage(String str) {
        a.v(getContext()).y(str).H0(this.b);
    }
}
