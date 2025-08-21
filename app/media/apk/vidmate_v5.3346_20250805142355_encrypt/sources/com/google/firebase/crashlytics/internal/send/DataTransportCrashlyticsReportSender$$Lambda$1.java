package com.google.firebase.crashlytics.internal.send;

import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import l0.h;
import s1.i;
/* loaded from: classes.dex */
final /* synthetic */ class DataTransportCrashlyticsReportSender$$Lambda$1 implements h {

    /* renamed from: a  reason: collision with root package name */
    public final i f959a;

    /* renamed from: b  reason: collision with root package name */
    public final CrashlyticsReportWithSessionId f960b;

    public DataTransportCrashlyticsReportSender$$Lambda$1(i iVar, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId) {
        this.f959a = iVar;
        this.f960b = crashlyticsReportWithSessionId;
    }

    public static h lambdaFactory$(i iVar, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId) {
        return new DataTransportCrashlyticsReportSender$$Lambda$1(iVar, crashlyticsReportWithSessionId);
    }

    @Override // l0.h
    public void onSchedule(Exception exc) {
        i iVar = this.f959a;
        CrashlyticsReportWithSessionId crashlyticsReportWithSessionId = this.f960b;
        CrashlyticsReportJsonTransform crashlyticsReportJsonTransform = DataTransportCrashlyticsReportSender.f955b;
        if (exc != null) {
            iVar.b(exc);
        } else {
            iVar.c(crashlyticsReportWithSessionId);
        }
    }
}
