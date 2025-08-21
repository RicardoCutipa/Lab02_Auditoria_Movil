package com.snaptube.premium.share;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.share.model.ShareParamsConfig;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o.ai;
import o.bo6;
import o.bv8;
import o.d03;
import o.di2;
import o.hb9;
import o.nf3;
import o.o77;
import o.og8;
import o.ru0;
import o.s18;
import o.y67;
import o.y77;
/* loaded from: classes4.dex */
public class f {
    public static final String[] a = {"com.whatsapp", "com.android.bluetooth", "com.mediatek.bluetooth", "com.google.android.bluetooth", "com.lenovo.anyshare", "com.lenovo.anyshare.gps", "com.sec.android.app.FileShareClient", "com.sec.android.app.FileTransferClient", "com.samsung.android.app.FileShareClient", "com.dewmobile.kuaiya", "com.dewmobile.kuaiya.play", "cn.andouya", "com.estrongs.android.pop", "com.google.android.apps.docs", "cn.xender", "com.cshare", "com.cshare.free", "com.dropbox.android", "com.forshared", "com.flyingottersoftware.mega", "nz.mega.android", "com.mediafire.android"};
    public static final String[] b = {"com.whatsapp", "com.facebook.katana", "com.instagram.android", "com.facebook.orca", "com.twitter.android", "com.android.mms", "com.viber.voip", "jp.naver.line.android", "com.sec.android.app.memo", "com.samsung.android.app.memo", "com.sec.chaton", "com.google.android.gm", "com.android.email", "com.bsb.hike", "com.google.android.apps.plus", "com.google.android.talk", "com.tencent.mm", "org.telegram.messenger", "com.evernote", "com.tencent.mobileqq", "com.tencent.qqlite", "com.sina.weibo", "com.tumblr", "com.google.android.apps.messaging", "com.bbm"};
    public static final String[] c = {"com.whatsapp", "com.android.bluetooth", "com.google.android.bluetooth", "com.facebook.katana", "com.instagram.android", "com.facebook.orca", "com.twitter.android", "com.android.mms", "com.mediatek.bluetooth"};
    public static final String[] d = {"com.whatsapp", "com.facebook.katana", "com.instagram.android", "com.facebook.orca", "com.twitter.android", "com.android.mms"};
    public static final String[] e = {"com.android.bluetooth", "com.mediatek.bluetooth", "com.google.android.bluetooth", "com.whatsapp"};
    public static final String[] f = {"com.android.bluetooth", "com.mediatek.bluetooth", "com.google.android.bluetooth", "com.whatsapp"};
    public static final ShareParamsConfig g = C("key.share_param_config");
    public static final ShareParamsConfig h = C("key.share_param_config_download");
    public static final ShareParamsConfig i = C("key.share_param_config_local");
    public static Map j = new HashMap();
    public static List k;
    public static List l;
    public static y67 m;

