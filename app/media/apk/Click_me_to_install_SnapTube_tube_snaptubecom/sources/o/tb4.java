package o;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.premium.R;
import com.snaptube.premium.fragment.HomePageFragment;
import com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import javax.inject.Inject;
/* loaded from: classes4.dex */
public class tb4 extends wu4 {
    @Inject
    ih3 m;
    public View n;

    /* renamed from: o  reason: collision with root package name */
    public TextView f656o;
    public ImageView p;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            tb4.this.h.g(new ReportPropertyBuilder().setEventName("YouTubeAccount").setProperty("position_source", "youtube_sub").setAction("click_sign_in_button"));
            Intent intent = new Intent();
            intent.putExtra("phoenix.intent.extra.EXTRA_SELECT_DEFAULT_TAB", "https://snaptubeapp.com/list/youtube/subscription");
            intent.putExtra("phoenix.intent.extra.EXTRA_SELECT_HOME_TAB", HomePageFragment.z3(BottomTabConfig.BOTTOM_TAB_TYPE_DOWNLOAD).getTitle());
            ga9.e(tb4.this.V(), "sub_tab_login_entrance", "tab_subscription_page", intent);
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void j(tb4 tb4Var);
    }

    public tb4(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        ((b) fb1.a(rxFragment.getContext())).j(this);
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        this.n.setOnClickListener(new a());
        k3.c("sub_tab_login_entrance");
    }

    @Override // o.xc3
    public void s(int i, View view) {
        this.n = view.findViewById(R.id.sign_in);
        this.f656o = (TextView) view.findViewById(R.id.sign_in_hint);
        this.p = (ImageView) view.findViewById(R.id.photo_nothing);
        this.f656o.setText(R.string.youtube_hint_logout_subscription);
        this.p.setImageResource(R.drawable.ic_empty_no_video);
    }
}
