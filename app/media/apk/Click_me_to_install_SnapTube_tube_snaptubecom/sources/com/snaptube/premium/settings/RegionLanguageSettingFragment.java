package com.snaptube.premium.settings;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.base.BaseFragment;
import com.snaptube.mixed_list.data.youtube.YouTubeSettingCache;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.settings.RegionLanguageSettingFragment;
import com.wandoujia.base.utils.RxBus;
import java.util.Locale;
import o.fr2;
import o.io7;
import o.jk1;
import o.k84;
import o.k93;
import o.qr7;
import o.w3;
import o.y57;
/* loaded from: classes4.dex */
public class RegionLanguageSettingFragment extends BaseFragment implements k93 {
    public qr7 f;

    /* loaded from: classes4.dex */
    public static class PreferenceFragment extends PreferenceFragmentCompat {
        @Override // androidx.preference.PreferenceFragmentCompat
        public void I2(Bundle bundle, String str) {
            A2(R.xml.content_settings);
            T2();
            U2();
        }

        public final String R2() {
            String country = YouTubeSettingCache.getCountry();
            String countryCode = YouTubeSettingCache.getCountryCode();
            if (!TextUtils.isEmpty(countryCode)) {
                ContentLocationFragment.f3(countryCode);
            }
            if (TextUtils.isEmpty(country)) {
                return k84.b(Config.C());
            }
            return country;
        }

        public final String S2() {
            String str;
            String z2 = Config.z2();
            if (!TextUtils.isEmpty(z2)) {
                str = LanguageListFragment.Y2(z2);
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                str = LanguageListFragment.Y2(Config.A2());
            }
            if (TextUtils.isEmpty(str)) {
                str = YouTubeSettingCache.getLanguage();
            }
            if (TextUtils.isEmpty(str)) {
                return LanguageListFragment.Z2(new Locale(Config.m0()));
            }
            return str;
        }

        public final void T2() {
            Preference t1 = t1("setting_language_of_snaptube");
            if (t1 != null) {
                t1.u0(S2());
            }
        }

        public final void U2() {
            Preference t1 = t1("setting_content_location");
            if (t1 != null) {
                t1.u0(R2());
            }
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            return super.onCreateView(layoutInflater, viewGroup, bundle);
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            y57.r("/setting/region_and_language");
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public void onViewCreated(View view, @Nullable Bundle bundle) {
            super.onViewCreated(view, bundle);
            RecyclerView D2 = D2();
            N2(null);
            D2.setPadding(0, jk1.b(view.getContext(), 8), 0, 0);
            D2.setFocusable(false);
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.c.InterfaceC0036c
        public boolean r2(Preference preference) {
            String p = preference.p();
            FragmentActivity activity = getActivity();
            if (p != null && activity != null) {
                if (p.equals("setting_language_of_snaptube")) {
                    STNavigator.a.a(activity, "/setting_language_list", null, LaunchFlag.SINGLE_TASK);
                } else if (p.equals("setting_content_location")) {
                    STNavigator.a.a(activity, "/setting_content_location", null, LaunchFlag.SINGLE_TASK);
                }
            }
            return super.r2(preference);
        }
    }

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            fr2.a(RegionLanguageSettingFragment.this).O();
        }
    }

    private void M2() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (!(childFragmentManager.findFragmentByTag(PreferenceFragment.class.getSimpleName()) instanceof PreferenceFragment)) {
            PreferenceFragment preferenceFragment = new PreferenceFragment();
            FragmentTransaction beginTransaction = childFragmentManager.beginTransaction();
            beginTransaction.replace(R.id.fragment_container, preferenceFragment, PreferenceFragment.class.getSimpleName());
            beginTransaction.commitNow();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        fr2.a(this).O();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f = RxBus.d().c(1047).g(RxBus.f).r0(new a());
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_setting_container, viewGroup, false);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        qr7 qr7Var = this.f;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.f = null;
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Toolbar toolbar = (Toolbar) view.findViewById(R.id.toolbar);
        toolbar.setTitle(R.string.region_language_title);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.mf6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegionLanguageSettingFragment.this.N2(view2);
            }
        });
        io7.e(view, true, false, false);
        M2();
    }
}
