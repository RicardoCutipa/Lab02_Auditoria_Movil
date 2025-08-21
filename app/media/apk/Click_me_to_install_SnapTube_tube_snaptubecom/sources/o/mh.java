package o;

import java.util.logging.Handler;
import java.util.logging.LogRecord;
/* loaded from: classes5.dex */
public final class mh extends Handler {
    public static final mh a = new mh();

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        int b;
        cr3.f(logRecord, "record");
        lh lhVar = lh.a;
        String loggerName = logRecord.getLoggerName();
        cr3.e(loggerName, "record.loggerName");
        b = nh.b(logRecord);
        String message = logRecord.getMessage();
        cr3.e(message, "record.message");
        lhVar.a(loggerName, b, message, logRecord.getThrown());
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }
}