    public static List A(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new y77.a().k("copy link").h(u("copy link")).f(y("copy link")).g(z(null, "copy link")).j(new y67("copy link", "copy link")).i());
        if (!hb9.q(str) && hb9.t(str) && K(context, str)) {
            arrayList.add(new y77.a().k("share video file").h(u("share video file")).f(y("share video file")).g(z(null, "share video file")).j(new y67("share video file", "share video file")).i());
        }
        return arrayList;
    }

    public static List B(Context context) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(di2.a);
        return o(x(P(context, intent, false)));
    }

    public static ShareParamsConfig C(String str) {
        try {
            return (ShareParamsConfig) d03.b(Config.l1(str, null), ShareParamsConfig.class);
        } catch (Exception e2) {
            ProductionEnv.logException("ShareConfigParseException", e2);
            return null;
        }
    }

    public static List D(Context context) {
        String[] strArr;
        List E = E(context, false);
        ArrayList arrayList = new ArrayList();
        for (String str : b) {
            Iterator it2 = E.iterator();
            while (it2.hasNext()) {
                ResolveInfo resolveInfo = (ResolveInfo) it2.next();
                if (resolveInfo.activityInfo.packageName.equals(str)) {
                    arrayList.add(resolveInfo);
                    it2.remove();
                }
            }
        }
        arrayList.addAll(E);
        return arrayList;
    }

    public static List E(Context context, boolean z) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        return P(context, intent, z);
    }

    public static void F(Context context) {
        if (ru0.c(k)) {
            m = new y67((int) R.drawable.abc_ic_menu_copy_mtrl_am_alpha, (int) R.string.share_copy_url);
            k = o(D(context));
        }
    }

    public static boolean G(String str) {
        Boolean bool = (Boolean) j.get(str);
        if (bool != null && bool.equals(Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public static boolean H(String str) {
        if (!TextUtils.equals("com.android.bluetooth", str) && !TextUtils.equals("com.mediatek.bluetooth", str) && !TextUtils.equals("com.google.android.bluetooth", str)) {
            return false;
        }
        return true;
    }

    public static boolean I(int i2) {
        if (i2 != 0 && !og8.m(i2)) {
            return false;
        }
        return true;
    }

    public static boolean J(String str) {
        return TextUtils.equals("getsnap.link", og8.g(str));
    }

    public static boolean K(Context context, String str) {
        if (hb9.B(str) && !hb9.p(context)) {
            return false;
        }
        return true;
    }

    public static void L(String str, SharePopupFragment.ShareType shareType, SharePopupFragment.DialogType dialogType) {
        String name;
        nf3 property = new ReportPropertyBuilder().setEventName("Share").setAction("show").setProperty("from", str);
        if (shareType == null) {
            shareType = SharePopupFragment.ShareType.TYPE_UNKNOWN;
        }
        nf3 property2 = property.setProperty("share_type", shareType.name());
        if (dialogType != null) {
            name = dialogType.name();
        } else {
            name = SharePopupFragment.DialogType.DIALOG_TYPE_UNKNOWN.name();
        }
        property2.setProperty("dialog_type", name).reportEvent();
    }

    public static void M(String str, SharePopupFragment.ShareType shareType, SharePopupFragment.DialogType dialogType, String str2) {
        String name;
        nf3 addAllProperties = new ReportPropertyBuilder().setEventName("Share").setAction("show").setProperty("from", str).addAllProperties(str2);
        if (shareType == null) {
            shareType = SharePopupFragment.ShareType.TYPE_UNKNOWN;
        }
        nf3 property = addAllProperties.setProperty("share_type", shareType.name());
        if (dialogType != null) {
            name = dialogType.name();
        } else {
            name = SharePopupFragment.DialogType.DIALOG_TYPE_UNKNOWN.name();
        }
        property.setProperty("dialog_type", name).reportEvent();
    }

    public static void N(String str, SharePopupFragment.ShareType shareType, String str2, String str3, ShareDetailInfo shareDetailInfo) {
        O(str, "success", shareType, str2, str3, shareDetailInfo);
    }

    public static void O(String str, String str2, SharePopupFragment.ShareType shareType, String str3, String str4, ShareDetailInfo shareDetailInfo) {
        String name;
        if (TextUtils.isEmpty(str3)) {
            str3 = "unknown";
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = "unknown";
        }
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        nf3 property = reportPropertyBuilder.setEventName("Share").setAction(str2).setProperty("from", str);
        if (shareType != null) {
            name = shareType.name();
        } else {
            name = SharePopupFragment.ShareType.TYPE_UNKNOWN.name();
        }
        property.setProperty("share_type", name).setProperty("position_source", str4).setProperty("share_dest", str3);
        if (shareDetailInfo != null) {
            reportPropertyBuilder.setProperty("content_id", shareDetailInfo.a).setProperty("snap_list_id", shareDetailInfo.b).setProperty("creator_id", shareDetailInfo.c).setProperty("category", shareDetailInfo.d).setProperty("editor", shareDetailInfo.e).setProperty("title", shareDetailInfo.f).setProperty("content_url", shareDetailInfo.g).setProperty("position_source", shareDetailInfo.h).addAllProperties(shareDetailInfo.i);
        }
        bo6.K().g(reportPropertyBuilder);
    }

    public static List P(Context context, Intent intent, boolean z) {
        ActivityInfo activityInfo;
        ApplicationInfo applicationInfo;
        ArrayList arrayList = new ArrayList();
        if (context != null && context.getPackageManager() != null) {
            for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent, 0)) {
                if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null && (applicationInfo = activityInfo.applicationInfo) != null && (activityInfo.labelRes != 0 || resolveInfo.labelRes != 0 || applicationInfo.labelRes != 0)) {
                    if (activityInfo.icon != 0 || resolveInfo.icon != 0 || applicationInfo.icon != 0) {
                        if (!TextUtils.isEmpty(activityInfo.packageName) && (z || !resolveInfo.activityInfo.packageName.equals(context.getPackageName()))) {
                            if (!resolveInfo.activityInfo.packageName.equals("com.google.android.apps.docs") || !resolveInfo.activityInfo.name.equals("com.google.android.apps.docs.drive.clipboard.SendTextToClipboardActivity")) {
                                arrayList.add(resolveInfo);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static void Q(String str, boolean z) {
        j.put(str, Boolean.valueOf(z));
    }

    public static String a(String str, String str2) {
        if (J(str2)) {
            try {
                return og8.a(str2, "share_arg3", str);
            } catch (Throwable th) {
                ProductionEnv.throwExceptForDebugging("ShortLinkAppendDestException", th);
                return str2;
            }
        }
        return str2;
    }

    public static void b(Context context, Intent intent, String str, String str2, String str3) {
        if (str != null && str2 != null) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            try {
                File file = new File(str2);
                File file2 = new File(str);
                if (file.exists() && file2.exists()) {
                    arrayList.add(GenericFileProvider.b(context, Uri.fromFile(file)));
                    arrayList.add(GenericFileProvider.b(context, Uri.fromFile(file2)));
                }
            } catch (Exception e2) {
                ProductionEnv.throwExceptForDebugging("ShareFileException", s18.a(e2, new RuntimeException("Share file failed")));
            }
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
            intent.setType("*/*");
            intent.addFlags(268435456);
            intent.addFlags(67108864);
            intent.putExtra("skip_preview", true);
            intent.putExtra("android.intent.extra.TEXT", str3);
            intent.addFlags(1);
            intent.setAction("android.intent.action.SEND_MULTIPLE");
        }
    }

    public static void c(Context context, Intent intent, o77 o77Var, String str, boolean z) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        if (o77Var != null) {
            if (!TextUtils.isEmpty(o77Var.b)) {
                arrayList.add(GenericFileProvider.b(context, Uri.fromFile(new File(o77Var.b))));
            }
            if (!TextUtils.isEmpty(o77Var.b) && z && !TextUtils.isEmpty(o77Var.a)) {
                arrayList.add(GenericFileProvider.b(context, Uri.fromFile(new File(o77Var.a))));
            }
        }
        if (!arrayList.isEmpty()) {
            intent.putExtra("skip_preview", true);
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
            intent.setType("*/*");
            intent.setAction("android.intent.action.SEND_MULTIPLE");
        } else {
            intent.setType("text/plain");
            intent.setAction("android.intent.action.SEND");
        }
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.addFlags(1);
    }

    public static void d(Context context, Intent intent, String str, String str2) {
        intent.setType("video/*");
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        f(context, intent, str, "video/*");
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("android.intent.extra.TEXT", str2);
        }
    }

    public static void e(String str) {
        try {
            ((ClipboardManager) PhoenixApplication.y().getSystemService("clipboard")).setPrimaryClip(new ClipData("shareMessage", new String[]{"text/plain"}, new ClipData.Item(str)));
        } catch (Exception e2) {
            ProductionEnv.logException("SetPrimaryClipException", e2);
        }
        if (!ai.d()) {
            bv8.h(R.string.share_url_copied, 1);
        }
    }

    public static void f(Context context, Intent intent, String str, String str2) {
        GenericFileProvider.d(intent, context, Uri.fromFile(new File(str)), "android.intent.extra.STREAM", str2);
    }

    public static List g(Context context) {
        List list = l;
        if (list == null || list.isEmpty()) {
            l = B(context);
        }
        ArrayList arrayList = new ArrayList(l.size());
        arrayList.addAll(l);
        y67 y67Var = m;
        if (y67Var != null) {
            arrayList.remove(y67Var);
        }
        return arrayList;
    }

    public static List h() {
        return t();
    }

    public static List i(Context context) {
        return n(context, "*/*", c);
    }

    public static List j(Context context, String str, String[] strArr) {
        List n = n(context, str, strArr);
        n.add(new y77.a().k("system share").h(u("system share")).f(y("system share")).g(z(null, "system share")).j(new y67("system share", "system share")).i());
        return n;
    }

    public static List k(Context context) {
        return n(context, di2.a, c);
    }

    public static List l(Context context) {
        return n(context, "audio/*", c);
    }

    public static List m(Context context) {
        List n = n(context, "text/plain", d);
        n.add(new y77.a().k("system share").h(u("system share")).f(y("system share")).g(z(null, "system share")).j(new y67("system share", "system share")).i());
        return n;
    }

    public static List n(Context context, String str, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(str);
        List P = P(context, intent, false);
        for (String str2 : strArr) {
            y77 p = p(context, str2);
            if (p == null) {
                Iterator it2 = P.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ResolveInfo resolveInfo = (ResolveInfo) it2.next();
                        if (resolveInfo.activityInfo.packageName.equals(str2)) {
                            arrayList.add(new y77.a().k(str2).h(u(str2)).f(y(str2)).g(z(resolveInfo, str2)).j(new y67(0, 0, resolveInfo)).i());
                            it2.remove();
                            break;
                        }
                    }
                }
            } else {
                arrayList.add(p);
            }
        }
        return arrayList;
    }

    public static List o(List list) {
        ActivityInfo activityInfo;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ResolveInfo resolveInfo = (ResolveInfo) it2.next();
                if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null && activityInfo.applicationInfo != null) {
                    arrayList.add(new y67(0, 0, resolveInfo));
                }
            }
            if (m != null) {
                if (arrayList.size() > 5) {
                    arrayList.add(5, m);
                } else {
                    arrayList.add(m);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static y77 p(Context context, String str) {
        if (!Config.w4() || TextUtils.isEmpty(str) || !str.startsWith("st_plugin_")) {
            return null;
        }
        return new y77.a().k(str).h(u(str)).f(y(str)).g(z(null, str)).j(new y67(str, str)).i();
    }

    public static List q(Context context) {
        F(context);
        ArrayList arrayList = new ArrayList();
        if (ru0.c(k)) {
            return arrayList;
        }
        for (y67 y67Var : k) {
            if (y67Var != m) {
                arrayList.add(y67Var);
            }
        }
        return arrayList;
    }

    public static List r(Context context) {
        F(context);
        ArrayList arrayList = new ArrayList();
        if (ru0.c(k)) {
            return arrayList;
        }
        for (y67 y67Var : k) {
            if (y67Var != m) {
                arrayList.add(y67Var);
            }
        }
        y67 y67Var2 = new y67(y("copy link"), R.string.share_copy_url, null, "copy link", "copy link");
        if (arrayList.size() > 5) {
            arrayList.add(5, y67Var2);
        } else {
            arrayList.add(y67Var2);
        }
        return arrayList;
    }

    public static List s(Context context) {
        return n(context, "video/*", c);
    }

    public static List t() {
        List list = k;
        if (list != null && !list.isEmpty()) {
            return k;
        }
        return new ArrayList();
    }

    public static int u(String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        int i2 = R.color.share_background_color;
        if (!isEmpty) {
            str.hashCode();
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1846385765:
                    if (str.equals("share link")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1547699361:
                    if (str.equals("com.whatsapp")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -716376573:
                    if (str.equals("com.mediatek.bluetooth")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -695601689:
                    if (str.equals("com.android.mms")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case -612596741:
                    if (str.equals("watch later")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case -489939742:
                    if (str.equals("share video file")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case -341579449:
                    if (str.equals("com.google.android.bluetooth")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 714499313:
                    if (str.equals("com.facebook.katana")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 908140028:
                    if (str.equals("com.facebook.orca")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 1447252421:
                    if (str.equals("copy link")) {
                        c2 = '\t';
                        break;
                    }
                    break;
                case 1691845215:
                    if (str.equals("remove watch later")) {
                        c2 = '\n';
                        break;
                    }
                    break;
                case 1948807874:
                    if (str.equals("com.android.bluetooth")) {
                        c2 = 11;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                case 4:
                case 5:
                case '\t':
                case '\n':
                    i2 = R.color.share_custom_color;
                    break;
                case 1:
                    i2 = R.color.share_whatsapp_color;
                    break;
                case 2:
                case 6:
                case 11:
                    i2 = R.color.share_bluetooth_color;
                    break;
                case 3:
                    i2 = R.color.share_mms_color;
                    break;
                case 7:
                case '\b':
                    i2 = R.color.share_facebook_color;
                    break;
            }
        }
        return PhoenixApplication.y().getResources().getColor(i2);
    }

    public static String v(String str) {
        Context y = PhoenixApplication.y();
        if (!TextUtils.isEmpty(str)) {
            str.hashCode();
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1633196647:
                    if (str.equals("st_plugin_transfer")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -716376573:
                    if (str.equals("com.mediatek.bluetooth")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -341579449:
                    if (str.equals("com.google.android.bluetooth")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 1948807874:
                    if (str.equals("com.android.bluetooth")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 2145662638:
                    if (str.equals("system share")) {
                        c2 = 4;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    return y.getResources().getString(R.string.data_free_hint);
                case 1:
                case 2:
                case 3:
                    return y.getResources().getString(R.string.share_bluetooth_hint);
                case 4:
                    return y.getResources().getString(R.string.share_more_hint);
            }
        }
        return "";
    }

    public static List w() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new y77.a().k("share link").h(u("share link")).f(y("share link")).g(z(null, "share link")).j(new y67("share link", "share link")).i());
        arrayList.add(new y77.a().k("copy link").h(u("copy link")).f(y("copy link")).g(z(null, "copy link")).j(new y67("copy link", "copy link")).i());
        return arrayList;
    }

    public static List x(List list) {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        for (String str : a) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ResolveInfo resolveInfo = (ResolveInfo) it2.next();
                if (resolveInfo.activityInfo.packageName.equals(str)) {
                    arrayList.add(resolveInfo);
                    it2.remove();
                }
            }
        }
        arrayList.addAll(list);
        return arrayList;
    }

    public static int y(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1846385765:
                if (str.equals("share link")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1633196647:
                if (str.equals("st_plugin_transfer")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1547699361:
                if (str.equals("com.whatsapp")) {
                    c2 = 2;
                    break;
                }
                break;
            case -716376573:
                if (str.equals("com.mediatek.bluetooth")) {
                    c2 = 3;
                    break;
                }
                break;
            case -695601689:
                if (str.equals("com.android.mms")) {
                    c2 = 4;
                    break;
                }
                break;
            case -662003450:
                if (str.equals("com.instagram.android")) {
                    c2 = 5;
                    break;
                }
                break;
            case -612596741:
                if (str.equals("watch later")) {
                    c2 = 6;
                    break;
                }
                break;
            case -489939742:
                if (str.equals("share video file")) {
                    c2 = 7;
                    break;
                }
                break;
            case -341579449:
                if (str.equals("com.google.android.bluetooth")) {
                    c2 = '\b';
                    break;
                }
                break;
            case -260229718:
                if (str.equals("system share apk")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 10619783:
                if (str.equals("com.twitter.android")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 714499313:
                if (str.equals("com.facebook.katana")) {
                    c2 = 11;
                    break;
                }
                break;
            case 908140028:
                if (str.equals("com.facebook.orca")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 1447252421:
                if (str.equals("copy link")) {
                    c2 = '\r';
                    break;
                }
                break;
            case 1691845215:
                if (str.equals("remove watch later")) {
                    c2 = 14;
                    break;
                }
                break;
            case 1948807874:
                if (str.equals("com.android.bluetooth")) {
                    c2 = 15;
                    break;
                }
                break;
            case 2145662638:
                if (str.equals("system share")) {
                    c2 = 16;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return R.drawable.ic_share_link;
            case 1:
                return R.drawable.ic_snaptube_colored;
            case 2:
                return R.drawable.ic_wacleaner_colored;
            case 3:
            case '\b':
            case 15:
                return R.drawable.ic_bluetooth_colored;
            case 4:
                return R.drawable.ic_message_colored;
            case 5:
                return R.drawable.ic_instagram_colored;
            case 6:
                return R.drawable.ic_watchlater;
            case 7:
                return R.drawable.ic_document;
            case '\t':
                return R.drawable.ic_app_colored;
            case '\n':
                return R.drawable.ic_twiiter_colored;
            case 11:
                return R.drawable.ic_facebook_colored;
            case '\f':
                return R.drawable.ic_share_messager;
            case '\r':
                return R.drawable.ic_copy;
            case 14:
                return R.drawable.ic_remove_watch_later;
            case 16:
                return R.drawable.ic_more_colored;
            default:
                return 0;
        }
    }

    public static String z(ResolveInfo resolveInfo, String str) {
        String str2;
        Context y = PhoenixApplication.y();
        if (!TextUtils.isEmpty(str)) {
            str.hashCode();
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1846385765:
                    if (str.equals("share link")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1633196647:
                    if (str.equals("st_plugin_transfer")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -612596741:
                    if (str.equals("watch later")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -489939742:
                    if (str.equals("share video file")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case -260229718:
                    if (str.equals("system share apk")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 1447252421:
                    if (str.equals("copy link")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 1691845215:
                    if (str.equals("remove watch later")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 2145662638:
                    if (str.equals("system share")) {
                        c2 = 7;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    str2 = y.getResources().getString(R.string.share_popup_link_icon);
                    break;
                case 1:
                    str2 = y.getResources().getString(R.string.fast_transfer_hint);
                    break;
                case 2:
                    str2 = y.getResources().getString(R.string.youtube_menu_watch_later);
                    break;
                case 3:
                    str2 = y.getResources().getString(R.string.share_video_file_icon);
                    break;
                case 4:
                    str2 = y.getResources().getString(R.string.apk);
                    break;
                case 5:
                    str2 = y.getResources().getString(R.string.share_copy_url);
                    break;
                case 6:
                    str2 = y.getResources().getString(R.string.remove_from_watch_later);
                    break;
                case 7:
                    str2 = y.getResources().getString(R.string.share_by_system);
                    break;
            }
            if (!TextUtils.isEmpty(str2) && resolveInfo != null) {
                return resolveInfo.loadLabel(y.getPackageManager()).toString();
            }
        }
        str2 = "";
        return !TextUtils.isEmpty(str2) ? str2 : str2;
    }
}
