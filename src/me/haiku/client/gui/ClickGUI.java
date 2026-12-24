package me.haiku.client.gui;

import me.haiku.client.HaikuClient;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import me.haiku.client.setting.ColorSetting;
import me.haiku.client.setting.ModeSetting;
import me.haiku.client.setting.NumberSetting;
import me.haiku.client.setting.Setting;
import me.haiku.client.setting.SettingType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class ClickGUI extends GuiScreen {
    private static final Minecraft mc = Minecraft.getMinecraft();
    private int guiLeft;
    private int guiTop;
    private boolean dragging;
    private int dragX, dragY;
    private String searchText = "";
    private Category selectedCategory = Category.COMBAT;
    private int scrollOffset;
    private Module keybindTarget = null;

    public ClickGUI() {
        this.guiLeft = 100;
        this.guiTop = 100;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        ScaledResolution res = new ScaledResolution(mc);

        drawRect(guiLeft, guiTop, guiLeft + 400, guiTop + 300, 0xFF0F0F0F);
        drawGradientRect(guiLeft, guiTop, guiLeft + 400, guiTop + 25, 0xFFFFD700, 0xFFFFFFFF);
        mc.fontRendererObj.drawStringWithShadow("HAIKU", guiLeft + 10, guiTop + 5, 0xFF000000);

        int catX = guiLeft + 5;
        int catY = guiTop + 35;
        for (Category cat : Category.values()) {
            boolean selected = selectedCategory == cat;
            int color = selected ? 0xFFFFD700 : 0xFF555555;
            drawRect(catX, catY, catX + 80, catY + 20, selected ? 0xFF222222 : 0xFF1A1A1A);
            mc.fontRendererObj.drawStringWithShadow(cat.getName(), catX + 5, catY + 5, color);
            catY += 25;
        }

        drawRect(guiLeft + 95, guiTop + 35, guiLeft + 390, guiTop + 50, 0xFF222222);
        mc.fontRendererObj.drawStringWithShadow(searchText, guiLeft + 100, guiTop + 40, 0xFFFFFFFF);

        int modY = guiTop + 60;
        List<Module> mods = new ArrayList<>();
        for (Module mod : HaikuClient.INSTANCE.moduleManager.getModules()) {
            if (mod.getCategory() == selectedCategory && mod.getName().toLowerCase().contains(searchText.toLowerCase())) {
                mods.add(mod);
            }
        }
        for (Module mod : mods) {
            boolean enabled = mod.isEnabled();
            boolean isKeybindTarget = (keybindTarget == mod);
            int color = enabled ? 0xFFFFD700 : (isKeybindTarget ? 0xFF55FF55 : 0xFF555555);
            drawRect(guiLeft + 95, modY, guiLeft + 390, modY + 18, enabled ? 0xFF2A2A2A : 0xFF222222);
            String label = isKeybindTarget ? "PRESS KEY..." : mod.getName();
            mc.fontRendererObj.drawStringWithShadow(label, guiLeft + 100, modY + 3, color);
            String kb = keyName(mod.getKeybind());
            mc.fontRendererObj.drawStringWithShadow("[" + kb + "]", guiLeft + 350 - mc.fontRendererObj.getStringWidth("[" + kb + "]"), modY + 3, 0xFFD0D0D0);
            modY += 20;
        }

        drawGradientString("Haiku", 5, 5, 0xFFFFD700, 0xFFFFFFFF);
        mc.fontRendererObj.drawStringWithShadow("FPS: " + mc.debug.split(" ")[0], 5, 15, 0xFFFFFFFF);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) throws java.io.IOException {
        if (button == 0) {
            dragging = true;
            dragX = mouseX - guiLeft;
            dragY = mouseY - guiTop;
            int catY = guiTop + 35;
            for (Category cat : Category.values()) {
                if (mouseX >= guiLeft + 5 && mouseX <= guiLeft + 85 &&
                    mouseY >= catY && mouseY <= catY + 20) {
                    selectedCategory = cat;
                }
                catY += 25;
            }
            int modY = guiTop + 60;
            for (Module mod : HaikuClient.INSTANCE.moduleManager.getModules()) {
                if (mod.getCategory() == selectedCategory &&
                    mouseX >= guiLeft + 95 && mouseX <= guiLeft + 390 &&
                    mouseY >= modY && mouseY <= modY + 18) {
                    if (keybindTarget == mod) {
                        keybindTarget = null;
                    } else {
                        keybindTarget = null;
                        mod.toggle();
                    }
                }
                modY += 20;
            }
        } else if (button == 1) {
            int modY = guiTop + 60;
            for (Module mod : HaikuClient.INSTANCE.moduleManager.getModules()) {
                if (mod.getCategory() == selectedCategory &&
                    mouseX >= guiLeft + 95 && mouseX <= guiLeft + 390 &&
                    mouseY >= modY && mouseY <= modY + 18) {
                    keybindTarget = mod;
                    mc.displayGuiScreen(new GuiModuleSettings(mod));
                    return;
                }
                modY += 20;
            }
        }
        super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void onGuiClosed() {}

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    public void handleKeyboardInput() throws java.io.IOException {
        super.handleKeyboardInput();
        if (keybindTarget != null && Keyboard.isKeyDown(Keyboard.KEY_ESCAPE)) {
            keybindTarget = null;
            return;
        }
        if (keybindTarget != null) {
            int key = Keyboard.getEventKey();
            if (Keyboard.getEventKeyState() && key != 0 && key != Keyboard.KEY_ESCAPE) {
                keybindTarget.setKeybind(key);
                HaikuClient.INSTANCE.keyBindManager.registerKeybind(key, keybindTarget);
                keybindTarget = null;
            }
        }
    }

    private String keyName(int key) {
        if (key == 0) return "None";
        return Keyboard.getKeyName(key);
    }

    private void drawGradientRect(int left, int top, int right, int bottom, int startColor, int endColor) {
        GL11Push();
        GL11EnableBlend();
        GL11DisableTexture();
        GL11ShadeSmooth();
        GL11BeginQuads();
        GL11Color(startColor);
        GL11Vertex2f(left, top);
        GL11Vertex2f(right, top);
        GL11Color(endColor);
        GL11Vertex2f(right, bottom);
        GL11Vertex2f(left, bottom);
        GL11End();
        GL11ShadeFlat();
        GL11EnableTexture();
        GL11DisableBlend();
        GL11Pop();
    }

    private void drawGradientString(String text, int x, int y, int startColor, int endColor) {
        mc.fontRendererObj.drawStringWithShadow(text, x, y, startColor);
    }

    private void drawRect(int left, int top, int right, int bottom, int color) {
        net.minecraft.client.gui.Gui.drawRect(left, top, right, bottom, color);
    }

    private void GL11Push() { org.lwjgl.opengl.GL11.glPushMatrix(); }
    private void GL11Pop() { org.lwjgl.opengl.GL11.glPopMatrix(); }
    private void GL11EnableBlend() { org.lwjgl.opengl.GL11.glEnable(org.lwjgl.opengl.GL11.GL_BLEND); }
    private void GL11DisableBlend() { org.lwjgl.opengl.GL11.glDisable(org.lwjgl.opengl.GL11.GL_BLEND); }
    private void GL11DisableTexture() { org.lwjgl.opengl.GL11.glDisable(org.lwjgl.opengl.GL11.GL_TEXTURE_2D); }
    private void GL11EnableTexture() { org.lwjgl.opengl.GL11.glEnable(org.lwjgl.opengl.GL11.GL_TEXTURE_2D); }
    private void GL11ShadeSmooth() { org.lwjgl.opengl.GL11.glShadeModel(org.lwjgl.opengl.GL11.GL_SMOOTH); }
    private void GL11ShadeFlat() { org.lwjgl.opengl.GL11.glShadeModel(org.lwjgl.opengl.GL11.GL_FLAT); }
    private void GL11BeginQuads() { org.lwjgl.opengl.GL11.glBegin(org.lwjgl.opengl.GL11.GL_QUADS); }
    private void GL11End() { org.lwjgl.opengl.GL11.glEnd(); }
    private void GL11Color(int color) {
        float a = (color >> 24 & 255) / 255f;
        float r = (color >> 16 & 255) / 255f;
        float g = (color >> 8 & 255) / 255f;
        float b = (color & 255) / 255f;
        org.lwjgl.opengl.GL11.glColor4f(r, g, b, a);
    }
    private void GL11Vertex2f(float x, float y) { org.lwjgl.opengl.GL11.glVertex2f(x, y); }
}
