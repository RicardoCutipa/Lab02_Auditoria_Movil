package o;

import com.google.protobuf.ProtoSyntax;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class br7 implements ir4 {
    private final int[] checkInitialized;
    private final com.google.protobuf.b0 defaultInstance;
    private final com.google.protobuf.o[] fields;
    private final boolean messageSetWireFormat;
    private final ProtoSyntax syntax;

    public br7(ProtoSyntax protoSyntax, boolean z, int[] iArr, com.google.protobuf.o[] oVarArr, Object obj) {
        this.syntax = protoSyntax;
        this.messageSetWireFormat = z;
        this.checkInitialized = iArr;
        this.fields = oVarArr;
        this.defaultInstance = (com.google.protobuf.b0) com.google.protobuf.s.checkNotNull(obj, "defaultInstance");
    }

    public static a newBuilder() {
        return new a();
    }

    public int[] getCheckInitialized() {
        return this.checkInitialized;
    }

    @Override // o.ir4
    public com.google.protobuf.b0 getDefaultInstance() {
        return this.defaultInstance;
    }

    public com.google.protobuf.o[] getFields() {
        return this.fields;
    }

    @Override // o.ir4
    public ProtoSyntax getSyntax() {
        return this.syntax;
    }

    @Override // o.ir4
    public boolean isMessageSetWireFormat() {
        return this.messageSetWireFormat;
    }

    public static a newBuilder(int i) {
        return new a(i);
    }

    /* loaded from: classes2.dex */
    public static final class a {
        private int[] checkInitialized;
        private Object defaultInstance;
        private final List<com.google.protobuf.o> fields;
        private boolean messageSetWireFormat;
        private ProtoSyntax syntax;
        private boolean wasBuilt;

        public a() {
            this.checkInitialized = null;
            this.fields = new ArrayList();
        }

        public br7 build() {
            if (!this.wasBuilt) {
                if (this.syntax != null) {
                    this.wasBuilt = true;
                    Collections.sort(this.fields);
                    return new br7(this.syntax, this.messageSetWireFormat, this.checkInitialized, (com.google.protobuf.o[]) this.fields.toArray(new com.google.protobuf.o[0]), this.defaultInstance);
                }
                throw new IllegalStateException("Must specify a proto syntax");
            }
            throw new IllegalStateException("Builder can only build once");
        }

        public void withCheckInitialized(int[] iArr) {
            this.checkInitialized = iArr;
        }

        public void withDefaultInstance(Object obj) {
            this.defaultInstance = obj;
        }

        public void withField(com.google.protobuf.o oVar) {
            if (!this.wasBuilt) {
                this.fields.add(oVar);
                return;
            }
            throw new IllegalStateException("Builder can only build once");
        }

        public void withMessageSetWireFormat(boolean z) {
            this.messageSetWireFormat = z;
        }

        public void withSyntax(ProtoSyntax protoSyntax) {
            this.syntax = (ProtoSyntax) com.google.protobuf.s.checkNotNull(protoSyntax, "syntax");
        }

        public a(int i) {
            this.checkInitialized = null;
            this.fields = new ArrayList(i);
        }
    }
}
