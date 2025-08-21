package com.snaptube.data.remote;

import android.content.Intent;
import android.net.Uri;
import com.dayuwuxian.em.api.proto.MiniBanner;
import com.dayuwuxian.em.api.proto.MiniBannerPagedList;
import com.dayuwuxian.em.api.proto.Tag;
import com.dayuwuxian.em.api.proto.TagPagedList;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.d;
import o.cr3;
import o.dq3;
import o.ei0;
import o.ez4;
import o.kf8;
import o.nv3;
import o.vu0;
import o.vu2;
import o.wu0;
import o.z34;
import o.zp3;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes3.dex */
public abstract class RemoteProtoBufDataSourceKt {
    public static final Card d(MiniBanner miniBanner, String str) {
        String str2;
        nv3 nv3Var = new nv3();
        Map<String, String> map = miniBanner.meta_data;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                nv3Var.t(entry.getKey(), entry.getValue());
            }
        }
        Intent b = dq3.b(Uri.parse(miniBanner.action).buildUpon().appendQueryParameter("mini_banner_id", String.valueOf(miniBanner.id)).build().toString());
        if (b != null) {
            b.putExtra("report_meta", nv3Var.toString());
        }
        if (b != null) {
            b.putExtra(IntentUtil.POS, str);
        }
        ei0 w = ei0.x().w(1500);
        if (b != null) {
            str2 = b.toUri(1);
        } else {
            str2 = null;
        }
        Card k = w.a(str2).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, miniBanner.title).g(20002, miniBanner.cover).k();
        cr3.e(k, "newBuilder()\n      .card…ER, cover)\n      .build()");
        return k;
    }

    public static final Card e(Tag tag, String str, String str2) {
        String str3;
        Map map;
        Uri.Builder builder;
        Uri.Builder buildUpon;
        Intent b = dq3.b(tag.action);
        Uri uri = null;
        if (b == null) {
            return null;
        }
        if (str != null && str.length() > 0) {
            str3 = "reco_search_tag";
        } else if (str2 != null && str2.length() > 0) {
            str3 = "reco_tag_" + str2 + "_related";
        } else {
            str3 = "UNKNOWN";
        }
        Uri data = b.getData();
        if (data != null) {
            map = kf8.b(data);
        } else {
            map = null;
        }
        if (map != null) {
            ez4.a(map, IntentUtil.POS, str3);
        }
        if (map != null) {
            ez4.a(map, "tagName", tag.title);
        }
        if (map != null) {
            ez4.a(map, "fromTag", str2);
        }
        Uri data2 = b.getData();
        if (data2 != null && (buildUpon = data2.buildUpon()) != null) {
            builder = buildUpon.clearQuery();
        } else {
            builder = null;
        }
        if (map == null) {
            map = d.g();
        }
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            String str5 = (String) entry.getValue();
            if (builder != null) {
                builder.appendQueryParameter(str4, str5);
            }
        }
        if (builder != null) {
            uri = builder.build();
        }
        b.setData(uri);
        zp3.a(b, "query", str);
        zp3.a(b, "tag_id", tag.id);
        b.putExtra("show_related_tag", b.getBooleanExtra("show_related_tag", true));
        b.putExtra("title", "#" + tag.title);
        b.putExtra("tag_name", tag.title);
        b.putExtra(IntentUtil.POS, str3);
        return ei0.x().w(1501).a(b.toUri(1)).g(20016, "#" + tag.title).k();
    }

    public static final ListPageResponse f(MiniBannerPagedList miniBannerPagedList, String str) {
        String str2;
        ListPageResponse.Builder builder = new ListPageResponse.Builder();
        List<MiniBanner> list = miniBannerPagedList.data;
        cr3.e(list, "data");
        ArrayList<MiniBanner> arrayList = new ArrayList();
        for (Object obj : list) {
            MiniBanner miniBanner = (MiniBanner) obj;
            if (miniBanner.id != null && miniBanner.action != null && (str2 = miniBanner.cover) != null && str2.length() != 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(wu0.t(arrayList, 10));
        for (MiniBanner miniBanner2 : arrayList) {
            cr3.e(miniBanner2, "it");
            arrayList2.add(d(miniBanner2, str));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((Card) obj2).action != null) {
                arrayList3.add(obj2);
            }
        }
        builder.card = vu0.f(ei0.x().w(2100).B(arrayList3).k());
        builder.clear = Boolean.FALSE;
        builder.nextOffset = null;
        ListPageResponse build = builder.build();
        cr3.e(build, "builder.build()");
        return build;
    }

    public static final ListPageResponse g(TagPagedList tagPagedList, final String str, final String str2) {
        ListPageResponse.Builder builder = new ListPageResponse.Builder();
        List<Tag> list = tagPagedList.data;
        cr3.e(list, "data");
        ListPageResponse build = builder.card(z34.b(list, new vu2() { // from class: com.snaptube.data.remote.RemoteProtoBufDataSourceKt$toListPageResponse$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            @Nullable
            public final Card invoke(Tag tag) {
                Card e;
                cr3.e(tag, "it");
                e = RemoteProtoBufDataSourceKt.e(tag, str, str2);
                return e;
            }
        })).clear(Boolean.TRUE).nextOffset(null).build();
        cr3.e(build, "query: String?, relatedT…fset(null)\n      .build()");
        return build;
    }
}
