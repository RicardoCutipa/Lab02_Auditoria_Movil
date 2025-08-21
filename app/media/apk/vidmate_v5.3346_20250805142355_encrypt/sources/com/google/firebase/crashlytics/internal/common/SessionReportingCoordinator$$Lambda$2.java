package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.Comparator;
/* loaded from: classes.dex */
final /* synthetic */ class SessionReportingCoordinator$$Lambda$2 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public static final SessionReportingCoordinator$$Lambda$2 f669a = new SessionReportingCoordinator$$Lambda$2();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((CrashlyticsReport.CustomAttribute) obj).getKey().compareTo(((CrashlyticsReport.CustomAttribute) obj2).getKey());
    }
}
