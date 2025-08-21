package com.snaptube.premium.extractor;

import com.snaptube.premium.extractor.TraceContext;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.List;
/* loaded from: classes4.dex */
public class ExtractorException extends Exception {
    private String mExtractorType;
    private List<TraceContext.a> traceItems;

    public ExtractorException(Throwable th, String str) {
        super(th);
        this.mExtractorType = str;
    }

    public String getExtractorType() {
        return this.mExtractorType;
    }

    public void setTraceItems(List<TraceContext.a> list) {
        this.traceItems = list;
    }

    public void writeTraceItemsToStream(PrintWriter printWriter) {
        try {
            List<TraceContext.a> list = this.traceItems;
            if (list != null) {
                for (TraceContext.a aVar : list) {
                    printWriter.write("id: ");
                    printWriter.println(aVar.a());
                    printWriter.write("type: ");
                    printWriter.println(aVar.d());
                    printWriter.write("timestamp: ");
                    printWriter.println(aVar.c());
                    printWriter.write("message: ");
                    printWriter.println(aVar.b());
                }
            }
            printWriter.flush();
            try {
                printWriter.close();
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            if (printWriter != null) {
                try {
                    printWriter.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    public void writeTraceItemsToStream(OutputStream outputStream) {
        writeTraceItemsToStream(new PrintWriter(new OutputStreamWriter(outputStream)));
    }
}
