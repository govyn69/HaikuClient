package me.haiku.client.setting;

public class KeybindSetting extends Setting<Integer> {
    public KeybindSetting(String name, int defaultKey) {
        super(name, defaultKey);
    }

    @Override
    public SettingType getType() {
        return SettingType.KEYBIND;
    }
}
