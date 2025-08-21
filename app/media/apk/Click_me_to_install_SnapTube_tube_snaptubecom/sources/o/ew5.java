package o;

import android.view.View;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.R$id;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.R$string;
import com.wandoujia.em.common.protomodel.Card;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public class ew5 extends bw0 {
    public final View y;
    public TextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew5(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.y = view;
    }

    public static final void a1(ew5 ew5Var, View view, View view2) {
        cr3.f(ew5Var, "this$0");
        cr3.c(view2);
        Object tag = view2.getTag();
        if (tag != null && (tag instanceof h4)) {
            cr3.c(view);
            ew5Var.S(view.getContext(), ew5Var, ew5Var.r, ((h4) tag).a);
            ew5Var.d1();
        }
    }

    public final View b1() {
        View findViewById = this.y.findViewById(R$id.download_all_button);
        cr3.e(findViewById, "view.findViewById(R.id.download_all_button)");
        return findViewById;
    }

    public final void d1() {
        String Y = Y(this.r);
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click").setProperty("action", "one_click_download").setProperty("position_source", Y);
        reportPropertyBuilder.reportEvent();
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        if (this.z != null) {
            String h = ri0.h(card, 20039);
            String h2 = ri0.h(card, 20037);
            if ((h != null && h.length() != 0) || (h2 != null && h2.length() != 0)) {
                if (h != null && h.length() != 0 && h2 != null && h2.length() != 0) {
                    zp7 zp7Var = zp7.a;
                    String string = this.y.getContext().getString(R$string.playlist_info);
                    cr3.e(string, "view.context.getString(c…e.R.string.playlist_info)");
                    h = String.format(string, Arrays.copyOf(new Object[]{h, h2}, 2));
                    cr3.e(h, "format(format, *args)");
                } else if (h == null || h.length() == 0) {
                    h = h2;
                }
            } else {
                h = "";
            }
            TextView textView = this.z;
            cr3.c(textView);
            textView.setText(h);
        }
    }

    @Override // o.bw0, o.xc3
    public void s(int i, final View view) {
        TextView textView;
        super.s(i, view);
        b1().setOnClickListener(new View.OnClickListener() { // from class: o.dw5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ew5.a1(ew5.this, view, view2);
            }
        });
        if (view != null) {
            textView = (TextView) view.findViewById(R$id.videos);
        } else {
            textView = null;
        }
        this.z = textView;
    }
}
