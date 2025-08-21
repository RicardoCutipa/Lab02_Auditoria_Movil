package com.google.firebase.crashlytics.internal.send;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import l0.b;
import l0.d;
import l0.e;
import l0.f;
import m0.a;
import o0.n;
import s1.h;
import s1.i;
/* loaded from: classes.dex */
public class DataTransportCrashlyticsReportSender {

    /* renamed from: b  reason: collision with root package name */
    public static final CrashlyticsReportJsonTransform f955b = new CrashlyticsReportJsonTransform();

    /* renamed from: c  reason: collision with root package name */
    public static final String f956c = a("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* renamed from: d  reason: collision with root package name */
    public static final String f957d = a("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");
    public static final e<CrashlyticsReport, byte[]> e;

    /* renamed from: a  reason: collision with root package name */
    public final f<CrashlyticsReport> f958a;

    static {
        e<CrashlyticsReport, byte[]> eVar;
        eVar = DataTransportCrashlyticsReportSender$$Lambda$2.f961a;
        e = eVar;
    }

    public DataTransportCrashlyticsReportSender(f fVar) {
        this.f958a = fVar;
    }

    public static String a(String str, String str2) {
        int length = str.length() - str2.length();
        if (length >= 0 && length <= 1) {
            StringBuilder sb = new StringBuilder(str2.length() + str.length());
            for (int i6 = 0; i6 < str.length(); i6++) {
                sb.append(str.charAt(i6));
                if (str2.length() > i6) {
                    sb.append(str2.charAt(i6));
                }
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("Invalid input received");
    }

    public static DataTransportCrashlyticsReportSender create(Context context) {
        n.b(context);
        return new DataTransportCrashlyticsReportSender(n.a().c(new a(f956c, f957d)).a("FIREBASE_CRASHLYTICS_REPORT", new b("json"), e));
    }

    public h<CrashlyticsReportWithSessionId> sendReport(CrashlyticsReportWithSessionId crashlyticsReportWithSessionId) {
        CrashlyticsReport report = crashlyticsReportWithSessionId.getReport();
        i iVar = new i();
        this.f958a.b(new l0.a(report, d.HIGHEST), DataTransportCrashlyticsReportSender$$Lambda$1.lambdaFactory$(iVar, crashlyticsReportWithSessionId));
        return iVar.f4360a;
    }
}
