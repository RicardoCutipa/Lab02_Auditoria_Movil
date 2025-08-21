package o;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.dayuwuxian.clean.R$color;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.ui.base.BaseCleanFragment;
import com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate;
import com.dayuwuxian.clean.ui.widget.ArcProgress;
import com.dayuwuxian.clean.util.AppUtil;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.ui.library.R$drawable;
import com.wandoujia.base.R$string;
import java.math.BigDecimal;
import kotlin.Pair;
/* loaded from: classes2.dex */
public class jq0 extends BaseCleanHomeFragmentDelegate implements View.OnClickListener {
    public TextView A;
    public TextView B;
    public TextView C;
    public ObjectAnimator D;
    public TextView E;
    public View F;
    public BaseCleanFragment t;
    public ArcProgress u;
    public TextView v;
    public TextView w;
    public ViewGroup x;
    public TextView y;
    public TextView z;

    public jq0(BaseCleanFragment baseCleanFragment) {
        super(baseCleanFragment);
        this.t = baseCleanFragment;
    }

    public final /* synthetic */ void A0(Integer num) {
        if (num.intValue() > 0) {
            this.B.setText(String.format(AppUtil.L(R$string.clean_manager_count), num));
        } else {
            this.B.setText("");
        }
    }

    public final /* synthetic */ void B0(Long l) {
        int i;
        TextView textView = this.w;
        if (l.longValue() < 0) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        if (l.longValue() > 0) {
            this.w.setText(AppUtil.m(new BigDecimal(l.longValue())));
        } else {
            this.w.setText("");
        }
    }

    public final void C0() {
        yc4.j(this.y.getContext(), "animation_boost_loading.lottie");
        yc4.j(this.y.getContext(), "animation_all_finish.lottie");
        yc4.j(this.y.getContext(), "animation_scan_whats_app_loading.lottie");
    }

