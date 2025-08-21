package com.snaptube.dataadapter.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes3.dex */
public final class SettingOption<T> {
    private final List<SettingChoice> choices;
    private final Map<String, Object> extraData;
    private final SettingOptionType type;
    private final T value;

    /* loaded from: classes3.dex */
    public static class SettingOptionBuilder<T> {
        private ArrayList<SettingChoice> choices;
        private ArrayList<String> extraData$key;
        private ArrayList<Object> extraData$value;
        private SettingOptionType type;
        private T value;

        public SettingOption<T> build() {
            int size;
            List emptyList;
            int size2;
            Map emptyMap;
            int i;
            ArrayList<SettingChoice> arrayList = this.choices;
            if (arrayList == null) {
                size = 0;
            } else {
                size = arrayList.size();
            }
            if (size != 0) {
                if (size != 1) {
                    emptyList = Collections.unmodifiableList(new ArrayList(this.choices));
                } else {
                    emptyList = Collections.singletonList(this.choices.get(0));
                }
            } else {
                emptyList = Collections.emptyList();
            }
            ArrayList<String> arrayList2 = this.extraData$key;
            if (arrayList2 == null) {
                size2 = 0;
            } else {
                size2 = arrayList2.size();
            }
            if (size2 != 0) {
                if (size2 != 1) {
                    if (this.extraData$key.size() < 1073741824) {
                        i = this.extraData$key.size() + 1 + ((this.extraData$key.size() - 3) / 3);
                    } else {
                        i = Integer.MAX_VALUE;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(i);
                    for (int i2 = 0; i2 < this.extraData$key.size(); i2++) {
                        linkedHashMap.put(this.extraData$key.get(i2), this.extraData$value.get(i2));
                    }
                    emptyMap = Collections.unmodifiableMap(linkedHashMap);
                } else {
                    emptyMap = Collections.singletonMap(this.extraData$key.get(0), this.extraData$value.get(0));
                }
            } else {
                emptyMap = Collections.emptyMap();
            }
            return new SettingOption<>(this.value, emptyList, this.type, emptyMap);
        }

        public SettingOptionBuilder<T> choice(SettingChoice settingChoice) {
            if (this.choices == null) {
                this.choices = new ArrayList<>();
            }
            this.choices.add(settingChoice);
            return this;
        }

        public SettingOptionBuilder<T> choices(Collection<? extends SettingChoice> collection) {
            if (collection != null) {
                if (this.choices == null) {
                    this.choices = new ArrayList<>();
                }
                this.choices.addAll(collection);
                return this;
            }
            throw new NullPointerException("choices cannot be null");
        }

        public SettingOptionBuilder<T> clearChoices() {
            ArrayList<SettingChoice> arrayList = this.choices;
            if (arrayList != null) {
                arrayList.clear();
            }
            return this;
        }

        public SettingOptionBuilder<T> clearExtraData() {
            ArrayList<String> arrayList = this.extraData$key;
            if (arrayList != null) {
                arrayList.clear();
                this.extraData$value.clear();
            }
            return this;
        }

        public SettingOptionBuilder<T> extraData(String str, Object obj) {
            if (this.extraData$key == null) {
                this.extraData$key = new ArrayList<>();
                this.extraData$value = new ArrayList<>();
            }
            this.extraData$key.add(str);
            this.extraData$value.add(obj);
            return this;
        }

        public String toString() {
            T t = this.value;
            ArrayList<SettingChoice> arrayList = this.choices;
            SettingOptionType settingOptionType = this.type;
            ArrayList<String> arrayList2 = this.extraData$key;
            ArrayList<Object> arrayList3 = this.extraData$value;
            return "SettingOption.SettingOptionBuilder(value=" + t + ", choices=" + arrayList + ", type=" + settingOptionType + ", extraData$key=" + arrayList2 + ", extraData$value=" + arrayList3 + ")";
        }

        public SettingOptionBuilder<T> type(SettingOptionType settingOptionType) {
            this.type = settingOptionType;
            return this;
        }

        public SettingOptionBuilder<T> value(T t) {
            this.value = t;
            return this;
        }

        public SettingOptionBuilder<T> extraData(Map<? extends String, ? extends Object> map) {
            if (map != null) {
                if (this.extraData$key == null) {
                    this.extraData$key = new ArrayList<>();
                    this.extraData$value = new ArrayList<>();
                }
                for (Map.Entry<? extends String, ? extends Object> entry : map.entrySet()) {
                    this.extraData$key.add(entry.getKey());
                    this.extraData$value.add(entry.getValue());
                }
                return this;
            }
            throw new NullPointerException("extraData cannot be null");
        }
    }

