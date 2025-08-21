package o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.extension.chooseformat.view.PopupFragment;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.lyric.LyricGuideUtils;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.protomodel.Card;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import o.wr1;
/* loaded from: classes3.dex */
public final class pn0 {
    public static final pn0 a = new pn0();

    /* loaded from: classes3.dex */
    public static final class a {
        public Map a;
        public Map b;
        public Map c;
        public String d;
        public CommonPopupView.f e;
        public u3 f;
        public boolean g;
        public ChooseFormatFragment.b h;

        public final a a(CommonPopupView.f fVar) {
            cr3.f(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.e = fVar;
            return this;
        }

        public final a b(Map map) {
            cr3.f(map, "extras");
            this.a = map;
            return this;
        }

        public final a c(c cVar) {
            cr3.f(cVar, "reportDataBuilder");
            cVar.a();
            this.b = cVar.c();
            this.c = cVar.d();
            return this;
        }

        public final a d(String str) {
            this.d = str;
            return this;
        }

        public final a e(ChooseFormatFragment.b bVar) {
            cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.h = bVar;
            return this;
        }

        public final ChooseFormatFragment f(List list, boolean z, Context context) {
            cr3.f(list, "urls");
            if (list.isEmpty()) {
                ProductionEnv.throwExceptForDebugging("UnExpectedException", new IllegalArgumentException("urls should not be empty"));
                return null;
            }
            FragmentActivity c = g6.c(context);
            if (c == null) {
                return null;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("urls", new ArrayList<>(list));
            bundle.putBoolean("extract_by_native", z);
            Map map = this.a;
            if (map instanceof Serializable) {
                bundle.putSerializable("logic_extras", (Serializable) map);
            }
            Map map2 = this.b;
            if (map2 instanceof Serializable) {
                bundle.putSerializable("report_extras", (Serializable) map2);
            }
            Map map3 = this.c;
            if (map3 instanceof Serializable) {
                bundle.putSerializable("taskinfo_extras", (Serializable) map3);
            }
            bundle.putString("report_meta", cn0.l(bundle));
            bundle.putBoolean("close_on_stop", this.g);
            ChooseFormatFragment chooseFormatFragment = new ChooseFormatFragment();
            chooseFormatFragment.setArguments(bundle);
            chooseFormatFragment.P2(this.f);
            chooseFormatFragment.O2(this.e);
            chooseFormatFragment.S3(this.h);
            pn0.a.e(chooseFormatFragment, c, list, bundle);
            return chooseFormatFragment;
        }

        public final a g(VideoInfo videoInfo) {
            if (videoInfo != null && videoInfo.isValid()) {
                ib2 ib2Var = ib2.b;
                String source = videoInfo.getSource();
                cr3.e(source, "videoInfo.source");
                ExtractResult extractResult = new ExtractResult();
                extractResult.u(videoInfo);
                dd8 dd8Var = dd8.a;
                ib2Var.d(source, extractResult);
            }
            return this;
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public static final a b = new a(null);
        public final Map a = new LinkedHashMap();

        /* loaded from: classes3.dex */
        public static final class a {
            public a() {
            }

            public /* synthetic */ a(nf1 nf1Var) {
                this();
            }
        }

        public final Map a() {
            return this.a;
        }

        public final b b(List list, int i) {
            cr3.f(list, "cards");
            if (list.isEmpty()) {
                return this;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list.iterator();
            long j = 0;
            while (it2.hasNext()) {
                Card card = (Card) it2.next();
                String n = ri0.n(card);
                String B = ri0.B(card);
                if (n == null) {
                    n = "";
                }
                arrayList.add(n);
                if (B == null) {
                    B = "";
                }
                arrayList2.add(B);
                String p = ri0.p(card);
                if (!TextUtils.isEmpty(p)) {
                    j += e08.z(p);
                }
            }
            if (i == -1 || (arrayList.size() == i && arrayList2.size() == i)) {
                c(arrayList);
                g(arrayList2);
                d(TimeUnit.MILLISECONDS.toSeconds(j));
            }
            return this;
        }

        public final b c(List list) {
            cr3.f(list, "coverList");
            this.a.put("video_cover_list", list);
            return this;
        }

        public final b d(long j) {
            this.a.put("video_duration_second", Long.valueOf(j));
            return this;
        }

        public final b e(String str) {
            if (str != null && str.length() != 0) {
                this.a.put("start_download_page_from", str);
            }
            return this;
        }

        public final b f(long j) {
            this.a.put("video_play_count", Long.valueOf(j));
            return this;
        }

        public final b g(List list) {
            cr3.f(list, "titleList");
            this.a.put("video_title_list", list);
            return this;
        }
    }

    /* loaded from: classes3.dex */
    public static final class c {
        public final Map a = new LinkedHashMap();
        public final Map b = new LinkedHashMap();

        public final Map a() {
            f();
            return this.a;
        }

        public final c b(String str) {
            if (str != null && str.length() != 0) {
                this.a.put("creator_id", str);
            }
            return this;
        }

        public final Map c() {
            return this.a;
        }

        public final Map d() {
            return this.b;
        }

        public final c e(String str) {
            this.a.put(SiteExtractLog.INFO_HOST, og8.j(str));
            this.a.put("content_url", str);
            return this;
        }

        public final c f() {
            Intent intent;
            Activity d = g6.d();
            if (d != null) {
                intent = d.getIntent();
            } else {
                intent = null;
            }
            if (intent == null) {
                return this;
            }
            if (intent.hasExtra("push_title")) {
                this.a.put("push_title", intent.getStringExtra("push_title"));
                this.a.put("push_campaign_id", intent.getStringExtra("push_campaign_id"));
                this.a.put("platform", intent.getStringExtra("platform"));
                this.a.put("push_crowd_type", intent.getStringExtra("push_crowd_type"));
                this.a.put("push_subtype", intent.getStringExtra("push_subtype"));
            }
            return this;
        }

        public final c g(String str) {
            if (str != null && str.length() != 0) {
                String str2 = null;
                try {
                    Result.a aVar = Result.Companion;
                    Uri parse = Uri.parse(str);
                    if (parse != null) {
                        cr3.e(parse, "parse(intentUrl)");
                        String queryParameter = parse.getQueryParameter("query");
                        if (queryParameter != null) {
                            n(queryParameter);
                        }
                        String queryParameter2 = parse.getQueryParameter("query_from");
                        if (queryParameter2 != null) {
                            o(queryParameter2);
                        }
                    } else {
                        parse = null;
                    }
                    Result.m508constructorimpl(parse);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.Companion;
                    Result.m508constructorimpl(kotlin.c.a(th));
                }
                try {
                    Intent parseUri = Intent.parseUri(str, 1);
                    if (parseUri != null) {
                        cr3.e(parseUri, "parseUri(intentUrl, Intent.URI_INTENT_SCHEME)");
                        String stringExtra = parseUri.getStringExtra("playlistTitle");
                        if (stringExtra != null) {
                            k(stringExtra);
                        }
                        String stringExtra2 = parseUri.getStringExtra("playlistUrl");
                        if (stringExtra2 != null) {
                            l(stringExtra2);
                            str2 = stringExtra2;
                        }
                    }
                    Result.m508constructorimpl(str2);
                } catch (Throwable th2) {
                    Result.a aVar3 = Result.Companion;
                    Result.m508constructorimpl(kotlin.c.a(th2));
                }
            }
            return this;
        }

        public final c h(boolean z) {
            this.a.put("is_batch_download", Boolean.valueOf(z));
            Map map = this.b;
            String str = wr1.b.h;
            cr3.e(str, "IS_BATCH_DOWNLOAD_BOOLEAN");
            map.put(str, Boolean.valueOf(z));
            return this;
        }

        public final c i(String str) {
            if (str != null && str.length() != 0) {
                this.a.put("jump_type", str);
            }
            return this;
        }

        public final c j(String str) {
            if (str != null && str.length() != 0) {
                Map map = this.b;
                String str2 = wr1.b.b;
                cr3.e(str2, "PACKAGE_REFERRER_STRING");
                map.put(str2, str);
            }
            return this;
        }

        public final c k(String str) {
            if (str != null && str.length() != 0) {
                Map map = this.b;
                String str2 = wr1.b.c;
                cr3.e(str2, "PLAYLIST_TITLE_STRING");
                map.put(str2, str);
                this.a.put(BaseYoutubeDataAdapter.YTB_PLAYLIST, str);
            }
            return this;
        }

        public final c l(String str) {
            if (str != null && str.length() != 0) {
                Map map = this.b;
                String str2 = wr1.b.d;
                cr3.e(str2, "PLAYLIST_URL_STRING");
                map.put(str2, str);
                this.a.put("list_url", str);
                this.a.put("playlist_id", hb9.g(str));
            }
            return this;
        }

        public final c m(String str) {
            if (str != null && str.length() != 0) {
                this.a.put("position_source", str);
                Map map = this.b;
                String str2 = wr1.b.g;
                cr3.e(str2, "DOWNLOAD_FROM_STRING");
                map.put(str2, str);
            }
            return this;
        }

        public final c n(String str) {
            if (str != null && str.length() != 0) {
                this.a.put("query", str);
            }
            return this;
        }

        public final c o(String str) {
            if (str != null && str.length() != 0) {
                this.a.put("query_from", str);
            }
            return this;
        }

        public final c p(Map map) {
            if (map != null) {
                this.a.putAll(map);
            }
            return this;
        }

        public final c q(String str) {
            if (str != null) {
                this.a.put("task_scene", str);
            }
            return this;
        }

        public final c r(String str) {
            if (str != null && str.length() != 0) {
                this.a.put("server_tag", str);
            }
            return this;
        }

        public final c s(String str) {
            if (str != null) {
                this.a.put("trigger_pos", str);
            }
            return this;
        }

        public final c t(String str) {
            if (str != null && str.length() != 0) {
                this.a.put("category", str);
                Map map = this.b;
                String str2 = wr1.b.a;
                cr3.e(str2, "VIDEO_CATEGORY_STRING");
                map.put(str2, str);
            }
            return this;
        }

        public final c u(String str) {
            if (str != null && str.length() != 0) {
                this.a.put("content_id", str);
            }
            return this;
        }
    }

    public static final void b(FragmentManager fragmentManager) {
        Fragment fragment;
        if (!d(fragmentManager)) {
            return;
        }
        PopupFragment popupFragment = null;
        if (fragmentManager != null) {
            fragment = fragmentManager.findFragmentByTag("choose_format");
        } else {
            fragment = null;
        }
        if (fragment instanceof PopupFragment) {
            popupFragment = (PopupFragment) fragment;
        }
        if (popupFragment != null) {
            popupFragment.dismiss();
        }
    }

    public static final boolean c(FragmentManager fragmentManager) {
        Fragment fragment;
        if (!d(fragmentManager)) {
            return false;
        }
        PopupFragment popupFragment = null;
        if (fragmentManager != null) {
            fragment = fragmentManager.findFragmentByTag("choose_format");
        } else {
            fragment = null;
        }
        if (fragment instanceof PopupFragment) {
            popupFragment = (PopupFragment) fragment;
        }
        if (popupFragment == null) {
            return false;
        }
        return popupFragment.F2();
    }

    public static final boolean d(FragmentManager fragmentManager) {
        Fragment findFragmentByTag;
        if (fragmentManager == null || (findFragmentByTag = fragmentManager.findFragmentByTag("choose_format")) == null || !findFragmentByTag.isVisible()) {
            return false;
        }
        return true;
    }

    public final void e(ChooseFormatFragment chooseFormatFragment, FragmentActivity fragmentActivity, List list, Bundle bundle) {
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        cr3.e(supportFragmentManager, "fragmentActivity.supportFragmentManager");
        if (!chooseFormatFragment.isAdded() && supportFragmentManager.findFragmentByTag("choose_format") == null) {
            FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
            cr3.e(beginTransaction, "fm.beginTransaction()");
            beginTransaction.add(chooseFormatFragment, "choose_format");
            beginTransaction.commitAllowingStateLoss();
            if (!supportFragmentManager.isDestroyed()) {
                supportFragmentManager.executePendingTransactions();
            }
        } else {
            b(supportFragmentManager);
            FragmentTransaction beginTransaction2 = supportFragmentManager.beginTransaction();
            cr3.e(beginTransaction2, "fm.beginTransaction()");
            beginTransaction2.add(chooseFormatFragment, "choose_format");
            beginTransaction2.commitAllowingStateLoss();
        }
        LyricGuideUtils.a.c(list, NavigationManager.E(cn0.j(bundle)));
    }
}
