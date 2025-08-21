package o;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.ProtoSyntax;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
/* loaded from: classes2.dex */
public final class rh4 implements wu6 {
    private static final jr4 EMPTY_FACTORY = new a();
    private final jr4 messageInfoFactory;

    /* loaded from: classes2.dex */
    public class a implements jr4 {
        @Override // o.jr4
        public boolean isSupported(Class<?> cls) {
            return false;
        }

        @Override // o.jr4
        public ir4 messageInfoFor(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    /* loaded from: classes2.dex */
    public static class b implements jr4 {
        private jr4[] factories;

        public b(jr4... jr4VarArr) {
            this.factories = jr4VarArr;
        }

        @Override // o.jr4
        public boolean isSupported(Class<?> cls) {
            for (jr4 jr4Var : this.factories) {
                if (jr4Var.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // o.jr4
        public ir4 messageInfoFor(Class<?> cls) {
            jr4[] jr4VarArr;
            for (jr4 jr4Var : this.factories) {
                if (jr4Var.isSupported(cls)) {
                    return jr4Var.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    public rh4() {
        this(getDefaultMessageInfoFactory());
    }

    private static jr4 getDefaultMessageInfoFactory() {
        return new b(yw2.getInstance(), getDescriptorMessageInfoFactory());
    }

    private static jr4 getDescriptorMessageInfoFactory() {
        try {
            return (jr4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(QuickDownloadConfigProvider.METHOD_GET_INSTANCE, null).invoke(null, null);
        } catch (Exception unused) {
            return EMPTY_FACTORY;
        }
    }

    private static boolean isProto2(ir4 ir4Var) {
        if (ir4Var.getSyntax() == ProtoSyntax.PROTO2) {
            return true;
        }
        return false;
    }

    private static <T> com.google.protobuf.i0 newSchema(Class<T> cls, ir4 ir4Var) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            if (isProto2(ir4Var)) {
                return com.google.protobuf.d0.newSchema(cls, ir4Var, k45.lite(), com.google.protobuf.w.lite(), com.google.protobuf.j0.unknownFieldSetLiteSchema(), q92.lite(), vh4.lite());
            }
            return com.google.protobuf.d0.newSchema(cls, ir4Var, k45.lite(), com.google.protobuf.w.lite(), com.google.protobuf.j0.unknownFieldSetLiteSchema(), null, vh4.lite());
        } else if (isProto2(ir4Var)) {
            return com.google.protobuf.d0.newSchema(cls, ir4Var, k45.full(), com.google.protobuf.w.full(), com.google.protobuf.j0.proto2UnknownFieldSetSchema(), q92.full(), vh4.full());
        } else {
            return com.google.protobuf.d0.newSchema(cls, ir4Var, k45.full(), com.google.protobuf.w.full(), com.google.protobuf.j0.proto3UnknownFieldSetSchema(), null, vh4.full());
        }
    }

    @Override // o.wu6
    public <T> com.google.protobuf.i0 createSchema(Class<T> cls) {
        com.google.protobuf.j0.requireGeneratedMessage(cls);
        ir4 messageInfoFor = this.messageInfoFactory.messageInfoFor(cls);
        if (messageInfoFor.isMessageSetWireFormat()) {
            if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
                return com.google.protobuf.e0.newSchema(com.google.protobuf.j0.unknownFieldSetLiteSchema(), q92.lite(), messageInfoFor.getDefaultInstance());
            }
            return com.google.protobuf.e0.newSchema(com.google.protobuf.j0.proto2UnknownFieldSetSchema(), q92.full(), messageInfoFor.getDefaultInstance());
        }
        return newSchema(cls, messageInfoFor);
    }

    private rh4(jr4 jr4Var) {
        this.messageInfoFactory = (jr4) com.google.protobuf.s.checkNotNull(jr4Var, "messageInfoFactory");
    }
}
