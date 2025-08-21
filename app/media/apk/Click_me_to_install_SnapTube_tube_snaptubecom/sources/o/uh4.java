package o;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.util.Map;
/* loaded from: classes4.dex */
public final class uh4 extends ProtoAdapter {
    public final ProtoAdapter a;
    public final ProtoAdapter b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh4(ProtoAdapter protoAdapter, ProtoAdapter protoAdapter2) {
        super(FieldEncoding.LENGTH_DELIMITED, ve6.b(Map.Entry.class), (String) null, protoAdapter2.getSyntax());
        cr3.f(protoAdapter, "keyAdapter");
        cr3.f(protoAdapter2, "valueAdapter");
        this.a = protoAdapter;
        this.b = protoAdapter2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    /* renamed from: a */
    public Map.Entry decode(ProtoReader protoReader) {
        cr3.f(protoReader, "reader");
        throw new UnsupportedOperationException();
    }

    @Override // com.squareup.wire.ProtoAdapter
    /* renamed from: b */
    public void encode(ProtoWriter protoWriter, Map.Entry entry) {
        cr3.f(protoWriter, "writer");
        cr3.f(entry, "value");
        this.a.encodeWithTag(protoWriter, 1, entry.getKey());
        this.b.encodeWithTag(protoWriter, 2, entry.getValue());
    }

    @Override // com.squareup.wire.ProtoAdapter
    /* renamed from: c */
    public int encodedSize(Map.Entry entry) {
        cr3.f(entry, "value");
        return this.a.encodedSizeWithTag(1, entry.getKey()) + this.b.encodedSizeWithTag(2, entry.getValue());
    }

    public final ProtoAdapter d() {
        return this.a;
    }

    public final ProtoAdapter e() {
        return this.b;
    }

    @Override // com.squareup.wire.ProtoAdapter
    /* renamed from: f */
    public Map.Entry redact(Map.Entry entry) {
        cr3.f(entry, "value");
        throw new UnsupportedOperationException();
    }
}
