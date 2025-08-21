package o;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.R$menu;
import com.snaptube.mixed_list.fragment.NetworkMixedListFragment;
import com.snaptube.mixed_list.util.IntentDecoder;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
/* loaded from: classes3.dex */
public class km8 extends kq4 implements la3 {
    public VideoDetailInfo C;
    public tl8 D;
    public boolean E;
    public long F;
    public long G;

    public km8(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.E = false;
        l1(true);
        this.D = new tl8(V(), rxFragment);
    }

    private void p1() {
        CardAnnotation s0 = s0(20034);
        CardAnnotation s02 = s0(20035);
        if (s0 != null && s02 != null && s0.longValue.longValue() >= 0 && s02.longValue.longValue() > s0.longValue.longValue()) {
            this.F = s0.longValue.longValue();
            this.G = s02.longValue.longValue();
        }
    }

    @Override // o.kq4
    public int b1() {
        int intValue = this.r.cardId.intValue();
        if (intValue != 1001 && intValue != 1159) {
            return R$menu.more_details_menu;
        }
        return R$menu.details_menu;
    }

    @Override // o.kq4
    public boolean h1(View view, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R$id.action_not_interested) {
            y55.d(this.r, view);
            return true;
        } else if (itemId == R$id.action_report) {
            Intent b = dq3.b(this.r.action);
            if (b == null) {
                return false;
            }
            Uri data = b.getData();
            String queryParameter = data.getQueryParameter("url");
            String queryParameter2 = data.getQueryParameter(IntentUtil.SERVER_TAG);
            String stringExtra = b.getStringExtra(IntentUtil.POS);
            String stringExtra2 = b.getStringExtra("report_meta");
            Bundle bundle = new Bundle();
            if (queryParameter == null) {
                queryParameter = "";
            }
            bundle.putString("videoUrl", queryParameter);
            if (stringExtra == null) {
                stringExtra = "";
            }
            bundle.putString(IntentUtil.POS, stringExtra);
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            bundle.putString(IntentUtil.SERVER_TAG, queryParameter2);
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            bundle.putString("report_meta", stringExtra2);
            bundle.putInt("video_url_hashcode", ri0.F(this.r));
            Intent intent = new Intent("snaptube.intent.action.VIDEO_FEEDBACK");
            intent.putExtras(bundle);
            R(W().getActivity(), this, this.r, intent);
            return true;
        } else if (itemId == R$id.action_download) {
            x();
            return true;
        } else {
            return super.h1(view, menuItem);
        }
    }

    @Override // o.bw0, o.uh3
    public void i() {
        rx.c j2;
        super.i();
        if (!(W() instanceof xe3) || this.E || (j2 = ((xe3) W()).j2(this.C)) == null) {
            return;
        }
        j2.s0(u4.a(), new f90());
        this.E = true;
    }

    @Override // o.kq4, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        this.C = IntentDecoder.b(card);
        super.m(card);
        p1();
        this.E = false;
        l1(!ri0.e(card, 20085));
    }

    public void o1(Intent intent) {
        if (intent.getData() == null || intent.getData().getPath() == null || !(W() instanceof NetworkMixedListFragment) || !intent.getData().getPath().equals("/list/video/sync") || getAdapterPosition() == -1) {
            return;
        }
        String c = zt7.c((NetworkMixedListFragment) this.d.get(), getAdapterPosition());
        ((ug3) this.d.get()).X0(c);
        intent.putExtra("key.sync_list.detail", c);
        intent.putExtra("url", ((NetworkMixedListFragment) this.d.get()).m());
    }

    @Override // o.bw0, android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.D.h(this.C, PlayerGuideAdPos.IMMERSIVE_PLAYABLE_PLAY)) {
            return;
        }
        super.onClick(view);
    }

    @Override // o.bw0
    public Intent y0(Intent intent) {
        boolean z;
        o1(intent);
        intent.putExtra("start_position", this.F);
        intent.putExtra("end_position", this.G);
        CardAnnotation c = ri0.c(this.r, 20036);
        CardAnnotation c2 = ri0.c(this.r, 20009);
        CardAnnotation c3 = ri0.c(this.r, 10009);
        if (c != null && !TextUtils.isEmpty(c.stringValue)) {
            intent.putExtra("playlist_video_count", c.stringValue);
        }
        if (c2 != null && !TextUtils.isEmpty(c2.stringValue)) {
            intent.putExtra("share_channel", c2.stringValue);
        }
        if (c3 != null) {
            if (c3.intValue.intValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            intent.putExtra("key.isFavorited", z);
        }
        intent.putExtra("video_url_hashcode", ri0.F(this.r));
        return super.y0(intent);
    }
}