    public final void D0() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.y, "translationY", -8.0f, 8.0f, -8.0f);
        this.D = ofFloat;
        ofFloat.setDuration(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        this.D.setRepeatMode(1);
        this.D.setRepeatCount(-1);
        this.D.start();
    }

    public final void E0() {
        ObjectAnimator objectAnimator = this.D;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate
    public void L() {
        E().i(this.t, new rd5() { // from class: o.dq0
            @Override // o.rd5
            public final void onChanged(Object obj) {
                jq0.this.w0((Pair) obj);
            }
        });
        D().i(this.t, new rd5() { // from class: o.eq0
            @Override // o.rd5
            public final void onChanged(Object obj) {
                jq0.this.x0((Pair) obj);
            }
        });
        x().i(this.t, new rd5() { // from class: o.fq0
            @Override // o.rd5
            public final void onChanged(Object obj) {
                jq0.this.y0((Integer) obj);
            }
        });
        y().i(this.t, new rd5() { // from class: o.gq0
            @Override // o.rd5
            public final void onChanged(Object obj) {
                jq0.this.z0((Boolean) obj);
            }
        });
        w().i(this.t, new rd5() { // from class: o.hq0
            @Override // o.rd5
            public final void onChanged(Object obj) {
                jq0.this.A0((Integer) obj);
            }
        });
        z().i(this.t, new rd5() { // from class: o.iq0
            @Override // o.rd5
            public final void onChanged(Object obj) {
                jq0.this.B0((Long) obj);
            }
        });
    }

    @Override // com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate
    public void M(View view) {
        this.F = view;
        TextView textView = (TextView) v0(R$id.btn_fragment_clean_home_clean);
        this.y = textView;
        textView.setVisibility(0);
        this.z = (TextView) v0(R$id.tv_fragment_clean_home_desc);
        this.y.setOnClickListener(this);
        this.x = (ViewGroup) v0(R$id.rl_fragment_clean_home_bottom_container);
        this.E = (TextView) v0(R$id.tv_fragment_clean_home_bottom_battery_size);
        this.A = (TextView) v0(R$id.boost_title);
        this.C = (TextView) v0(R$id.tv_fragment_clean_home_storage_desc);
        v0(R$id.rl_fragment_clean_home_bottom_video_container).setOnClickListener(this);
        v0(R$id.rl_fragment_clean_home_bottom_boost_container).setOnClickListener(this);
        v0(R$id.rl_fragment_clean_home_bottom_app_container).setOnClickListener(this);
        v0(R$id.rl_fragment_clean_home_bottom_battery_container).setOnClickListener(this);
        v0(R$id.rl_fragment_clean_home_bottom_wa_container).setOnClickListener(this);
        ArcProgress arcProgress = (ArcProgress) v0(R$id.ap_fragment_clean_home_storage);
        this.u = arcProgress;
        arcProgress.setOnClickListener(this);
        this.w = (TextView) v0(R$id.tv_fragment_clean_home_bottom_video_size);
        this.v = (TextView) v0(R$id.tv_fragment_clean_home_progress);
        this.B = (TextView) v0(R$id.tv_fragment_clean_home_bottom_app_size);
        C0();
    }

    @Override // com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate, o.q93
    public void a(Menu menu) {
        super.a(menu);
        MenuItem findItem = menu.findItem(R$id.menu_clean_home_more);
        if (findItem != null) {
            findItem.setIcon(R$drawable.ic_more_vertical);
        }
    }

    @Override // o.q93
    public int b() {
        return R$layout.fragment_clean_home;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.btn_fragment_clean_home_clean) {
            S();
        } else if (id == R$id.rl_fragment_clean_home_bottom_video_container) {
            T();
        } else if (id == R$id.rl_fragment_clean_home_bottom_boost_container) {
            R();
        } else if (id == R$id.ap_fragment_clean_home_storage) {
            ir0.c("clean_home_circle_click");
            N(view.getContext());
            xp0.y0(true);
        } else if (id == R$id.rl_fragment_clean_home_bottom_app_container) {
            P();
        } else if (id == R$id.rl_fragment_clean_home_bottom_battery_container) {
            Q();
        } else if (id == R$id.rl_fragment_clean_home_bottom_wa_container) {
            V();
        } else {
            this.t.onBackPressed();
        }
    }

    @Override // o.q93
    public void onPause() {
        E0();
    }

    @Override // com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate, o.q93
    public void onResume() {
        super.onResume();
        D0();
    }

    public final View v0(int i) {
        return this.t.O2(i);
    }

    public final /* synthetic */ void w0(Pair pair) {
        long longValue = ((Long) pair.getFirst()).longValue();
        long longValue2 = ((Long) pair.getSecond()).longValue();
        long j = longValue2 - longValue;
        this.u.setProgress((int) (((((float) j) * 1.0f) / ((float) longValue2)) * 100.0f));
        this.v.setText(String.valueOf(this.u.getProgress()));
        StringBuilder sb = new StringBuilder();
        sb.append(AppUtil.m(new BigDecimal(j)));
        sb.append(" | ");
        sb.append(AppUtil.m(new BigDecimal(longValue2)));
        this.C.setText(sb);
    }

    public final /* synthetic */ void x0(Pair pair) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) AppUtil.n(new BigDecimal(((Long) pair.getFirst()).longValue())));
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) AppUtil.n(new BigDecimal(((Long) pair.getSecond()).longValue())));
        this.A.setText(this.A.getContext().getResources().getString(R$string.clean_home_ram, spannableStringBuilder.toString()));
    }

    public final /* synthetic */ void y0(Integer num) {
        int i;
        TextView textView = this.E;
        Context context = textView.getContext();
        if (num.intValue() <= 20) {
            i = R$color.red_battery_one;
        } else {
            i = R$color.clean_sub_text;
        }
        textView.setTextColor(ContextCompat.getColor(context, i));
        this.E.setText(AppUtil.M(R$string.percentage, num));
    }

    public final /* synthetic */ void z0(Boolean bool) {
        int i;
        int i2;
        Context requireContext = this.t.requireContext();
        if (bool.booleanValue()) {
            i = R$color.clean_accent_color;
        } else {
            i = R$color.clean_second_color;
        }
        int color = ContextCompat.getColor(requireContext, i);
        this.F.setBackgroundColor(color);
        this.y.setTextColor(color);
        TextView textView = this.z;
        if (bool.booleanValue()) {
            i2 = R$string.clean_home_desc;
        } else {
            i2 = R$string.clean_home_desc_no_clean;
        }
        textView.setText(i2);
    }
}
