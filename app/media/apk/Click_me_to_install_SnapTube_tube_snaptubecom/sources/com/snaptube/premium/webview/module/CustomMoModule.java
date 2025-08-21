package com.snaptube.premium.webview.module;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.google.gson.reflect.TypeToken;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.model.CommandType;
import com.snaptube.dataadapter.model.ContentCollection;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.d;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
import com.snaptube.premium.batch_download.b;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.manager.SearchHistoryManager;
import com.snaptube.premium.marketActivitySupport.SupportMarketActivityManager;
import com.snaptube.premium.sites.SpeedDialUtil;
import com.snaptube.premium.sites.SpeeddialInfo;
import com.snaptube.premium.webview.module.CustomMoModule;
import com.snaptube.search.SearchResult;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.view.c;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import net.pubnative.AdvertisingIdClient;
import o.ci6;
import o.cr3;
import o.d79;
import o.dd8;
import o.eb8;
import o.fb1;
import o.fm;
import o.g03;
import o.ih3;
import o.j4;
import o.nb3;
import o.nf1;
import o.ng7;
import o.pu2;
import o.q18;
import o.q48;
import o.qr7;
import o.ri0;
import o.s40;
import o.th3;
import o.vu2;
import o.w3;
import o.wu0;
import org.json.JSONObject;
import rx.c;
/* loaded from: classes4.dex */
public final class CustomMoModule extends s40 {
    public static final a h = new a(null);
    public final Context d;
    public final Handler e;
    public final CustomActionHandler f;
    public BatchVideoSelectManager g;

    /* loaded from: classes4.dex */
    public final class CustomActionHandler implements j4 {
        public qr7 a;
        public qr7 b;
        public qr7 c;
        public String d = "";

        /* loaded from: classes4.dex */
        public static final class a implements AdvertisingIdClient.Listener {
            public final /* synthetic */ HashMap b;
            public final /* synthetic */ nb3 c;
            public final /* synthetic */ String d;

            public a(HashMap hashMap, nb3 nb3Var, String str) {
                this.b = hashMap;
                this.c = nb3Var;
                this.d = str;
            }

            @Override // net.pubnative.AdvertisingIdClient.Listener
            public void onAdvertisingIdClientFail(Exception exc) {
                nb3 nb3Var = this.c;
                if (nb3Var != null) {
                    nb3Var.a(this.d, true, g03.e(this.b), true);
                }
            }

            @Override // net.pubnative.AdvertisingIdClient.Listener
            public void onAdvertisingIdClientFinish(AdvertisingIdClient.AdInfo adInfo) {
                String str;
                CustomActionHandler customActionHandler = CustomActionHandler.this;
                if (adInfo != null) {
                    str = adInfo.getId();
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                customActionHandler.d = str;
                this.b.put(GuardianManager.ADVERTISING_ID, CustomActionHandler.this.d);
                nb3 nb3Var = this.c;
                if (nb3Var != null) {
                    nb3Var.a(this.d, true, g03.e(this.b), true);
                }
            }
        }

        public CustomActionHandler() {
        }

        public static final Boolean A(CustomMoModule customMoModule, ServiceEndpoint serviceEndpoint) {
            cr3.f(customMoModule, "this$0");
            Context applicationContext = customMoModule.g().getApplicationContext();
            cr3.d(applicationContext, "null cannot be cast to non-null type com.snaptube.premium.app.UserComponent.UserComponentProvider");
            return Boolean.valueOf(((d.b) applicationContext).b().s().executeCommand(serviceEndpoint));
        }

        public static final void B(vu2 vu2Var, Object obj) {
            cr3.f(vu2Var, "$tmp0");
            vu2Var.invoke(obj);
        }

        public static final void C(CustomMoModule customMoModule, CustomActionHandler customActionHandler, nb3 nb3Var, String str, Throwable th) {
            cr3.f(customMoModule, "this$0");
            cr3.f(customActionHandler, "this$1");
            ProductionEnv.throwExceptForDebugging(th);
            q48.l(customMoModule.g(), R.string.add_to_watch_later_failed);
            qr7 qr7Var = customActionHandler.b;
            if (qr7Var != null) {
                qr7Var.unsubscribe();
            }
            customActionHandler.b = null;
            if (nb3Var != null) {
                nb3Var.a(str, false, "Error happen: " + th, true);
            }
        }

