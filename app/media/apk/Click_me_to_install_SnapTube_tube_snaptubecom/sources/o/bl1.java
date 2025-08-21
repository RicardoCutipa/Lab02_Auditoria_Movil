package o;

import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.trello.rxlifecycle.components.RxFragment;
/* loaded from: classes4.dex */
public class bl1 extends bw0 {
    public View y;
    public SwitchCompat z;

    /* loaded from: classes4.dex */
    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            Config.s5(z);
        }
    }

    public bl1(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        this.y = view.findViewById(R.id.tv_auto_play_hint);
        SwitchCompat switchCompat = (SwitchCompat) view.findViewById(R.id.auto_play_switch);
        this.z = switchCompat;
        switchCompat.setChecked(Config.H());
        this.z.setOnCheckedChangeListener(new a());
        this.y.setVisibility(8);
        this.z.setVisibility(8);
    }
}
