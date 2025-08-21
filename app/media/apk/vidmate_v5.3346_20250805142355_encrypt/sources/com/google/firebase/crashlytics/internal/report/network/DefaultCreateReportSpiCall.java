package com.google.firebase.crashlytics.internal.report.network;

import c.b;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.common.ResponseParser;
import com.google.firebase.crashlytics.internal.network.HttpMethod;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.network.HttpResponse;
import com.google.firebase.crashlytics.internal.report.model.CreateReportRequest;
import com.google.firebase.crashlytics.internal.report.model.Report;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
/* loaded from: classes.dex */
public class DefaultCreateReportSpiCall extends AbstractSpiCall implements CreateReportSpiCall {
    public final String e;

    public DefaultCreateReportSpiCall(String str, String str2, HttpRequestFactory httpRequestFactory, String str3) {
        super(str, str2, httpRequestFactory, HttpMethod.POST);
        this.e = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall
    public boolean invoke(CreateReportRequest createReportRequest, boolean z5) {
        File[] files;
        HttpRequest httpRequest;
        HttpResponse execute;
        if (z5) {
            HttpRequest header = a(Collections.emptyMap()).header(AbstractSpiCall.HEADER_GOOGLE_APP_ID, createReportRequest.googleAppId).header(AbstractSpiCall.HEADER_CLIENT_TYPE, AbstractSpiCall.ANDROID_CLIENT_TYPE).header(AbstractSpiCall.HEADER_CLIENT_VERSION, this.e);
            for (Map.Entry<String, String> entry : createReportRequest.report.getCustomHeaders().entrySet()) {
                header = header.header(entry);
            }
            Report report = createReportRequest.report;
            HttpRequest part = header.part("report[identifier]", report.getIdentifier());
            if (report.getFiles().length == 1) {
                Logger logger = Logger.getLogger();
                StringBuilder c6 = b.c("Adding single file ");
                c6.append(report.getFileName());
                c6.append(" to report ");
                c6.append(report.getIdentifier());
                logger.d(c6.toString());
                httpRequest = part.part("report[file]", report.getFileName(), "application/octet-stream", report.getFile());
            } else {
                int i6 = 0;
                for (File file : report.getFiles()) {
                    Logger logger2 = Logger.getLogger();
                    StringBuilder c7 = b.c("Adding file ");
                    c7.append(file.getName());
                    c7.append(" to report ");
                    c7.append(report.getIdentifier());
                    logger2.d(c7.toString());
                    part = part.part("report[file" + i6 + "]", file.getName(), "application/octet-stream", file);
                    i6++;
                }
                httpRequest = part;
            }
            Logger logger3 = Logger.getLogger();
            StringBuilder c8 = b.c("Sending report to: ");
            c8.append(this.f491a);
            logger3.d(c8.toString());
            try {
                int code = httpRequest.execute().code();
                Logger.getLogger().d("Create report request ID: " + execute.header(AbstractSpiCall.HEADER_REQUEST_ID));
                Logger.getLogger().d("Result was: " + code);
                if (ResponseParser.parse(code) == 0) {
                    return true;
                }
                return false;
            } catch (IOException e) {
                Logger.getLogger().e("Create report HTTP request failed.", e);
                throw new RuntimeException(e);
            }
        }
        throw new RuntimeException("An invalid data collection token was used.");
    }
}