        public static final void D(vu2 vu2Var, Object obj) {
            cr3.f(vu2Var, "$tmp0");
            vu2Var.invoke(obj);
        }

        public static final void E(nb3 nb3Var, String str, CustomActionHandler customActionHandler, Throwable th) {
            cr3.f(customActionHandler, "this$0");
            if (nb3Var != null) {
                try {
                    nb3Var.a(str, false, "Error happen: " + th, true);
                } catch (Throwable th2) {
                    ProductionEnv.logException("RxOnError", th2);
                    return;
                }
            }
            ProductionEnv.printStacktrace(th);
            qr7 qr7Var = customActionHandler.c;
            if (qr7Var != null) {
                qr7Var.unsubscribe();
            }
        }

        public static final c u(vu2 vu2Var, Object obj) {
            cr3.f(vu2Var, "$tmp0");
            return (c) vu2Var.invoke(obj);
        }

        public static final void v(vu2 vu2Var, Object obj) {
            cr3.f(vu2Var, "$tmp0");
            vu2Var.invoke(obj);
        }

        public static final void w(CustomMoModule customMoModule, final nb3 nb3Var, final String str) {
            cr3.f(customMoModule, "this$0");
            new c.e(customMoModule.g()).m(R.string.p4_search_clean_history_dialog_title).f(R.string.p4_search_clean_history_dialog_message).k(R.string.ok, new DialogInterface.OnClickListener() { // from class: o.o91
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    CustomMoModule.CustomActionHandler.y(nb3.this, str, dialogInterface, i);
                }
            }).h(R.string.cancel, new DialogInterface.OnClickListener() { // from class: o.f91
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    CustomMoModule.CustomActionHandler.x(nb3.this, str, dialogInterface, i);
                }
            }).p();
        }

        public static final void x(nb3 nb3Var, String str, DialogInterface dialogInterface, int i) {
            if (nb3Var != null) {
                nb3Var.a(str, false, null, true);
            }
        }

        public static final void y(nb3 nb3Var, String str, DialogInterface dialogInterface, int i) {
            SearchHistoryManager.d().b();
            q48.e(PhoenixApplication.y(), R.string.p4_search_clean_history_toast);
            if (nb3Var != null) {
                nb3Var.a(str, true, null, true);
            }
        }

