package me.haiku.client.setting;

public class BooleanSetting extends Setting<Boolean> {
    public BooleanSetting(String name, boolean defaultValue) {
        super(name, defaultValue);
    }

    @Override
    public SettingType getType() {
        return SettingType.BOOLEAN;
    }
}
