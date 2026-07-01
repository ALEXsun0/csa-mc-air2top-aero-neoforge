package cn.cauccsa.flagbridge.server;

import java.util.UUID;
import net.minecraft.core.BlockPos;

public final class CsaFlagBridgeServerMod {
    private CsaFlagBridgeServerMod() {
    }

    public static boolean isUuidBound(UUID playerUuid) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public static FlagBridgeService.CommandResult claimForUuid(UUID playerUuid, String reason) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public static FlagBridgeService.CommandResult claimForUuid(UUID playerUuid, String playerName, String reason, BlockPos pos) {
        throw new UnsupportedOperationException("compile-only stub");
    }
}
