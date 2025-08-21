package o;

import android.content.Intent;
import android.net.Uri;
import com.dayuwuxian.em.api.proto.FixedIcon;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import java.util.Map;
/* loaded from: classes3.dex */
public abstract class qm2 {
    public static final Card a(FixedIcon fixedIcon, String str, int i) {
        String str2;
        cr3.f(fixedIcon, "<this>");
        cr3.f(str, "category");
        nv3 nv3Var = new nv3();
        Map<String, String> map = fixedIcon.meta_data;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                nv3Var.t(entry.getKey(), entry.getValue());
            }
        }
        Intent b = dq3.b(Uri.parse(fixedIcon.intent).buildUpon().appendQueryParameter("fixed_icon_id", String.valueOf(fixedIcon.id)).build().toString());
        if (b != null) {
            b.putExtra("report_meta", nv3Var.toString());
        }
        if (b != null) {
            b.putExtra(IntentUtil.POS, str);
        }
        if (i == 1518 && b != null) {
            b.putExtra(IntentUtil.COVER_URL, fixedIcon.background);
        }
        ei0 w = ei0.x().w(Integer.valueOf(i));
        if (b != null) {
            str2 = b.toUri(1);
        } else {
            str2 = null;
        }
        Card k = w.a(str2).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, fixedIcon.name).g(20006, fixedIcon.icon).g(20002, fixedIcon.background).k();
        cr3.e(k, "newBuilder()\n    .cardId… background)\n    .build()");
        return k;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089 A[LOOP:1: B:33:0x0083->B:35:0x0089, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.wandoujia.em.common.protomodel.ListPageResponse b(com.dayuwuxian.em.api.proto.FixedIconPagedList r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.qm2.b(com.dayuwuxian.em.api.proto.FixedIconPagedList, java.lang.String):com.wandoujia.em.common.protomodel.ListPageResponse");
    }
}
