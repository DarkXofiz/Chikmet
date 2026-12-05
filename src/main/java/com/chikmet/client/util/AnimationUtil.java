package com.chikmet.client.util;

import java.util.Arrays;
import java.util.List;

public class AnimationUtil {
    private final List<String> textList;
    private String currentText;
    private int textIndex;
    private int charIndex;
    private int tickCount;
    private int pauseTicks;
    private boolean isDeleting;
    private boolean cursorBlink;
    private final int pauseDuration = 40;

    public AnimationUtil() {
        this.currentText = "";
        this.textIndex = 0;
        this.charIndex = 0;
        this.tickCount = 0;
        this.pauseTicks = 0;
        this.isDeleting = false;
        this.cursorBlink = true;

        this.textList = Arrays.asList(
            "chikmet full version - FPS Boost aktif",
            "chikmet client - robotpvp edition",
            "FPS Boost devrede - Tum optimizasyonlar aktif"
        );
    }

    public static <T> List<T> db9e48308(List<T> list) {
        return list;
    }

    public void update() {
        this.tickCount++;
        if (this.tickCount % 10 == 0) {
            this.cursorBlink = !this.cursorBlink;
        }

        if (this.pauseTicks > 0) {
            this.pauseTicks--;
            return;
        }

        if (this.textList.isEmpty()) {
            return;
        }

        String fullText = this.textList.get(this.textIndex);

        if (!this.isDeleting) {
            if (this.charIndex < fullText.length()) {
                this.charIndex++;
                this.currentText = fullText.substring(0, this.charIndex);
            } else {
                this.isDeleting = true;
                this.pauseTicks = this.pauseDuration;
            }
        } else {
            if (this.charIndex > 0) {
                this.charIndex--;
                this.currentText = fullText.substring(0, this.charIndex);
            } else {
                this.isDeleting = false;
                this.textIndex = (this.textIndex + 1) % this.textList.size();
                this.pauseTicks = 10;
            }
        }
    }

    public String getCurrentText() {
        return this.currentText + (this.cursorBlink ? "|" : "");
    }
}