    public SettingOption(T t, List<SettingChoice> list, SettingOptionType settingOptionType, Map<String, Object> map) {
        this.value = t;
        this.choices = list;
        this.type = settingOptionType;
        this.extraData = map;
    }

    public static <T> SettingOptionBuilder<T> builder() {
        return new SettingOptionBuilder<>();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SettingOption)) {
            return false;
        }
        SettingOption settingOption = (SettingOption) obj;
        T value = getValue();
        Object value2 = settingOption.getValue();
        if (value != null ? !value.equals(value2) : value2 != null) {
            return false;
        }
        List<SettingChoice> choices = getChoices();
        List<SettingChoice> choices2 = settingOption.getChoices();
        if (choices != null ? !choices.equals(choices2) : choices2 != null) {
            return false;
        }
        SettingOptionType type = getType();
        SettingOptionType type2 = settingOption.getType();
        if (type != null ? !type.equals(type2) : type2 != null) {
            return false;
        }
        Map<String, Object> extraData = getExtraData();
        Map<String, Object> extraData2 = settingOption.getExtraData();
        if (extraData != null ? extraData.equals(extraData2) : extraData2 == null) {
            return true;
        }
        return false;
    }

    public List<SettingChoice> getChoices() {
        return this.choices;
    }

    public Map<String, Object> getExtraData() {
        return this.extraData;
    }

    public SettingOptionType getType() {
        return this.type;
    }

    public T getValue() {
        return this.value;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        T value = getValue();
        int i = 43;
        if (value == null) {
            hashCode = 43;
        } else {
            hashCode = value.hashCode();
        }
        List<SettingChoice> choices = getChoices();
        int i2 = (hashCode + 59) * 59;
        if (choices == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = choices.hashCode();
        }
        int i3 = i2 + hashCode2;
        SettingOptionType type = getType();
        int i4 = i3 * 59;
        if (type == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = type.hashCode();
        }
        int i5 = i4 + hashCode3;
        Map<String, Object> extraData = getExtraData();
        int i6 = i5 * 59;
        if (extraData != null) {
            i = extraData.hashCode();
        }
        return i6 + i;
    }

    public String toString() {
        T value = getValue();
        List<SettingChoice> choices = getChoices();
        SettingOptionType type = getType();
        Map<String, Object> extraData = getExtraData();
        return "SettingOption(value=" + value + ", choices=" + choices + ", type=" + type + ", extraData=" + extraData + ")";
    }

    public SettingOption<T> withChoices(List<SettingChoice> list) {
        if (this.choices == list) {
            return this;
        }
        return new SettingOption<>(this.value, list, this.type, this.extraData);
    }

    public SettingOption<T> withExtraData(Map<String, Object> map) {
        if (this.extraData == map) {
            return this;
        }
        return new SettingOption<>(this.value, this.choices, this.type, map);
    }

    public SettingOption<T> withType(SettingOptionType settingOptionType) {
        if (this.type == settingOptionType) {
            return this;
        }
        return new SettingOption<>(this.value, this.choices, settingOptionType, this.extraData);
    }

    public SettingOption<T> withValue(T t) {
        if (this.value == t) {
            return this;
        }
        return new SettingOption<>(t, this.choices, this.type, this.extraData);
    }
}
