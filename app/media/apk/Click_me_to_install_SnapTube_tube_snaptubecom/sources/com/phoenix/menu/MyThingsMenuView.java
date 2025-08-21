package com.phoenix.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.phoenix.menu.a;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.mything.MyThingItem;
import com.snaptube.premium.views.SuperscriptIconTab;
import o.bv8;
import o.ik3;
import o.jk1;
import o.v45;
/* loaded from: classes3.dex */
public class MyThingsMenuView extends SuperscriptIconTab {
    public a.j q;
    public MyThingItem r;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NavigationManager.h0(MyThingsMenuView.this.getContext());
            Config.B6(0);
            MyThingsMenuView.this.d();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements a.j {
        @Override // com.phoenix.menu.a.j
        public void onDataChanged() {
            MyThingsMenuView.this.q();
        }

        public b() {
        }
    }

    public MyThingsMenuView(Context context) {
        super(context);
        this.r = MyThingItem.DOWNLOAD;
    }

    public static MyThingsMenuView p(ViewGroup viewGroup) {
        return (MyThingsMenuView) bv8.c(viewGroup, R.layout.aa_menu_message);
    }

    @Override // com.snaptube.premium.views.SuperscriptIconTab
    public FrameLayout.LayoutParams c() {
        int b2 = jk1.b(getContext(), 24);
        FrameLayout.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = b2;
        generateDefaultLayoutParams.height = b2;
        generateDefaultLayoutParams.gravity = 17;
        return generateDefaultLayoutParams;
    }

    @Override // com.snaptube.premium.views.SuperscriptIconTab
    public void m() {
        if (v45.b(getContext())) {
            this.h.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_download_white_circle));
            this.i.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_download_arrow_white));
            return;
        }
        this.h.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_download_black_circle));
        this.i.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_myfile_arrow_dark));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.q = new b();
        super.setOnClickListener(new a());
        com.phoenix.menu.a.r().u(this.q);
        q();
    }

    public final void q() {
        if (com.phoenix.menu.a.r().q() > 0) {
            k();
        } else {
            l();
            ik3.b(this.h, R.drawable.ic_myfiles, R.color.content_main);
        }
        int s = com.phoenix.menu.a.r().s();
        if (s > 0) {
            j(s);
        } else {
            d();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        throw new UnsupportedOperationException("Do you want to call the setTargetMythingItem method?");
    }

    public MyThingsMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = MyThingItem.DOWNLOAD;
    }
}
