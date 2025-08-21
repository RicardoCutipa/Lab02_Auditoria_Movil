package com.snaptube.player_guide.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
import o.bv8;
import o.cr3;
import o.nf1;
import o.u03;
/* loaded from: classes3.dex */
public final class a extends BaseGuideView {
    public static final C0384a g = new C0384a(null);
    public final u03 f;

    /* renamed from: com.snaptube.player_guide.view.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static final class C0384a {
        public C0384a() {
        }

        public /* synthetic */ C0384a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(PlayerGuideAdPos playerGuideAdPos, u03 u03Var) {
        super(playerGuideAdPos);
        cr3.f(playerGuideAdPos, AdFbPostKey.AD_POS);
        this.f = u03Var;
    }

    public static final void i(a aVar, View view) {
        Map map;
        cr3.f(aVar, "this$0");
        IPlayerGuide d = aVar.d();
        PlayerGuideAdPos c = aVar.c();
        u03 u03Var = aVar.f;
        if (u03Var != null) {
            map = u03Var.b();
        } else {
            map = null;
        }
        d.w(c, map);
        aVar.e("click");
    }

    public static final void j(ViewGroup viewGroup, View view, a aVar, View view2) {
        cr3.f(viewGroup, "$rootView");
        cr3.f(view, "$view");
        cr3.f(aVar, "this$0");
        viewGroup.removeView(view);
        u03 u03Var = aVar.f;
        if (u03Var != null) {
            u03Var.a();
        }
    }

    @Override // com.snaptube.player_guide.view.BaseGuideView
    public boolean f() {
        View view;
        u03 u03Var = this.f;
        if (u03Var != null) {
            view = u03Var.d();
        } else {
            view = null;
        }
        final ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup == null) {
            return false;
        }
        final View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_video_play_guide, viewGroup, false);
        cr3.e(inflate, "from(rootView.context)\n …y_guide, rootView, false)");
        View findViewWithTag = viewGroup.findViewWithTag("float_guide_view");
        String a = BaseGuideView.d.a();
        ProductionEnv.debugLog(a, "child view => " + findViewWithTag + " ");
        if (findViewWithTag != null || bv8.a(inflate)) {
            return true;
        }
        if (!d().k(c(), inflate, Boolean.TRUE)) {
            return false;
        }
        TextView textView = (TextView) inflate.findViewById(R.id.guide_cta);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: o.mn2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.snaptube.player_guide.view.a.i(com.snaptube.player_guide.view.a.this, view2);
                }
            });
        }
        ImageView imageView = (ImageView) inflate.findViewById(R.id.maybeLater);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.nn2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.snaptube.player_guide.view.a.j(viewGroup, inflate, this, view2);
                }
            });
        }
        inflate.setTag("float_guide_view");
        viewGroup.addView(inflate);
        e("show");
        return true;
    }
}
