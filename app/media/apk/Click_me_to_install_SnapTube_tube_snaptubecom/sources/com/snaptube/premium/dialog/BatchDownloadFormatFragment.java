package com.snaptube.premium.dialog;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.PlaylistItem;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.models.YouTubePlaylist;
import com.snaptube.mixed_list.util.VideoSource;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.utils.BatchDownloadUtil;
import com.snaptube.premium.utils.permission.PermissionRequestFrequencyHelper;
import com.snaptube.premium.views.PopupFragment;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import o.ao7;
import o.bo6;
import o.bv8;
import o.bw2;
import o.di2;
import o.dq1;
import o.e08;
import o.er1;
import o.g6;
import o.g7;
import o.lo5;
import o.no5;
import o.q48;
import o.q99;
import o.wg0;
import o.wr1;
import o.y45;
import o.z35;
import o.zr1;
/* loaded from: classes4.dex */
public class BatchDownloadFormatFragment extends PopupFragment {
    public static final String G = "BatchDownloadFormatFragment";
    public String C;
    public String D;
    public String E;
    public int F;
    public c r;
    public ListView s;
    public View t;
    public String u;
    public View v;
    public List w;
    public long x;
    public Activity y;
    public final String q = "lastBatchFormat";
    public long z = 0;
    public boolean A = true;
    public Format B = null;