        public static final void z(nb3 nb3Var, String str, CustomActionHandler customActionHandler, Throwable th) {
            cr3.f(customActionHandler, "this$0");
            ProductionEnv.throwExceptForDebugging(th);
            if (nb3Var != null) {
                nb3Var.a(str, false, null, true);
            }
            qr7 qr7Var = customActionHandler.a;
            if (qr7Var != null) {
                qr7Var.unsubscribe();
            }
            customActionHandler.a = null;
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, final String str2, final nb3 nb3Var) {
            List<b> i0;
            if (str != null) {
                try {
                    r5 = null;
                    ArrayList arrayList = null;
                    switch (str.hashCode()) {
                        case -1652591199:
                            if (str.equals("getSpeedDial")) {
                                rx.c o2 = SpeedDialUtil.o("browser");
                                final CustomMoModule customMoModule = CustomMoModule.this;
                                final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.webview.module.CustomMoModule$CustomActionHandler$handleAction$1
                                    {
                                        super(1);
                                    }

                                    @Override // o.vu2
                                    public final rx.c<? extends List<SpeeddialInfo>> invoke(ListPageResponse listPageResponse) {
                                        return com.snaptube.premium.sites.b.h(CustomMoModule.this.g()).t();
                                    }
                                };
                                rx.c F = o2.F(new pu2() { // from class: o.e91
                                    @Override // o.pu2
                                    public final Object call(Object obj) {
                                        rx.c u;
                                        u = CustomMoModule.CustomActionHandler.u(vu2.this, obj);
                                        return u;
                                    }
                                });
                                final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.webview.module.CustomMoModule$CustomActionHandler$handleAction$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // o.vu2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((List) obj);
                                        return dd8.a;
                                    }

                                    public final void invoke(List<SpeeddialInfo> list) {
                                        qr7 qr7Var;
                                        String e = g03.e(list);
                                        nb3 nb3Var2 = nb3.this;
                                        if (nb3Var2 != null) {
                                            nb3Var2.a(str2, !TextUtils.isEmpty(e), e, true);
                                        }
                                        qr7Var = this.a;
                                        if (qr7Var != null) {
                                            qr7Var.unsubscribe();
                                        }
                                        this.a = null;
                                    }
                                };
                                this.a = F.s0(new w3() { // from class: o.g91
                                    @Override // o.w3
                                    public final void call(Object obj) {
                                        CustomMoModule.CustomActionHandler.v(vu2.this, obj);
                                    }
                                }, new w3() { // from class: o.h91
                                    @Override // o.w3
                                    public final void call(Object obj) {
                                        CustomMoModule.CustomActionHandler.z(nb3.this, str2, this, (Throwable) obj);
                                    }
                                });
                                return;
                            }
                            break;
                        case -129796620:
                            if (str.equals("getAdParam")) {
                                HashMap hashMap = new HashMap();
                                ng7.d(CustomMoModule.this.g(), hashMap);
                                hashMap.put("adsEnabled", String.valueOf(PhoenixApplication.B().m()));
                                if (this.d.length() == 0) {
                                    AdvertisingIdClient.getAdvertisingId(CustomMoModule.this.g().getApplicationContext(), new a(hashMap, nb3Var, str2));
                                    return;
                                }
                                hashMap.put(GuardianManager.ADVERTISING_ID, this.d);
                                if (nb3Var != null) {
                                    nb3Var.a(str2, true, g03.e(hashMap), true);
                                    return;
                                }
                                return;
                            }
                            break;
                        case -117983491:
                            if (str.equals("watchLater")) {
                                if (!((com.snaptube.premium.app.a) fb1.a(CustomMoModule.this.g())).r().d()) {
                                    NavigationManager.i1(CustomMoModule.this.g(), jSONObject != null ? jSONObject.optString("from", null) : null, jSONObject != null ? jSONObject.optString("position", null) : null);
                                    if (nb3Var != null) {
                                        nb3Var.a(str2, false, "account login", true);
                                        return;
                                    }
                                    return;
                                } else {
                                    final ServiceEndpoint t = t(jSONObject != null ? jSONObject.optString("endPointString") : null, CommandType.REMOVE_FROM_WATCH_LATER);
                                    if (t == null) {
                                        if (nb3Var != null) {
                                            nb3Var.a(str2, false, "end point not found", true);
                                            return;
                                        }
                                        return;
                                    }
                                    final CustomMoModule customMoModule2 = CustomMoModule.this;
                                    rx.c x0 = rx.c.K(new Callable() { // from class: o.i91
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            Boolean A;
                                            A = CustomMoModule.CustomActionHandler.A(CustomMoModule.this, t);
                                            return A;
                                        }
                                    }).x0(q18.c);
                                    final CustomMoModule customMoModule3 = CustomMoModule.this;
                                    final vu2 vu2Var3 = new vu2() { // from class: com.snaptube.premium.webview.module.CustomMoModule$CustomActionHandler$handleAction$5
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // o.vu2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((Boolean) obj);
                                            return dd8.a;
                                        }

                                        public final void invoke(Boolean bool) {
                                            qr7 qr7Var;
                                            cr3.e(bool, DbParams.KEY_CHANNEL_RESULT);
                                            q48.l(CustomMoModule.this.g(), bool.booleanValue() ? R.string.add_to_watch_later_success : R.string.add_to_watch_later_failed);
                                            qr7Var = this.b;
                                            if (qr7Var != null) {
                                                qr7Var.unsubscribe();
                                            }
                                            this.b = null;
                                            nb3 nb3Var2 = nb3Var;
                                            if (nb3Var2 != null) {
                                                String str3 = str2;
                                                boolean booleanValue = bool.booleanValue();
                                                nb3Var2.a(str3, booleanValue, "service callback:" + bool, true);
                                            }
                                        }
                                    };
                                    w3 w3Var = new w3() { // from class: o.j91
                                        @Override // o.w3
                                        public final void call(Object obj) {
                                            CustomMoModule.CustomActionHandler.B(vu2.this, obj);
                                        }
                                    };
                                    final CustomMoModule customMoModule4 = CustomMoModule.this;
                                    this.b = x0.s0(w3Var, new w3() { // from class: o.k91
                                        @Override // o.w3
                                        public final void call(Object obj) {
                                            CustomMoModule.CustomActionHandler.C(CustomMoModule.this, this, nb3Var, str2, (Throwable) obj);
                                        }
                                    });
                                    return;
                                }
                            }
                            break;
                        case -75112431:
                            if (str.equals("getUUID")) {
                                String g = eb8.g(PhoenixApplication.y());
                                if (nb3Var != null) {
                                    nb3Var.a(str2, true, g, true);
                                    return;
                                }
                                return;
                            }
                            break;
                        case 663231715:
                            if (str.equals("setActivityStatus")) {
                                Boolean valueOf = jSONObject != null ? Boolean.valueOf(jSONObject.optBoolean("activityIsValid", false)) : null;
                                if (valueOf != null) {
                                    SupportMarketActivityManager.i.a().i(valueOf.booleanValue());
                                } else {
                                    SupportMarketActivityManager.i.a().i(false);
                                }
                                if (nb3Var != null) {
                                    nb3Var.a(str2, true, null, true);
                                    return;
                                }
                                return;
                            }
                            break;
                        case 786578773:
                            if (str.equals("getBadgedList")) {
                                BatchVideoSelectManager f = CustomMoModule.this.f();
                                if (f != null && (i0 = f.i0()) != null) {
                                    arrayList = new ArrayList(wu0.t(i0, 10));
                                    for (b bVar : i0) {
                                        arrayList.add(ri0.E(bVar.g()));
                                    }
                                }
                                if (nb3Var != null) {
                                    nb3Var.a(str2, true, g03.e(arrayList), true);
                                    return;
                                }
                                return;
                            }
                            break;
                            break;
                        case 1072256664:
                            if (str.equals("badgeVideo")) {
                                Card X1 = d79.X1((ContentCollection) g03.a(jSONObject != null ? jSONObject.optString("content", null) : null, ContentCollection.class), jSONObject != null ? jSONObject.optString("position", null) : null);
                                if (cr3.a(jSONObject != null ? Boolean.valueOf(jSONObject.optBoolean(MetricTracker.Object.BADGE)) : null, Boolean.TRUE)) {
                                    BatchVideoSelectManager f2 = CustomMoModule.this.f();
                                    if (f2 != null) {
                                        f2.s(X1, null, null);
                                    }
                                } else {
                                    BatchVideoSelectManager f3 = CustomMoModule.this.f();
                                    if (f3 != null) {
                                        f3.t0(X1);
                                    }
                                }
                                if (nb3Var != null) {
                                    nb3Var.a(str2, true, null, true);
                                    return;
                                }
                                return;
                            }
                            break;
                        case 1125623318:
                            if (str.equals("getSearchHistory")) {
                                List f4 = SearchHistoryManager.d().f();
                                if (nb3Var != null) {
                                    nb3Var.a(str2, true, g03.e(f4), true);
                                    return;
                                }
                                return;
                            }
                            break;
                        case 1135978511:
                            if (str.equals("trackEvent")) {
                                ReportPropertyBuilder.e().setAction(jSONObject != null ? jSONObject.optString("action", null) : null).setEventName(jSONObject != null ? jSONObject.optString(NotificationCompat.CATEGORY_EVENT, null) : null).addAllProperties(jSONObject != null ? jSONObject.optJSONObject("property") : null).reportEvent();
                                if (nb3Var != null) {
                                    nb3Var.a(str2, true, "reported", true);
                                    return;
                                }
                                return;
                            }
                            break;
                        case 1625213055:
                            if (str.equals("clearSearchHistory")) {
                                final CustomMoModule customMoModule5 = CustomMoModule.this;
                                q18.c(new Runnable() { // from class: o.n91
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        CustomMoModule.CustomActionHandler.w(CustomMoModule.this, nb3Var, str2);
                                    }
                                });
                                return;
                            }
                            break;
                        case 1661037721:
                            if (str.equals("getApkComment")) {
                                Context y = PhoenixApplication.y();
                                cr3.e(y, "getAppContext()");
                                JSONObject d = fm.d(y);
                                if (nb3Var != null) {
                                    nb3Var.a(str2, true, d != null ? d.toString() : null, true);
                                    return;
                                }
                                return;
                            }
                            break;
                        case 1704382043:
                            if (str.equals("getSearchResult")) {
                                String optString = jSONObject != null ? jSONObject.optString("query", null) : null;
                                String optString2 = jSONObject != null ? jSONObject.optString("from", null) : null;
                                rx.c x02 = th3.a.c(((com.snaptube.premium.activity.a) fb1.a(CustomMoModule.this.g())).w(), "videos", optString, jSONObject != null ? jSONObject.optString("uploadTime", null) : null, jSONObject != null ? jSONObject.optString("offset", null) : null, jSONObject != null ? jSONObject.optString(IntentUtil.DURATION, null) : null, optString2, null).x0(q18.c);
                                final vu2 vu2Var4 = new vu2() { // from class: com.snaptube.premium.webview.module.CustomMoModule$CustomActionHandler$handleAction$7
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // o.vu2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((SearchResult) obj);
                                        return dd8.a;
                                    }

                                    public final void invoke(SearchResult searchResult) {
                                        qr7 qr7Var;
                                        nb3 nb3Var2 = nb3.this;
                                        if (nb3Var2 != null) {
                                            nb3Var2.a(str2, true, g03.e(searchResult), true);
                                        }
                                        qr7Var = this.c;
                                        if (qr7Var != null) {
                                            qr7Var.unsubscribe();
                                        }
                                    }
                                };
                                this.c = x02.s0(new w3() { // from class: o.l91
                                    @Override // o.w3
                                    public final void call(Object obj) {
                                        CustomMoModule.CustomActionHandler.D(vu2.this, obj);
                                    }
                                }, new w3() { // from class: o.m91
                                    @Override // o.w3
                                    public final void call(Object obj) {
                                        CustomMoModule.CustomActionHandler.E(nb3.this, str2, this, (Throwable) obj);
                                    }
                                });
                                return;
                            }
                            break;
                        case 1715519532:
                            if (str.equals("getCommonParam")) {
                                Map e = ci6.e(1);
                                if (nb3Var != null) {
                                    nb3Var.a(str2, true, g03.e(e), true);
                                    return;
                                }
                                return;
                            }
                            break;
                        case 1811096719:
                            if (str.equals("getUserInfo")) {
                                ih3.b c = PhoenixApplication.B().b().r().c();
                                if (c == null) {
                                    if (nb3Var != null) {
                                        nb3Var.a(str2, false, null, true);
                                        return;
                                    }
                                    return;
                                } else if (TextUtils.isEmpty(c.c())) {
                                    if (nb3Var != null) {
                                        nb3Var.a(str2, false, null, true);
                                        return;
                                    }
                                    return;
                                } else if (nb3Var != null) {
                                    nb3Var.a(str2, true, g03.e(c), true);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            break;
                    }
                } catch (Exception e2) {
                    if (nb3Var != null) {
                        nb3Var.a(str2, false, "Error happened: " + e2, true);
                    }
                    ProductionEnv.throwExceptForDebugging(e2);
                    return;
                }
            }
            if (nb3Var != null) {
                nb3Var.a(str2, false, "Unsupported method", true);
            }
        }

        public final ServiceEndpoint t(String str, CommandType commandType) {
            List<ServiceEndpoint> list;
            if (str != null && (list = (List) g03.b(str, new TypeToken<List<? extends ServiceEndpoint>>() { // from class: com.snaptube.premium.webview.module.CustomMoModule$CustomActionHandler$getServiceEndpoint$1$endPoints$1
            }.getType())) != null) {
                cr3.e(list, "endPoints");
                for (ServiceEndpoint serviceEndpoint : list) {
                    if (serviceEndpoint.getType() == commandType) {
                        return serviceEndpoint;
                    }
                }
                return null;
            }
            return null;
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public CustomMoModule(Context context, Handler handler) {
        cr3.f(context, "context");
        cr3.f(handler, "handler");
        this.d = context;
        this.e = handler;
        CustomActionHandler customActionHandler = new CustomActionHandler();
        this.f = customActionHandler;
        d("getSpeedDial", customActionHandler);
        d("getBadgedList", customActionHandler);
        d("badgeVideo", customActionHandler);
        d("watchLater", customActionHandler);
        d("trackEvent", customActionHandler);
        d("getSearchResult", customActionHandler);
        d("getSearchHistory", customActionHandler);
        d("clearSearchHistory", customActionHandler);
        d("getCommonParam", customActionHandler);
        d("getAdParam", customActionHandler);
        d("getUserInfo", customActionHandler);
        d("getUUID", customActionHandler);
        d("setActivityStatus", customActionHandler);
        d("getApkComment", customActionHandler);
    }

    public final BatchVideoSelectManager f() {
        return this.g;
    }

    public final Context g() {
        return this.d;
    }

    public final void h(BatchVideoSelectManager batchVideoSelectManager) {
        this.g = batchVideoSelectManager;
    }
}
