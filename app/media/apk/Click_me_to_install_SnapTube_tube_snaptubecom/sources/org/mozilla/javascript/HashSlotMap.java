package org.mozilla.javascript;

import java.util.Iterator;
import java.util.LinkedHashMap;
import org.mozilla.javascript.ScriptableObject;
/* loaded from: classes5.dex */
public class HashSlotMap implements SlotMap {
    private final LinkedHashMap<Object, ScriptableObject.Slot> map = new LinkedHashMap<>();

    /* renamed from: org.mozilla.javascript.HashSlotMap$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$mozilla$javascript$ScriptableObject$SlotAccess;

        static {
            int[] iArr = new int[ScriptableObject.SlotAccess.values().length];
            $SwitchMap$org$mozilla$javascript$ScriptableObject$SlotAccess = iArr;
            try {
                iArr[ScriptableObject.SlotAccess.QUERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$mozilla$javascript$ScriptableObject$SlotAccess[ScriptableObject.SlotAccess.MODIFY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$mozilla$javascript$ScriptableObject$SlotAccess[ScriptableObject.SlotAccess.MODIFY_CONST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$mozilla$javascript$ScriptableObject$SlotAccess[ScriptableObject.SlotAccess.MODIFY_GETTER_SETTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$mozilla$javascript$ScriptableObject$SlotAccess[ScriptableObject.SlotAccess.CONVERT_ACCESSOR_TO_DATA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private ScriptableObject.Slot createSlot(Object obj, int i, Object obj2, ScriptableObject.SlotAccess slotAccess) {
        ScriptableObject.Slot slot;
        ScriptableObject.Slot slot2;
        ScriptableObject.Slot slot3 = this.map.get(obj2);
        if (slot3 != null) {
            if (slotAccess == ScriptableObject.SlotAccess.MODIFY_GETTER_SETTER && !(slot3 instanceof ScriptableObject.GetterSlot)) {
                slot2 = new ScriptableObject.GetterSlot(obj2, slot3.indexOrHash, slot3.getAttributes());
            } else if (slotAccess == ScriptableObject.SlotAccess.CONVERT_ACCESSOR_TO_DATA && (slot3 instanceof ScriptableObject.GetterSlot)) {
                slot2 = new ScriptableObject.Slot(obj2, slot3.indexOrHash, slot3.getAttributes());
            } else if (slotAccess == ScriptableObject.SlotAccess.MODIFY_CONST) {
                return null;
            } else {
                return slot3;
            }
            slot2.value = slot3.value;
            this.map.put(obj2, slot2);
            return slot2;
        }
        if (slotAccess == ScriptableObject.SlotAccess.MODIFY_GETTER_SETTER) {
            slot = new ScriptableObject.GetterSlot(obj, i, 0);
        } else {
            slot = new ScriptableObject.Slot(obj, i, 0);
        }
        if (slotAccess == ScriptableObject.SlotAccess.MODIFY_CONST) {
            slot.setAttributes(13);
        }
        addSlot(slot);
        return slot;
    }

    @Override // org.mozilla.javascript.SlotMap
    public void addSlot(ScriptableObject.Slot slot) {
        Object obj = slot.name;
        if (obj == null) {
            obj = String.valueOf(slot.indexOrHash);
        }
        this.map.put(obj, slot);
    }

    @Override // org.mozilla.javascript.SlotMap
    public ScriptableObject.Slot get(Object obj, int i, ScriptableObject.SlotAccess slotAccess) {
        Object obj2;
        if (obj == null) {
            obj2 = String.valueOf(i);
        } else {
            obj2 = obj;
        }
        ScriptableObject.Slot slot = this.map.get(obj2);
        int i2 = AnonymousClass1.$SwitchMap$org$mozilla$javascript$ScriptableObject$SlotAccess[slotAccess.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5 && !(slot instanceof ScriptableObject.GetterSlot)) {
                        return slot;
                    }
                } else if (slot instanceof ScriptableObject.GetterSlot) {
                    return slot;
                }
            } else if (slot != null) {
                return slot;
            }
            return createSlot(obj, i, obj2, slotAccess);
        }
        return slot;
    }

    @Override // org.mozilla.javascript.SlotMap
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<ScriptableObject.Slot> iterator() {
        return this.map.values().iterator();
    }

    @Override // org.mozilla.javascript.SlotMap
    public ScriptableObject.Slot query(Object obj, int i) {
        if (obj == null) {
            obj = String.valueOf(i);
        }
        return this.map.get(obj);
    }

    @Override // org.mozilla.javascript.SlotMap
    public void remove(Object obj, int i) {
        Object obj2;
        if (obj == null) {
            obj2 = String.valueOf(i);
        } else {
            obj2 = obj;
        }
        ScriptableObject.Slot slot = this.map.get(obj2);
        if (slot != null) {
            if ((slot.getAttributes() & 4) != 0) {
                if (!Context.getContext().isStrictMode()) {
                    return;
                }
                throw ScriptRuntime.typeError1("msg.delete.property.with.configurable.false", obj);
            }
            this.map.remove(obj2);
        }
    }

    @Override // org.mozilla.javascript.SlotMap
    public int size() {
        return this.map.size();
    }
}
