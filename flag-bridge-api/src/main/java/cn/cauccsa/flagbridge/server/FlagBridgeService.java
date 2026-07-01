package cn.cauccsa.flagbridge.server;

public final class FlagBridgeService {
    private FlagBridgeService() {
    }

    public record CommandResult(boolean ok, String message) {
        public static CommandResult success(String message) {
            return new CommandResult(true, message);
        }

        public static CommandResult failure(String message) {
            return new CommandResult(false, message);
        }
    }
}
