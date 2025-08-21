package o;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.snaptube.premium.R;
import com.snaptube.premium.whatsapp.WaStatusHelpPopupFragment;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class b29 extends wu4 {
    public final TextView m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b29(@NotNull final RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, "itemView");
        cr3.f(vc3Var, "actionListener");
        View findViewById = view.findViewById(R.id.tv_content);
        cr3.e(findViewById, "itemView.findViewById(R.id.tv_content)");
        this.m = (TextView) findViewById;
        view.setOnClickListener(new View.OnClickListener() { // from class: o.a29
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                b29.g0(RxFragment.this, view2);
            }
        });
    }

    public static final void g0(RxFragment rxFragment, View view) {
        cr3.f(rxFragment, "$fragment");
        WaStatusHelpPopupFragment.a aVar = WaStatusHelpPopupFragment.s;
        FragmentManager parentFragmentManager = rxFragment.getParentFragmentManager();
        cr3.e(parentFragmentManager, "fragment.parentFragmentManager");
        aVar.a(parentFragmentManager, "wa_update_bar");
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        String string = V().getString(R.string.whatsapp);
        cr3.e(string, "context.getString(com.wa…a.base.R.string.whatsapp)");
        TextView textView = this.m;
        zp7 zp7Var = zp7.a;
        String string2 = V().getString(R.string.view_status_in_whatsapp_to_update);
        cr3.e(string2, "context.getString(\n     …hatsapp_to_update\n      )");
        String format = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        cr3.e(format, "format(...)");
        textView.setText(format);
    }

    @Override // o.xc3
    public void s(int i, View view) {
    }
}
