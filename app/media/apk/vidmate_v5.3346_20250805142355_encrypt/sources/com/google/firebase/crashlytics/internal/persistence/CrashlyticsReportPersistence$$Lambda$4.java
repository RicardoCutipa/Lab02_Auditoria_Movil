package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.nio.charset.Charset;
import java.util.Comparator;
/* loaded from: classes.dex */
final /* synthetic */ class CrashlyticsReportPersistence$$Lambda$4 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public static final CrashlyticsReportPersistence$$Lambda$4 f913a = new CrashlyticsReportPersistence$$Lambda$4();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Charset charset = CrashlyticsReportPersistence.f900g;
        String name = ((File) obj).getName();
        int i6 = CrashlyticsReportPersistence.f901h;
        return name.substring(0, i6).compareTo(((File) obj2).getName().substring(0, i6));
    }
}
