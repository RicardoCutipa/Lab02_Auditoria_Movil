package com.snaptube.premium.activity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.snaptube.base.BaseFragment;
import com.snaptube.premium.R;
import o.y93;
/* loaded from: classes3.dex */
public class SimpleVideoDetailFragment extends BaseFragment {
    public TextView f;
    public View g;
    public String h;

    public final void L2() {
        String str = this.h;
        if (str != null && this.g != null) {
            this.f.setText(str);
            if (getParentFragment() instanceof y93) {
                ((y93) getParentFragment()).b2(this.g);
            }
        }
    }

    public void M2(String str) {
        this.h = str;
        L2();
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View inflate = layoutInflater.inflate(R.layout.fragment_video_play_detail, viewGroup, false);
        this.g = inflate;
        this.f = (TextView) inflate.findViewById(R.id.video_title);
        L2();
        return this.g;
    }
}
