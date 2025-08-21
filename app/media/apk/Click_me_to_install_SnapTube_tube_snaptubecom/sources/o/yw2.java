package o;

import com.google.protobuf.GeneratedMessageLite;
/* loaded from: classes2.dex */
public class yw2 implements jr4 {
    private static final yw2 instance = new yw2();

    private yw2() {
    }

    public static yw2 getInstance() {
        return instance;
    }

    @Override // o.jr4
    public boolean isSupported(Class<?> cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }

    @Override // o.jr4
    public ir4 messageInfoFor(Class<?> cls) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            try {
                return (ir4) GeneratedMessageLite.getDefaultInstance(cls.asSubclass(GeneratedMessageLite.class)).buildMessageInfo();
            } catch (Exception e) {
                throw new RuntimeException("Unable to get message info for " + cls.getName(), e);
            }
        }
        throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
    }
}
