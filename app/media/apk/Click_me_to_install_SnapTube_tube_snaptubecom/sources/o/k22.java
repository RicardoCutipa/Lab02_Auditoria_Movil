package o;

import android.content.Intent;
import android.view.View;
import com.snaptube.premium.R;
import com.snaptube.premium.fragment.HomePageFragment;
import com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import javax.inject.Inject;
/* loaded from: classes4.dex */
public class k22 extends bw0 {
    @Inject
    ih3 y;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            k22.this.h.g(new ReportPropertyBuilder().setEventName("YouTubeAccount").setProperty("position_source", "youtube_channels").setAction("click_sign_in_button"));
            Intent intent = new Intent();
            intent.putExtra("phoenix.intent.extra.EXTRA_SELECT_DEFAULT_TAB", "https://snaptubeapp.com/list/youtube/channels");
            intent.putExtra("phoenix.intent.extra.EXTRA_SELECT_HOME_TAB", HomePageFragment.z3(BottomTabConfig.BOTTOM_TAB_TYPE_DOWNLOAD).getTitle());
            ga9.e(k22.this.V(), "channels_tab_login_entrance", "home_channels", intent);
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void m(k22 k22Var);
    }

    public k22(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        ((b) fb1.a(rxFragment.getContext())).m(this);
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        if (this.y.d()) {
            this.itemView.findViewById(R.id.no_item_found).setVisibility(0);
            this.itemView.findViewById(R.id.sign_in).setVisibility(8);
        } else {
            this.itemView.findViewById(R.id.no_item_found).setVisibility(8);
            this.itemView.findViewById(R.id.sign_in).setVisibility(0);
        }
        k3.c("channels_tab_login_entrance");
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        view.findViewById(R.id.sign_in).setOnClickListener(new a());
    }
}
