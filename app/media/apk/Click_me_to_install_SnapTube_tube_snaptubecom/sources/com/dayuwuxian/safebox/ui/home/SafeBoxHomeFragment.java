package com.dayuwuxian.safebox.ui.home;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.dayuwuxian.safebox.R$id;
import com.dayuwuxian.safebox.R$layout;
import com.dayuwuxian.safebox.R$style;
import com.dayuwuxian.safebox.bean.MediaType;
import com.dayuwuxian.safebox.config.Preference;
import com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity;
import com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment;
import com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment;
import com.dayuwuxian.safebox.ui.media.DownloadMediaListFragment;
import com.dayuwuxian.safebox.ui.media.MediaListFragment;
import com.dayuwuxian.safebox.ui.menu.CustomMenuActionProvider;
import com.dayuwuxian.safebox.ui.setting.SettingFragment;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.phoenix.view.CommonViewPager;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.ui.library.R$color;
import com.snaptube.ui.library.R$drawable;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import o.as2;
import o.ca8;
import o.cr3;
import o.dd8;
import o.ee0;
import o.ef5;
import o.fk8;
import o.io7;
import o.k31;
import o.kq6;
import o.l4;
import o.lq6;
import o.qr7;
import o.rx3;
import o.tq6;
import o.tu2;
import o.ve6;
import o.vu0;
import o.vu2;
import o.w3;
import o.wu0;
import o.xq4;
import o.yh;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\u0086\u0001\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u0017\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0002¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0002¢\u0006\u0004\b$\u0010\"J\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\u0005J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001fH\u0002¢\u0006\u0004\b'\u0010\"J\u0017\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010\u000fJ\u000f\u0010-\u001a\u00020\fH\u0014¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\tH\u0015¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\tH\u0016¢\u0006\u0004\b1\u0010\u0005J\u000f\u00102\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u0010\u0005J\u000f\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b4\u00105J!\u0010:\u001a\u00020\t2\u0006\u00107\u001a\u0002062\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\tH\u0016¢\u0006\u0004\b<\u0010\u0005J\u001f\u0010A\u001a\u00020\t2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u00072\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\tH\u0016¢\u0006\u0004\bG\u0010\u0005J\u000f\u0010H\u001a\u00020\tH\u0016¢\u0006\u0004\bH\u0010\u0005J\u000f\u0010I\u001a\u00020\u0007H\u0016¢\u0006\u0004\bI\u0010\u001bJ\u000f\u0010J\u001a\u00020\u0007H\u0016¢\u0006\u0004\bJ\u0010\u001bJ\u001d\u0010L\u001a\u00020\t2\u0006\u0010+\u001a\u00020\f2\u0006\u0010K\u001a\u00020\f¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020\t¢\u0006\u0004\bN\u0010\u0005R\u0016\u0010Q\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010PR\u0016\u0010U\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010PR\"\u0010Z\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010.\"\u0004\bY\u0010\u0013R\"\u0010^\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010W\u001a\u0004\b\\\u0010.\"\u0004\b]\u0010\u0013R\"\u0010b\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010W\u001a\u0004\b`\u0010.\"\u0004\ba\u0010\u0013R\u001e\u0010e\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR+\u0010k\u001a\u00020\u00072\u0006\u0010f\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010\u001b\"\u0004\bj\u0010*R+\u0010o\u001a\u00020\u00072\u0006\u0010f\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bl\u0010h\u001a\u0004\bm\u0010\u001b\"\u0004\bn\u0010*R+\u0010s\u001a\u00020\f2\u0006\u0010f\u001a\u00020\f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bp\u0010h\u001a\u0004\bq\u0010.\"\u0004\br\u0010\u0013R+\u0010w\u001a\u00020\f2\u0006\u0010f\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bt\u0010h\u001a\u0004\bu\u0010.\"\u0004\bv\u0010\u0013R\u0018\u0010{\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010}\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010PR\u0016\u0010\u0081\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0087\u0001"}, d2 = {"Lcom/dayuwuxian/safebox/ui/home/SafeBoxHomeFragment;", "Lcom/dayuwuxian/safebox/ui/base/BaseSafeBoxFragment;", "Lo/l4;", "Lo/ef5;", "<init>", "()V", "Lcom/google/android/material/tabs/TabLayout$Tab;", "", "b", "Lo/dd8;", "Q3", "(Lcom/google/android/material/tabs/TabLayout$Tab;Z)V", "", "mediaType", "B3", "(I)I", "n3", "position", "Z3", "(I)V", "R3", "U3", "S3", "T3", "O3", "o3", "Y3", "()Z", "X3", "V3", "W3", "", "Lcom/dayuwuxian/safebox/bean/MediaFile;", "s3", "()Ljava/util/List;", "D3", "v3", "E3", "Lcom/dayuwuxian/safebox/ui/home/SafeBoxHomeFragment$a;", "p3", "enable", "P3", "(Z)V", "type", "C3", "H2", "()I", "N2", "onResume", "onDestroy", "onDestroyView", "Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;", "r3", "()Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "G2", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "inflater", "onCreateOptionsMenu", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "G0", "Q0", "onBackPressed", "T2", Format.Fields.SIZE, "a4", "(II)V", "m1", CampaignEx.JSON_KEY_AD_K, "Z", "hasLoadAudioData", "l", "hasLoadVideoData", "m", "hasLoadImageData", "n", "I", "w3", "setLockAudioNumber", "lockAudioNumber", o.a, "x3", "setLockImageNumber", "lockImageNumber", TtmlNode.TAG_P, "y3", "setLockVideoNumber", "lockVideoNumber", "q", "Ljava/util/List;", "pagers", "<set-?>", CampaignEx.JSON_KEY_AD_R, "Lcom/dayuwuxian/safebox/config/Preference;", "z3", "N3", "needShowFloatButtonAnimation", "s", "A3", "setNeedShowHomeScreenDialog", "needShowHomeScreenDialog", "t", "u3", "M3", "enterCountForVault", "u", "t3", "L3", "checkLockNumber", "Lo/qr7;", "v", "Lo/qr7;", "subscription", "w", "hasSelected", "Landroid/os/Handler;", SnapAdConstants.KEY_X, "Landroid/os/Handler;", "uiHandler", "Lo/as2;", SnapAdConstants.KEY_Y, "Lo/as2;", "viewBinding", "a", "safebox_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSafeBoxHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeBoxHomeFragment.kt\ncom/dayuwuxian/safebox/ui/home/SafeBoxHomeFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,573:1\n1549#2:574\n1620#2,3:575\n1855#2,2:578\n8#3:580\n*S KotlinDebug\n*F\n+ 1 SafeBoxHomeFragment.kt\ncom/dayuwuxian/safebox/ui/home/SafeBoxHomeFragment\n*L\n298#1:574\n298#1:575,3\n298#1:578,2\n569#1:580\n*E\n"})
/* loaded from: classes2.dex */
public final class SafeBoxHomeFragment extends BaseSafeBoxFragment implements l4, ef5 {
    public static final /* synthetic */ rx3[] z = {ve6.g(new MutablePropertyReference1Impl(SafeBoxHomeFragment.class, "needShowFloatButtonAnimation", "getNeedShowFloatButtonAnimation()Z", 0)), ve6.g(new MutablePropertyReference1Impl(SafeBoxHomeFragment.class, "needShowHomeScreenDialog", "getNeedShowHomeScreenDialog()Z", 0)), ve6.g(new MutablePropertyReference1Impl(SafeBoxHomeFragment.class, "enterCountForVault", "getEnterCountForVault()I", 0)), ve6.g(new MutablePropertyReference1Impl(SafeBoxHomeFragment.class, "checkLockNumber", "getCheckLockNumber()I", 0))};
    public boolean k;
    public boolean l;
    public boolean m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f113o;
    public int p;
    public List q;
    public final Preference r;
    public final Preference s;
    public final Preference t;
    public final Preference u;
    public qr7 v;
    public boolean w;
    public final Handler x;
    public as2 y;

    /* loaded from: classes2.dex */
    public static final class a {
        public final Fragment a;
        public final String b;

        public a(Fragment fragment, String str) {
            cr3.f(fragment, "fragment");
            cr3.f(str, "title");
            this.a = fragment;
            this.b = str;
        }

        public final Fragment a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends FragmentPagerAdapter {
        public final List a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FragmentManager fragmentManager, List list) {
            super(fragmentManager);
            cr3.f(fragmentManager, "fm");
            cr3.f(list, "data");
            this.a = list;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.a.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return ((a) this.a.get(i)).a();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return ((a) this.a.get(i)).b();
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements ViewPager.i {
        public c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageSelected(int i) {
            Fragment fragment;
            a aVar;
            List list = SafeBoxHomeFragment.this.q;
            if (list != null && (aVar = (a) list.get(i)) != null) {
                fragment = aVar.a();
            } else {
                fragment = null;
            }
            if (fragment instanceof MediaListFragment) {
                ((MediaListFragment) fragment).X3();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class d implements TabLayout.d {
        public d() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.Tab tab) {
            TextView textView;
            View customView;
            if (!FragmentKt.d(SafeBoxHomeFragment.this)) {
                return;
            }
            CharSequence charSequence = null;
            if (tab != null && (customView = tab.getCustomView()) != null) {
                textView = (TextView) customView.findViewById(R$id.android_R_id_text1);
            } else {
                textView = null;
            }
            if (textView != null) {
                if (tab != null) {
                    charSequence = tab.getText();
                }
                textView.setText(charSequence);
            }
            if (tab != null) {
                SafeBoxHomeFragment.this.Q3(tab, true);
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(TabLayout.Tab tab) {
            TextView textView;
            View customView;
            if (!FragmentKt.d(SafeBoxHomeFragment.this)) {
                return;
            }
            CharSequence charSequence = null;
            if (tab != null && (customView = tab.getCustomView()) != null) {
                textView = (TextView) customView.findViewById(R$id.android_R_id_text1);
            } else {
                textView = null;
            }
            if (textView != null) {
                if (tab != null) {
                    charSequence = tab.getText();
                }
                textView.setText(charSequence);
            }
            if (tab != null) {
                SafeBoxHomeFragment.this.Q3(tab, false);
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(TabLayout.Tab tab) {
        }
    }

    /* loaded from: classes2.dex */
    public static final class e implements ViewPager.i {
        public e() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageSelected(int i) {
            SafeBoxHomeFragment.this.Z3(i);
        }
    }

    public SafeBoxHomeFragment() {
        Boolean bool = Boolean.TRUE;
        this.r = new Preference("key_need_show_float_button_animation", bool, null, null, 12, null);
        this.s = new Preference("key_need_show_home_screen_dialog", bool, null, null, 12, null);
        this.t = new Preference("key_enter_vault_count", 0, null, null, 12, null);
        this.u = new Preference("key_check_lock_number", 0, null, null, 12, null);
        this.x = new Handler(Looper.getMainLooper());
    }

    public static final void F3(SafeBoxHomeFragment safeBoxHomeFragment, int i) {
        Integer num;
        String string;
        cr3.f(safeBoxHomeFragment, "this$0");
        if (!FragmentKt.d(safeBoxHomeFragment)) {
            return;
        }
        List list = safeBoxHomeFragment.q;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        cr3.c(num);
        int intValue = num.intValue();
        for (int i2 = 0; i2 < intValue; i2++) {
            as2 as2Var = safeBoxHomeFragment.y;
            if (as2Var == null) {
                cr3.w("viewBinding");
                as2Var = null;
            }
            TabLayout.Tab x = as2Var.e.x(i2);
            View inflate = LayoutInflater.from(safeBoxHomeFragment.getContext()).inflate(R$layout.view_safebox_tab_view, (ViewGroup) null, false);
            inflate.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
            if (x != null) {
                x.setCustomView(inflate);
            }
            TextView textView = (TextView) inflate.findViewById(R$id.android_R_id_text1);
            boolean z2 = true;
            if (i2 != 0) {
                if (i2 != 1) {
                    string = safeBoxHomeFragment.getString(R$string.vault_photo);
                } else {
                    string = safeBoxHomeFragment.getString(R$string.audio);
                }
            } else {
                string = safeBoxHomeFragment.getString(R$string.video);
            }
            textView.setText(string);
            if (x != null) {
                if (i2 != i) {
                    z2 = false;
                }
                safeBoxHomeFragment.Q3(x, z2);
            }
        }
    }

    public static final void G3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void H3(Throwable th) {
    }

    public static final void I3(SafeBoxHomeFragment safeBoxHomeFragment, View view) {
        cr3.f(safeBoxHomeFragment, "this$0");
        safeBoxHomeFragment.U3();
    }

    public static final void J3(SafeBoxHomeFragment safeBoxHomeFragment, View view) {
        cr3.f(safeBoxHomeFragment, "this$0");
        safeBoxHomeFragment.T3();
    }

    public static final void K3(SafeBoxHomeFragment safeBoxHomeFragment, View view) {
        cr3.f(safeBoxHomeFragment, "this$0");
        safeBoxHomeFragment.S3();
    }

    public static final void q3(SafeBoxHomeFragment safeBoxHomeFragment) {
        cr3.f(safeBoxHomeFragment, "this$0");
        safeBoxHomeFragment.o3();
    }

    public final boolean A3() {
        return ((Boolean) this.s.e(this, z[1])).booleanValue();
    }

    public final int B3(int i) {
        if (i != 1) {
            if (i == 2) {
                return 1;
            }
            if (i == 3) {
                return 2;
            }
        }
        return 0;
    }

    public final int C3(int i) {
        if (i == MediaType.VIDEO.getId()) {
            return 0;
        }
        if (i == MediaType.AUDIO.getId()) {
            return 1;
        }
        return 2;
    }

    public final List D3() {
        as2 as2Var = this.y;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        PagerAdapter adapter = as2Var.h.getAdapter();
        cr3.d(adapter, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment.MediaPagerAdapter");
        Fragment item = ((b) adapter).getItem(0);
        cr3.d(item, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.media.MediaListFragment");
        return ((MediaListFragment) item).A3().i();
    }

    public final void E3() {
        lq6.c("click_vault_security_setting");
        BaseSafeBoxFragment.D2(this, new SettingFragment(), false, false, 6, null);
    }

    @Override // o.l4
    public void G0() {
        as2 as2Var = this.y;
        as2 as2Var2 = null;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        as2Var.h.setScrollEnabled(false);
        as2 as2Var3 = this.y;
        if (as2Var3 == null) {
            cr3.w("viewBinding");
            as2Var3 = null;
        }
        as2Var3.e.setEnabled(false);
        as2 as2Var4 = this.y;
        if (as2Var4 == null) {
            cr3.w("viewBinding");
        } else {
            as2Var2 = as2Var4;
        }
        as2Var2.b.b.z();
        P3(false);
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public void G2() {
        super.G2();
        fk8 M2 = M2();
        if (M2 != null) {
            M2.c();
        }
        this.x.postDelayed(new Runnable() { // from class: o.mq6
            @Override // java.lang.Runnable
            public final void run() {
                SafeBoxHomeFragment.q3(SafeBoxHomeFragment.this);
            }
        }, 1000L);
        if (A3()) {
            M3(u3() + 1);
        }
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public int H2() {
        return R$layout.fragment_private_media;
    }

    public final void L3(int i) {
        this.u.g(this, z[3], Integer.valueOf(i));
    }

    public final void M3(int i) {
        this.t.g(this, z[2], Integer.valueOf(i));
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public void N2() {
        int i;
        String str;
        fk8 M2;
        Intent intent;
        Intent intent2;
        String string = getString(R$string.label_vault);
        cr3.e(string, "getString(com.wandoujia.base.R.string.label_vault)");
        X2(string);
        setHasOptionsMenu(true);
        as2 as2Var = this.y;
        as2 as2Var2 = null;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        CommonViewPager commonViewPager = as2Var.h;
        FragmentManager childFragmentManager = getChildFragmentManager();
        cr3.e(childFragmentManager, "childFragmentManager");
        commonViewPager.setAdapter(new b(childFragmentManager, p3()));
        as2 as2Var3 = this.y;
        if (as2Var3 == null) {
            cr3.w("viewBinding");
            as2Var3 = null;
        }
        TabLayout tabLayout = as2Var3.e;
        as2 as2Var4 = this.y;
        if (as2Var4 == null) {
            cr3.w("viewBinding");
            as2Var4 = null;
        }
        tabLayout.setupWithViewPager(as2Var4.h);
        R3();
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("media_type", -1);
        } else {
            i = -1;
        }
        if (i == -1) {
            FragmentActivity activity = getActivity();
            if (activity != null && (intent2 = activity.getIntent()) != null) {
                i = intent2.getIntExtra("media_type", -1);
            } else {
                i = -1;
            }
        }
        if (i == -1) {
            if (!k31.d()) {
                if (k31.b()) {
                    i = 2;
                } else if (k31.c()) {
                    i = 3;
                }
            }
            i = 1;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (intent = activity2.getIntent()) != null) {
            str = intent.getStringExtra("file_path");
        } else {
            str = null;
        }
        if (str != null && (M2 = M2()) != null) {
            M2.s(str, i);
        }
        as2 as2Var5 = this.y;
        if (as2Var5 == null) {
            cr3.w("viewBinding");
            as2Var5 = null;
        }
        as2Var5.h.setOffscreenPageLimit(2);
        final int B3 = B3(i);
        as2 as2Var6 = this.y;
        if (as2Var6 == null) {
            cr3.w("viewBinding");
            as2Var6 = null;
        }
        as2Var6.h.addOnPageChangeListener(new c());
        as2 as2Var7 = this.y;
        if (as2Var7 == null) {
            cr3.w("viewBinding");
            as2Var7 = null;
        }
        as2Var7.h.post(new Runnable() { // from class: o.nq6
            @Override // java.lang.Runnable
            public final void run() {
                SafeBoxHomeFragment.F3(SafeBoxHomeFragment.this, B3);
            }
        });
        n3();
        as2 as2Var8 = this.y;
        if (as2Var8 == null) {
            cr3.w("viewBinding");
            as2Var8 = null;
        }
        as2Var8.e.d(new d());
        as2 as2Var9 = this.y;
        if (as2Var9 == null) {
            cr3.w("viewBinding");
            as2Var9 = null;
        }
        as2Var9.h.addOnPageChangeListener(new e());
        rx.c W = RxBus.d().c(1135, 1180).W(yh.c());
        final SafeBoxHomeFragment$initAfterViewCreated$6 safeBoxHomeFragment$initAfterViewCreated$6 = new SafeBoxHomeFragment$initAfterViewCreated$6(this);
        this.v = W.s0(new w3() { // from class: o.oq6
            @Override // o.w3
            public final void call(Object obj) {
                SafeBoxHomeFragment.G3(vu2.this, obj);
            }
        }, new w3() { // from class: o.pq6
            @Override // o.w3
            public final void call(Object obj) {
                SafeBoxHomeFragment.H3((Throwable) obj);
            }
        });
        as2 as2Var10 = this.y;
        if (as2Var10 == null) {
            cr3.w("viewBinding");
            as2Var10 = null;
        }
        as2Var10.h.setCurrentItem(B3);
        as2 as2Var11 = this.y;
        if (as2Var11 == null) {
            cr3.w("viewBinding");
        } else {
            as2Var2 = as2Var11;
        }
        Z3(as2Var2.h.getCurrentItem());
        this.w = true;
        kq6.b();
        GlobalConfig.getAppContext().getSharedPreferences("safe_box_content_sp", 0).edit().putBoolean("key_need_red_dot_safebox", false).apply();
    }

    public final void N3(boolean z2) {
        this.r.g(this, z[0], Boolean.valueOf(z2));
    }

    public final void O3() {
        getChildFragmentManager().setFragmentResult("key_add_vault", ee0.a(ca8.a("key_add_vault", Boolean.TRUE)));
    }

    public final void P3(boolean z2) {
        as2 as2Var = this.y;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        View childAt = as2Var.e.getChildAt(0);
        cr3.d(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) childAt;
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt2 = linearLayout.getChildAt(i);
            if (childAt2 != null) {
                childAt2.setEnabled(z2);
            }
        }
    }

    @Override // o.l4
    public void Q0() {
        as2 as2Var = this.y;
        as2 as2Var2 = null;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        as2Var.h.setScrollEnabled(true);
        as2 as2Var3 = this.y;
        if (as2Var3 == null) {
            cr3.w("viewBinding");
            as2Var3 = null;
        }
        as2Var3.e.setEnabled(true);
        as2 as2Var4 = this.y;
        if (as2Var4 == null) {
            cr3.w("viewBinding");
        } else {
            as2Var2 = as2Var4;
        }
        as2Var2.b.b.G();
        P3(true);
    }

    public final void Q3(TabLayout.Tab tab, boolean z2) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        if (z2) {
            View customView = tab.getCustomView();
            if (customView != null && (textView4 = (TextView) customView.findViewById(R$id.android_R_id_text1)) != null) {
                textView4.setTextAppearance(getContext(), R$style.SafeBox_TabLayoutTextSize);
            }
            View customView2 = tab.getCustomView();
            if (customView2 != null && (textView3 = (TextView) customView2.findViewById(R$id.tv_view_safebox_tab_view_number)) != null) {
                textView3.setTextAppearance(getContext(), R$style.SafeBox_TabLayout_number_selected);
                return;
            }
            return;
        }
        View customView3 = tab.getCustomView();
        if (customView3 != null && (textView2 = (TextView) customView3.findViewById(R$id.android_R_id_text1)) != null) {
            textView2.setTextAppearance(getContext(), R$style.SafeBox_TabLayoutTextSize_two);
        }
        View customView4 = tab.getCustomView();
        if (customView4 != null && (textView = (TextView) customView4.findViewById(R$id.tv_view_safebox_tab_view_number)) != null) {
            textView.setTextAppearance(getContext(), R$style.SafeBox_TabLayout_number_normal);
        }
    }

    public final void R3() {
        List<a> list = this.q;
        if (list != null) {
            ArrayList<Fragment> arrayList = new ArrayList(wu0.t(list, 10));
            for (a aVar : list) {
                arrayList.add(aVar.a());
            }
            for (Fragment fragment : arrayList) {
                if (fragment instanceof MediaListFragment) {
                    ((MediaListFragment) fragment).c4(this);
                }
            }
        }
    }

    public final void S3() {
        lq6.c("vault_add_select_audio");
        O3();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 2);
        k31.B(false);
        FragmentActivity activity = getActivity();
        cr3.d(activity, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity");
        ((BaseSafeBoxActivity) activity).E0(DownloadMediaListFragment.class.getCanonicalName(), getActivity(), bundle, false);
        as2 as2Var = this.y;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        as2Var.b.b().o1();
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public boolean T2() {
        if (onBackPressed()) {
            return true;
        }
        as2 as2Var = this.y;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        PagerAdapter adapter = as2Var.h.getAdapter();
        cr3.d(adapter, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment.MediaPagerAdapter");
        Fragment item = ((b) adapter).getItem(0);
        cr3.d(item, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.media.MediaListFragment");
        if (((MediaListFragment) item).T2()) {
            return true;
        }
        return super.T2();
    }

    public final void T3() {
        lq6.c("vault_add_select_image");
        O3();
        fk8 M2 = M2();
        if (M2 != null) {
            M2.m();
        }
        as2 as2Var = this.y;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        as2Var.b.b().o1();
    }

    public final void U3() {
        lq6.c("vault_add_select_video");
        O3();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        k31.B(false);
        FragmentActivity activity = getActivity();
        cr3.d(activity, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity");
        ((BaseSafeBoxActivity) activity).E0(DownloadMediaListFragment.class.getCanonicalName(), getActivity(), bundle, false);
        as2 as2Var = this.y;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        as2Var.b.b().o1();
    }

    public final void V3() {
        try {
            lq6.r("click_contact_us", "vault");
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(GlobalConfig.getFeedbackContactLinkInVault()));
            startActivity(intent);
        } catch (Exception e2) {
            ProductionEnv.throwExceptForDebugging("StartActivityException", e2);
        }
    }

    public final void W3() {
        fk8 M2 = M2();
        if (M2 != null) {
            M2.j(getContext(), D3(), s3(), v3());
        }
    }

    public final void X3() {
        lq6.c("click_vault_search");
        fk8 M2 = M2();
        if (M2 != null) {
            M2.d();
        }
    }

    public final boolean Y3() {
        if (GlobalConfig.isSupportFeedbackContact() && !TextUtils.isEmpty(GlobalConfig.getFeedbackContactLinkInVault())) {
            return true;
        }
        return false;
    }

    public final void Z3(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    k31.q(false);
                    return;
                }
                return;
            }
            k31.p(false);
            return;
        }
        k31.r(false);
    }

    public final void a4(int i, int i2) {
        TextView textView;
        View customView;
        View customView2;
        View customView3;
        TextView textView2 = null;
        if (i2 == 0) {
            as2 as2Var = this.y;
            if (as2Var == null) {
                cr3.w("viewBinding");
                as2Var = null;
            }
            TabLayout.Tab x = as2Var.e.x(C3(i));
            if (x != null && (customView3 = x.getCustomView()) != null) {
                textView2 = (TextView) customView3.findViewById(R$id.tv_view_safebox_tab_view_number);
            }
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            as2 as2Var2 = this.y;
            if (as2Var2 == null) {
                cr3.w("viewBinding");
                as2Var2 = null;
            }
            TabLayout.Tab x2 = as2Var2.e.x(C3(i));
            if (x2 != null && (customView2 = x2.getCustomView()) != null) {
                textView = (TextView) customView2.findViewById(R$id.tv_view_safebox_tab_view_number);
            } else {
                textView = null;
            }
            if (textView != null) {
                textView.setVisibility(0);
            }
            as2 as2Var3 = this.y;
            if (as2Var3 == null) {
                cr3.w("viewBinding");
                as2Var3 = null;
            }
            TabLayout.Tab x3 = as2Var3.e.x(C3(i));
            if (x3 != null && (customView = x3.getCustomView()) != null) {
                textView2 = (TextView) customView.findViewById(R$id.tv_view_safebox_tab_view_number);
            }
            if (textView2 != null) {
                textView2.setText(String.valueOf(i2));
            }
        }
        if (i == MediaType.VIDEO.getId()) {
            this.l = true;
            this.p = i2;
        } else if (i == MediaType.AUDIO.getId()) {
            this.k = true;
            this.n = i2;
        } else if (i == MediaType.IMAGE.getId()) {
            this.m = true;
            this.f113o = i2;
        }
        if (this.l && this.k && this.m) {
            L3(this.p + this.n + this.f113o);
        }
    }

    public final void m1() {
        Fragment a2;
        List list = this.q;
        if (list != null) {
            as2 as2Var = this.y;
            MediaListFragment mediaListFragment = null;
            if (as2Var == null) {
                cr3.w("viewBinding");
                as2Var = null;
            }
            a aVar = (a) list.get(as2Var.h.getCurrentItem());
            if (aVar != null && (a2 = aVar.a()) != null) {
                if (a2 instanceof MediaListFragment) {
                    mediaListFragment = a2;
                }
                MediaListFragment mediaListFragment2 = mediaListFragment;
                if (mediaListFragment2 != null) {
                    mediaListFragment2.m1();
                }
            }
        }
    }

    public final void n3() {
        View view;
        as2 as2Var = this.y;
        as2 as2Var2 = null;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        if (as2Var.c.getChildCount() != 0) {
            return;
        }
        fk8 M2 = M2();
        if (M2 != null) {
            view = M2.g();
        } else {
            view = null;
        }
        if (view != null) {
            if (view.getParent() != null) {
                ViewParent parent = view.getParent();
                cr3.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(view);
            }
            as2 as2Var3 = this.y;
            if (as2Var3 == null) {
                cr3.w("viewBinding");
                as2Var3 = null;
            }
            as2Var3.c.removeAllViews();
            as2 as2Var4 = this.y;
            if (as2Var4 == null) {
                cr3.w("viewBinding");
            } else {
                as2Var2 = as2Var4;
            }
            as2Var2.c.addView(view);
        }
    }

    public final void o3() {
        if (!k31.a() || !z3()) {
            return;
        }
        N3(false);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet duration = animatorSet.setDuration(500L);
        as2 as2Var = this.y;
        as2 as2Var2 = null;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(as2Var.b.b, View.SCALE_X, 1.0f, 0.7f, 1.0f);
        as2 as2Var3 = this.y;
        if (as2Var3 == null) {
            cr3.w("viewBinding");
        } else {
            as2Var2 = as2Var3;
        }
        duration.playTogether(ofFloat, ObjectAnimator.ofFloat(as2Var2.b.b, View.SCALE_Y, 1.0f, 0.7f, 1.0f));
        animatorSet.start();
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        as2 as2Var = this.y;
        MotionLayout motionLayout = null;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        MotionLayout b2 = as2Var.b.b();
        if (!(b2 instanceof MotionLayout)) {
            b2 = null;
        }
        if (b2 != null && b2.getCurrentState() == R$id.end) {
            as2 as2Var2 = this.y;
            if (as2Var2 == null) {
                cr3.w("viewBinding");
                as2Var2 = null;
            }
            MotionLayout b3 = as2Var2.b.b();
            if (b3 instanceof MotionLayout) {
                motionLayout = b3;
            }
            if (motionLayout != null) {
                motionLayout.o1();
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        cr3.f(menu, "menu");
        cr3.f(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        MenuItem a2 = tq6.a(menu, 0, SafeBoxMenu.SETTING);
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        CustomMenuActionProvider customMenuActionProvider = new CustomMenuActionProvider(requireContext);
        int i = R$drawable.ic_password;
        int i2 = R$color.white_opacity100;
        xq4.b(a2, customMenuActionProvider.e(i, i2).c(new tu2() { // from class: com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment$onCreateOptionsMenu$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m40invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m40invoke() {
                SafeBoxHomeFragment.this.E3();
            }
        })).setShowAsAction(2);
        MenuItem a3 = tq6.a(menu, 0, SafeBoxMenu.SEARCH);
        Context requireContext2 = requireContext();
        cr3.e(requireContext2, "requireContext()");
        xq4.b(a3, new CustomMenuActionProvider(requireContext2).e(R$drawable.ic_search_myfiles, i2).c(new tu2() { // from class: com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment$onCreateOptionsMenu$2
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m41invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m41invoke() {
                SafeBoxHomeFragment.this.X3();
            }
        })).setShowAsAction(2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        qr7 qr7Var = this.v;
        if (qr7Var != null) {
            if (!qr7Var.isUnsubscribed()) {
                qr7Var.unsubscribe();
            }
            this.v = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        as2 as2Var = null;
        this.x.removeCallbacksAndMessages(null);
        fk8 M2 = M2();
        if (M2 != null) {
            as2 as2Var2 = this.y;
            if (as2Var2 == null) {
                cr3.w("viewBinding");
            } else {
                as2Var = as2Var2;
            }
            M2.r(as2Var.c.getChildAt(0));
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        cr3.f(menuItem, "item");
        int itemId = menuItem.getItemId();
        if (itemId == com.wandoujia.base.R$id.action_menu_feedback) {
            if (!Y3()) {
                W3();
            }
            return true;
        } else if (itemId == com.wandoujia.base.R$id.action_menu_feedback_contact) {
            V3();
            return true;
        } else if (itemId == com.wandoujia.base.R$id.action_menu_feedback_normal) {
            W3();
            return true;
        } else {
            return super.onOptionsItemSelected(menuItem);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.w) {
            this.w = false;
        } else {
            as2 as2Var = null;
            if (k31.d()) {
                as2 as2Var2 = this.y;
                if (as2Var2 == null) {
                    cr3.w("viewBinding");
                    as2Var2 = null;
                }
                as2Var2.h.setCurrentItem(0);
                as2 as2Var3 = this.y;
                if (as2Var3 == null) {
                    cr3.w("viewBinding");
                } else {
                    as2Var = as2Var3;
                }
                Z3(as2Var.h.getCurrentItem());
            } else if (k31.b()) {
                as2 as2Var4 = this.y;
                if (as2Var4 == null) {
                    cr3.w("viewBinding");
                    as2Var4 = null;
                }
                as2Var4.h.setCurrentItem(1);
                as2 as2Var5 = this.y;
                if (as2Var5 == null) {
                    cr3.w("viewBinding");
                } else {
                    as2Var = as2Var5;
                }
                Z3(as2Var.h.getCurrentItem());
            } else if (k31.c()) {
                as2 as2Var6 = this.y;
                if (as2Var6 == null) {
                    cr3.w("viewBinding");
                    as2Var6 = null;
                }
                as2Var6.h.setCurrentItem(2);
                as2 as2Var7 = this.y;
                if (as2Var7 == null) {
                    cr3.w("viewBinding");
                } else {
                    as2Var = as2Var7;
                }
                Z3(as2Var.h.getCurrentItem());
            }
        }
        fk8 M2 = M2();
        if (M2 != null) {
            M2.t();
        }
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        as2 a2 = as2.a(view);
        cr3.e(a2, "bind(view)");
        this.y = a2;
        super.onViewCreated(view, bundle);
        as2 as2Var = this.y;
        as2 as2Var2 = null;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        as2Var.b.d.setOnClickListener(new View.OnClickListener() { // from class: o.qq6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SafeBoxHomeFragment.J3(SafeBoxHomeFragment.this, view2);
            }
        });
        as2 as2Var3 = this.y;
        if (as2Var3 == null) {
            cr3.w("viewBinding");
            as2Var3 = null;
        }
        as2Var3.b.c.setOnClickListener(new View.OnClickListener() { // from class: o.rq6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SafeBoxHomeFragment.K3(SafeBoxHomeFragment.this, view2);
            }
        });
        as2 as2Var4 = this.y;
        if (as2Var4 == null) {
            cr3.w("viewBinding");
            as2Var4 = null;
        }
        as2Var4.b.f.setOnClickListener(new View.OnClickListener() { // from class: o.sq6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SafeBoxHomeFragment.I3(SafeBoxHomeFragment.this, view2);
            }
        });
        as2 as2Var5 = this.y;
        if (as2Var5 == null) {
            cr3.w("viewBinding");
        } else {
            as2Var2 = as2Var5;
        }
        MotionLayout b2 = as2Var2.b.b();
        cr3.e(b2, "viewBinding.includeFloat.root");
        io7.f(b2, false, true, false, 1, null);
    }

    public final List p3() {
        MediaListFragment.a aVar = MediaListFragment.I;
        MediaListFragment a2 = aVar.a(MediaType.VIDEO.getId());
        String string = getString(R$string.video);
        cr3.e(string, "getString(com.wandoujia.base.R.string.video)");
        a aVar2 = new a(a2, string);
        MediaListFragment a3 = aVar.a(MediaType.AUDIO.getId());
        String string2 = getString(R$string.audio);
        cr3.e(string2, "getString(com.wandoujia.base.R.string.audio)");
        a aVar3 = new a(a3, string2);
        MediaListFragment a4 = aVar.a(MediaType.IMAGE.getId());
        String string3 = getString(R$string.vault_photo);
        cr3.e(string3, "getString(com.wandoujia.base.R.string.vault_photo)");
        List m = vu0.m(aVar2, aVar3, new a(a4, string3));
        this.q = m;
        return m;
    }

    public final ExtendedFloatingActionButton r3() {
        as2 as2Var = this.y;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        return as2Var.b.b;
    }

    public final List s3() {
        as2 as2Var = this.y;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        PagerAdapter adapter = as2Var.h.getAdapter();
        cr3.d(adapter, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment.MediaPagerAdapter");
        Fragment item = ((b) adapter).getItem(1);
        cr3.d(item, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.media.MediaListFragment");
        return ((MediaListFragment) item).A3().i();
    }

    public final int t3() {
        return ((Number) this.u.e(this, z[3])).intValue();
    }

    public final int u3() {
        return ((Number) this.t.e(this, z[2])).intValue();
    }

    public final List v3() {
        as2 as2Var = this.y;
        if (as2Var == null) {
            cr3.w("viewBinding");
            as2Var = null;
        }
        PagerAdapter adapter = as2Var.h.getAdapter();
        cr3.d(adapter, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment.MediaPagerAdapter");
        Fragment item = ((b) adapter).getItem(2);
        cr3.d(item, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.media.MediaListFragment");
        return ((MediaListFragment) item).A3().i();
    }

    public final int w3() {
        return this.n;
    }

    public final int x3() {
        return this.f113o;
    }

    public final int y3() {
        return this.p;
    }

    public final boolean z3() {
        return ((Boolean) this.r.e(this, z[0])).booleanValue();
    }
}
