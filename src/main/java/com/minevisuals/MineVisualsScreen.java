package com.minevisuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class MineVisualsScreen extends Screen {
    private int tab = 0;
    private static final String[] TABS = {"HUD", "VISUALS", "UTILITS"};

    public MineVisualsScreen() {
        super(Text.literal("MineVisuals"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int left = this.width / 2 - 150;
        int top = this.height / 2 - 105;
        int right = left + 300;
        int bottom = top + 210;

        // Dark panel with a simple red-to-purple accent.
        context.fill(left, top, right, bottom, 0xEE111018);
        context.fill(left, top, right, top + 3, 0xFFFF315B);
        context.fill(left + 150, top, right, top + 3, 0xFF9B4DFF);
        context.drawTextWithShadow(this.textRenderer, "MineVisuals", left + 14, top + 13, 0xFFFFFFFF);
        context.drawTextWithShadow(this.textRenderer, "CLIENT VISUALS", left + 14, top + 27, 0xFFB7A9C7);

        int tabX = left + 14;
        for (int i = 0; i < TABS.length; i++) {
            int x = tabX + i * 92;
            int color = i == tab ? 0xFF9B4DFF : 0xFF62596D;
            context.fill(x, top + 49, x + 84, top + 70, i == tab ? 0xFF34213F : 0xFF201C27);
            context.drawCenteredTextWithShadow(this.textRenderer, TABS[i], x + 42, top + 56, color);
        }

        String[] rows = switch (tab) {
            case 0 -> new String[]{"Watermark", "FPS counter", "Coordinates"};
            case 1 -> new String[]{"Player ESP — coming soon", "Tracers — coming soon", "Chams — coming soon"};
            default -> new String[]{"Configuration — coming soon", "Theme: Red / Purple"};
        };
        int y = top + 88;
        for (String row : rows) {
            context.fill(left + 14, y - 4, right - 14, y + 17, 0xFF211D28);
            context.drawTextWithShadow(this.textRenderer, row, left + 23, y + 2, 0xFFE9E2F0);
            y += 31;
        }
        context.drawCenteredTextWithShadow(this.textRenderer, "Click a tab  |  ESC to close", this.width / 2, bottom - 19, 0xFF9C91A7);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int left = this.width / 2 - 150;
        int top = this.height / 2 - 105;
        if (button == 0 && mouseY >= top + 49 && mouseY <= top + 70) {
            for (int i = 0; i < 3; i++) {
                int x = left + 14 + i * 92;
                if (mouseX >= x && mouseX <= x + 84) {
                    tab = i;
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() { return false; }
}