    /* loaded from: classes4.dex */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            Format format = (Format) BatchDownloadFormatFragment.this.r.getItem(i);
            if (!no5.g()) {
                lo5.a().c(BatchDownloadFormatFragment.this.getActivity(), "batch_download");
            } else if (BatchDownloadFormatFragment.this.e3(format)) {
            } else {
                if (!BatchDownloadFormatFragment.this.a3(format.getSize())) {
                    y45.b(BatchDownloadFormatFragment.this.y, Config.K(), format.getSize());
                    BatchDownloadFormatFragment.this.dismiss();
                } else if (BatchDownloadFormatFragment.this.f3(format)) {
                    BatchDownloadFormatFragment.this.dismiss();
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public final /* synthetic */ Format a;

        public b(Format format) {
            this.a = format;
        }

        @Override // java.lang.Runnable
        public void run() {
            Activity d = g6.d();
            if (d == null || d == BatchDownloadFormatFragment.this.y) {
                BatchDownloadFormatFragment.this.m3(this.a);
            } else if (!wg0.i().u() && PhoenixApplication.B().m()) {
                g7.a(BatchDownloadFormatFragment.this.y);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c extends ArrayAdapter {
        public c(Context context, List list) {
            super(context, 0, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            String string;
            Format format = (Format) getItem(i);
            if (format.getTag().equals("category_audio")) {
                View c = bv8.c(viewGroup, R.layout.download_list_category);
                ImageView imageView = (ImageView) c.findViewById(R.id.type_icon);
                imageView.setImageResource(R.drawable.dialog_icon_music);
                imageView.setTag("audio_icon");
                ((TextView) c.findViewById(R.id.type_name)).setText(R.string.audio);
                c.setClickable(false);
                return c;
            } else if (format.getTag().equals("category_video")) {
                View c2 = bv8.c(viewGroup, R.layout.download_list_category);
                ImageView imageView2 = (ImageView) c2.findViewById(R.id.type_icon);
                imageView2.setImageResource(R.drawable.dialog_icon_video);
                imageView2.setTag("video_icon");
                ((TextView) c2.findViewById(R.id.type_name)).setText(R.string.video);
                c2.setClickable(false);
                return c2;
            } else {
                View c3 = bv8.c(viewGroup, R.layout.download_list_item);
                TextView textView = (TextView) c3.findViewById(R.id.title);
                TextView textView2 = (TextView) c3.findViewById(R.id.size);
                textView.setText(format.getAlias());
                String m = e08.m(format.getSize());
                if (BatchDownloadFormatFragment.this.a3(format.getSize())) {
                    string = "≈" + m;
                } else {
                    string = PhoenixApplication.y().getString(R.string.no_enough_space_with_size, m);
                    textView2.setTextColor(getContext().getResources().getColor(R.color.grey));
                    textView.setTextColor(getContext().getResources().getColor(R.color.grey));
                }
                textView2.setText(string);
                return c3;
            }
        }
    }

    public static void j3(FragmentManager fragmentManager, YouTubePlaylist youTubePlaylist, String str) {
        BatchDownloadFormatFragment batchDownloadFormatFragment = new BatchDownloadFormatFragment();
        batchDownloadFormatFragment.h3(youTubePlaylist, str, false);
        batchDownloadFormatFragment.show(fragmentManager.beginTransaction(), "batch_download_format");
    }

    public final void Z2() {
        this.s.setDivider(null);
        this.s.setDividerHeight(0);
        this.s.setOnItemClickListener(new a());
    }

    public boolean a3(long j) {
        if (j < this.z) {
            return true;
        }
        return false;
    }

    public final List b3(YouTubePlaylist youTubePlaylist) {
        ArrayList arrayList = new ArrayList();
        if (youTubePlaylist != null && youTubePlaylist.c() != null && !youTubePlaylist.c().isEmpty()) {
            for (PlaylistItem playlistItem : youTubePlaylist.c()) {
                if (!playlistItem.h()) {
                    ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("found invalid PlaylistItem: " + playlistItem.m().toString()));
                } else {
                    HashMap hashMap = new HashMap();
                    hashMap.put("url", playlistItem.f());
                    hashMap.put("title", playlistItem.e());
                    hashMap.put(Format.Fields.THUMBNAIL, playlistItem.g());
                    hashMap.put(IntentUtil.DURATION, String.valueOf(playlistItem.c() * e08.h));
                    arrayList.add(hashMap);
                }
            }
        }
        return arrayList;
    }

    public final List c3(long j) {
        float f = ((float) j) / ((float) e08.g);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (VideoSource videoSource : d3()) {
            arrayList.addAll(BatchDownloadUtil.f(videoSource, f));
            arrayList2.addAll(BatchDownloadUtil.c(videoSource, f));
        }
        List k = BatchDownloadUtil.k(arrayList2, true);
        k.addAll(BatchDownloadUtil.k(arrayList, false));
        return k;
    }

    public final Set d3() {
        HashSet hashSet = new HashSet();
        for (Map map : this.w) {
            VideoSource parseSource = VideoSource.parseSource((String) map.get("url"));
            if (parseSource != null && parseSource != VideoSource.UNKNOWN) {
                hashSet.add(parseSource);
            }
        }
        return hashSet;
    }

    public boolean e3(Format format) {
        if (!format.getTag().equals("category_audio") && !format.getTag().equals("category_video")) {
            return false;
        }
        return true;
    }

    public boolean f3(Format format) {
        Activity activity = this.y;
        if (activity != null && !activity.isFinishing()) {
            if (PermissionRequestFrequencyHelper.d()) {
                PermissionRequestFrequencyHelper.i(this.y, "other_download");
            }
            g3(format);
        }
        return true;
    }

    public final void g3(Format format) {
        String alias;
        ArrayList arrayList = new ArrayList();
        zr1 i = new zr1.a().m(true).i();
        HashMap hashMap = new HashMap();
        hashMap.put(wr1.b.f, "non_browser_inside");
        hashMap.put(wr1.b.g, this.C);
        for (Map map : this.w) {
            String str = (String) map.get("url");
            Format b2 = BatchDownloadUtil.b(str, format);
            String str2 = G;
            StringBuilder sb = new StringBuilder();
            sb.append("selected format: ");
            sb.append(format.getAlias());
            sb.append("\nurl: ");
            sb.append(str);
            sb.append("\nsimilar format: ");
            if (b2 == null) {
                alias = null;
            } else {
                alias = b2.getAlias();
            }
            sb.append(alias);
            ProductionEnv.d(str2, sb.toString());
            if (b2 != null) {
                String P = q99.P((String) map.get("title"));
                VideoInfo videoInfo = new VideoInfo();
                videoInfo.setTitle(P);
                videoInfo.setSource(str);
                videoInfo.setThumbnailUrl((String) map.get(Format.Fields.THUMBNAIL));
                videoInfo.setDurationInSecond(Long.parseLong((String) map.get(IntentUtil.DURATION)) / e08.h);
                er1.k().h(videoInfo, b2, i, hashMap);
            }
        }
        BatchDownloadUtil.i(arrayList, format, this.C, this.D, this.E, "non_browser_inside");
        dq1.a(PhoenixApplication.y());
        ao7.a(format);
        q48.m(getContext(), getResources().getQuantityString(R.plurals.batch_start_download, arrayList.size(), Integer.valueOf(arrayList.size())));
        Activity activity = this.y;
        if (activity != null) {
            if (!this.A) {
                if (!wg0.i().u() && PhoenixApplication.B().m()) {
                    g7.a(this.y);
                    return;
                }
                return;
            }
            activity.finish();
            m3(format);
        }
    }

    public final void h3(YouTubePlaylist youTubePlaylist, String str, boolean z) {
        i3(b3(youTubePlaylist), str, z, youTubePlaylist.e(), youTubePlaylist.f());
    }

    public final void i3(List list, String str, boolean z, String str2, String str3) {
        if (list != null && !list.isEmpty()) {
            this.w = list;
            this.C = str;
            this.D = str2;
            this.E = str3;
            this.A = z;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                this.x += Long.valueOf((String) ((Map) it2.next()).get(IntentUtil.DURATION)).longValue();
            }
        }
    }

    public final void k3(Context context, View view) {
        int size;
        List list = this.w;
        if (list == null || (size = list.size()) <= 0) {
            return;
        }
        String quantityString = getResources().getQuantityString(R.plurals.selected_item_count, size, Integer.valueOf(size));
        String p = z35.p(context);
        ((TextView) view.findViewById(R.id.meta_details)).setText(quantityString);
        ((TextView) view.findViewById(R.id.info)).setText(getString(R.string.download_device_info, p, e08.m(this.z)));
        o3();
    }

    public void l3() {
        Format format = this.B;
        if (format != null && this.w != null) {
            g3(format);
            this.B = null;
        }
    }

    public final void m3(Format format) {
        int i = this.F;
        if (i >= 5) {
            return;
        }
        this.F = i + 1;
        new Handler().postDelayed(new b(format), TimeUnit.MILLISECONDS.toMillis(400L));
    }

    public final void n3() {
        Activity activity = this.y;
        if (activity != null && !activity.isFinishing()) {
            this.t.setVisibility(0);
            this.s.setVisibility(0);
            k3(this.y, this.v);
        }
    }

    public final void o3() {
        List<Format> c3 = c3(this.x);
        if (this.s != null && this.r != null) {
            Z2();
            this.r.setNotifyOnChange(false);
            this.r.clear();
            for (Format format : c3) {
                this.r.add(format);
            }
            this.r.notifyDataSetChanged();
        }
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Q2().v();
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        long j;
        super.onCreate(bundle);
        this.y = getActivity();
        if (GlobalConfig.isDirectoryExist(Config.K())) {
            j = di2.y(Config.K()) - 10485760;
        } else {
            j = 0;
        }
        this.z = j;
        this.u = bw2.h();
        bw2.l("/batch_formats");
        bo6.K().h("/batch_formats", new ReportPropertyBuilder().setProperty("list_url", this.E));
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.batch_download_format_list, (ViewGroup) null);
        this.v = inflate;
        this.s = (ListView) inflate.findViewById(R.id.format_listview);
        this.t = this.v.findViewById(R.id.choose_format_header);
        c cVar = new c(this.y, new ArrayList());
        this.r = cVar;
        this.s.setAdapter((ListAdapter) cVar);
        return this.v;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.y = null;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        n3();
        if (!PhoenixApplication.B().m()) {
            l3();
        }
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (!TextUtils.isEmpty(this.u)) {
            bw2.l(this.u);
            bo6.K().h(this.u, null);
        }
    }
}
