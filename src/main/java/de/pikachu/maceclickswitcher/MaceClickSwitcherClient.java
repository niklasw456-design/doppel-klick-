package de.pikachu.maceclickswitcher;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.client.player.ClientPreAttackCallback;

/**
 * Mace Click Switcher for Fabric 26.2.
 *
 * Click sequence:
 * - First left click: allow the normal Minecraft attack.
 * - Second left click within 350 ms: cancel that attack and select hotbar slot 3.
 * - Third left click: allow the normal attack with the item in slot 3.
 * The sequence can then be repeated.
 */
public final class MaceClickSwitcherClient implements ClientModInitializer {
    private static final long DOUBLE_CLICK_WINDOW_NANOS = 350_000_000L;

    private boolean waitingForSecondClick;
    private long firstClickAtNanos;

    @Override
    public void onInitializeClient() {
        ClientPreAttackCallback.EVENT.register((client, player, clickCount) -> {
            // Ignore held/repeated attack ticks and clicks when there is no player.
            // Deliberately do not access a screen field here: its mapped name differs
            // between Minecraft versions and is not needed for this click sequence.
            if (clickCount == 0 || player == null) {
                return false;
            }

            long now = System.nanoTime();
            if (waitingForSecondClick && now - firstClickAtNanos <= DOUBLE_CLICK_WINDOW_NANOS) {
                waitingForSecondClick = false;
                player.getInventory().setSelectedSlot(2); // Hotbar slot 3 (zero-based index 2).
                return true; // Cancel this attack so the click only switches slots.
            }

            // First click, or a new click after the double-click window expired.
            waitingForSecondClick = true;
            firstClickAtNanos = now;
            return false; // Let vanilla perform the attack.
        });
    }
}
