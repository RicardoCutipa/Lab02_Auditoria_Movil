package com.google.firebase.crashlytics.internal.report.network;

import c.b;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.common.ResponseParser;
import com.google.firebase.crashlytics.internal.network.HttpMethod;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.report.model.CreateReportRequest;
import com.google.firebase.crashlytics.internal.report.model.Report;
import com.google.firebase.crashlytics.internal.settings.network.AbstractAppSpiCall;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
/* loaded from: classes.dex */
public class NativeCreateReportSpiCall extends AbstractSpiCall implements CreateReportSpiCall {
    public final String e;

    public NativeCreateReportSpiCall(String str, String str2, HttpRequestFactory httpRequestFactory, String str3) {
        super(str, str2, httpRequestFactory, HttpMethod.POST);
        this.e = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall
    public boolean invoke(CreateReportRequest createReportRequest, boolean z5) {
        File[] files;
        if (z5) {
            HttpRequest a6 = a(Collections.emptyMap());
            String str = createReportRequest.googleAppId;
            StringBuilder c6 = b.c(AbstractSpiCall.CRASHLYTICS_USER_AGENT);
            c6.append(CrashlyticsCore.getVersion());
            a6.header(AbstractSpiCall.HEADER_USER_AGENT, c6.toString()).header(AbstractSpiCall.HEADER_CLIENT_TYPE, AbstractSpiCall.ANDROID_CLIENT_TYPE).header(AbstractSpiCall.HEADER_CLIENT_VERSION, this.e).header(AbstractSpiCall.HEADER_GOOGLE_APP_ID, str);
            String str2 = createReportRequest.organizationId;
            Report report = createReportRequest.report;
            if (str2 != null) {
                a6.part(AbstractAppSpiCall.ORGANIZATION_ID_PARAM, str2);
            }
            a6.part("report_id", report.getIdentifier());
            for (File file : report.getFiles()) {
                if (file.getName().equals("minidump")) {
                    a6.part("minidump_file", file.getName(), "application/octet-stream", file);
                } else if (file.getName().equals("metadata")) {
                    a6.part("crash_meta_file", file.getName(), "application/octet-stream", file);
                } else if (file.getName().equals("binaryImages")) {
                    a6.part("binary_images_file", file.getName(), "application/octet-stream", file);
                } else if (file.getName().equals("session")) {
                    a6.part("session_meta_file", file.getName(), "application/octet-stream", file);
                } else if (file.getName().equals("app")) {
                    a6.part("app_meta_file", file.getName(), "application/octet-stream", file);
                } else if (file.getName().equals("device")) {
                    a6.part("device_meta_file", file.getName(), "application/octet-stream", file);
                } else if (file.getName().equals("os")) {
                    a6.part("os_meta_file", file.getName(), "application/octet-stream", file);
                } else if (file.getName().equals("user")) {
                    a6.part("user_meta_file", file.getName(), "application/octet-stream", file);
                } else if (file.getName().equals("logs")) {
                    a6.part("logs_file", file.getName(), "application/octet-stream", file);
                } else if (file.getName().equals("keys")) {
                    a6.part("keys_file", file.getName(), "application/octet-stream", file);
                }
            }
            Logger logger = Logger.getLogger();
            StringBuilder c7 = b.c("Sending report to: ");
            c7.append(this.f491a);
            logger.d(c7.toString());
            try {
                int code = a6.execute().code();
                Logger.getLogger().d("Result was: " + code);
                if (ResponseParser.parse(code) != 0) {
                    return false;
                }
                return true;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        throw new RuntimeException("An invalid data collection token was used.");
    }
}
