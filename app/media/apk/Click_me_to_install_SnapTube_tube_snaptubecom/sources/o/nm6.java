package o;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.MessageBinding;
import java.util.Map;
import okio.ByteString;
/* loaded from: classes4.dex */
public final class nm6 implements MessageBinding {
    public final ex3 a;
    public final Class b;
    public final Map c;
    public final String d;
    public final Syntax e;

    public nm6(ex3 ex3Var, Class cls, Map map, String str, Syntax syntax) {
        cr3.f(ex3Var, "messageType");
        cr3.f(cls, "builderType");
        cr3.f(map, "fields");
        cr3.f(syntax, "syntax");
        this.a = ex3Var;
        this.b = cls;
        this.c = map;
        this.d = str;
        this.e = syntax;
    }

    @Override // com.squareup.wire.internal.MessageBinding
    /* renamed from: a */
    public void addUnknownField(Message.Builder builder, int i, FieldEncoding fieldEncoding, Object obj) {
        cr3.f(builder, "builder");
        cr3.f(fieldEncoding, "fieldEncoding");
        builder.addUnknownField(i, fieldEncoding, obj);
    }

    @Override // com.squareup.wire.internal.MessageBinding
    /* renamed from: b */
    public Message build(Message.Builder builder) {
        cr3.f(builder, "builder");
        return builder.build();
    }

    @Override // com.squareup.wire.internal.MessageBinding
    /* renamed from: c */
    public void clearUnknownFields(Message.Builder builder) {
        cr3.f(builder, "builder");
        builder.clearUnknownFields();
    }

    @Override // com.squareup.wire.internal.MessageBinding
    /* renamed from: d */
    public int getCachedSerializedSize(Message message) {
        cr3.f(message, "message");
        return message.getCachedSerializedSize$wire_runtime();
    }

    @Override // com.squareup.wire.internal.MessageBinding
    /* renamed from: e */
    public Message.Builder newBuilder() {
        Object newInstance = this.b.newInstance();
        cr3.e(newInstance, "builderType.newInstance()");
        return (Message.Builder) newInstance;
    }

    @Override // com.squareup.wire.internal.MessageBinding
    /* renamed from: f */
    public void setCachedSerializedSize(Message message, int i) {
        cr3.f(message, "message");
        message.setCachedSerializedSize$wire_runtime(i);
    }

    @Override // com.squareup.wire.internal.MessageBinding
    /* renamed from: g */
    public ByteString unknownFields(Message message) {
        cr3.f(message, "message");
        return message.unknownFields();
    }

    @Override // com.squareup.wire.internal.MessageBinding
    public Map getFields() {
        return this.c;
    }

    @Override // com.squareup.wire.internal.MessageBinding
    public ex3 getMessageType() {
        return this.a;
    }

    @Override // com.squareup.wire.internal.MessageBinding
    public Syntax getSyntax() {
        return this.e;
    }

    @Override // com.squareup.wire.internal.MessageBinding
    public String getTypeUrl() {
        return this.d;
    }
}
