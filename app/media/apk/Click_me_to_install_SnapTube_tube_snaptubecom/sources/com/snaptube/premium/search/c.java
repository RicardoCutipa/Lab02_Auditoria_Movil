package com.snaptube.premium.search;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.log.ReportPropertyBuilder;
import o.bo6;
import o.cr3;
import o.nf1;
/* loaded from: classes4.dex */
public final class c {
    public static final a a = new a(null);
    public static final String b = c.class.getSimpleName();

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ void i(a aVar, String str, String str2, String str3, String str4, SearchQuery$FileType searchQuery$FileType, int i, Object obj) {
            String str5;
            String str6;
            if ((i & 4) != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if ((i & 8) != 0) {
                str6 = null;
            } else {
                str6 = str4;
            }
            if ((i & 16) != 0) {
                searchQuery$FileType = SearchQuery$FileType.NONE;
            }
            aVar.h(str, str2, str5, str6, searchQuery$FileType);
        }

        public final void a(String str) {
            ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
            reportPropertyBuilder.setEventName("Click").setProperty("action", str);
            bo6.K().g(reportPropertyBuilder);
        }

        public final void b() {
            a("Filter");
        }

        public final void c() {
            a("Top_search_button");
        }

        public final void d() {
            a("search_filter");
        }

        public final void e(String str, String str2) {
            new ReportPropertyBuilder().setEventName("Search").setAction("searches_exposure").setProperty("query", str).setProperty("from", str2).reportEvent();
        }

        public final void f(String str, String str2, String str3, String str4, SearchQuery$FileType searchQuery$FileType) {
            cr3.f(str, "query");
            cr3.f(str2, IntentUtil.POS);
            if (searchQuery$FileType == null) {
                searchQuery$FileType = SearchQuery$FileType.NONE;
            }
            g(TtmlNode.END, str, str2, str3, str4, searchQuery$FileType);
        }

        public final void g(String str, String str2, String str3, String str4, String str5, SearchQuery$FileType searchQuery$FileType) {
            ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
            reportPropertyBuilder.setEventName("Search").setAction(str).setProperty("query", str2).setProperty("from", str3).setProperty("jump_type", str4).setProperty("content_url", str5);
            if (searchQuery$FileType != SearchQuery$FileType.NONE) {
                reportPropertyBuilder.setProperty("file_type", searchQuery$FileType.name());
            }
            bo6.K().g(reportPropertyBuilder);
        }

        public final void h(String str, String str2, String str3, String str4, SearchQuery$FileType searchQuery$FileType) {
            cr3.f(str, "query");
            cr3.f(str2, IntentUtil.POS);
            if (searchQuery$FileType == null) {
                searchQuery$FileType = SearchQuery$FileType.NONE;
            }
            g("start", str, str2, str3, str4, searchQuery$FileType);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void a() {
        a.b();
    }

    public static final void b() {
        a.c();
    }

    public static final void c() {
        a.d();
    }

    public static final void d(String str, String str2, String str3, String str4, SearchQuery$FileType searchQuery$FileType) {
        a.f(str, str2, str3, str4, searchQuery$FileType);
    }
}
