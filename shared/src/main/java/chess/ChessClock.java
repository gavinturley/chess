package chess;

import java.util.concurrent.*;
import java.util.function.Consumer;

public class ChessClock {
    private long whiteRemainingMillis;
    private long blackRemainingMillis;
    private ChessGame.TeamColor turn;
    private long turnStartedAt;
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    private ScheduledFuture<?> pendingTimeout;
    private final Consumer<ChessGame.TeamColor> onTimeout;

    public ChessClock(long startMillisPerSide, Consumer<ChessGame.TeamColor> onTimeout) {
        this.whiteRemainingMillis = startMillisPerSide;
        this.blackRemainingMillis = startMillisPerSide;
        this.onTimeout = onTimeout;
    }

    public synchronized void start(ChessGame.TeamColor firstTurn) {
        turn = firstTurn;
        turnStartedAt = System.currentTimeMillis();
        scheduleTimeoutCheck();
    }

    public synchronized void onMoveMade(ChessGame.TeamColor movedBy) {
        long elapsed = System.currentTimeMillis() - turnStartedAt;
        if (movedBy == ChessGame.TeamColor.WHITE) {
            whiteRemainingMillis -= elapsed;
        } else {
            blackRemainingMillis -= elapsed;
        }

        turn = toggleTurn(movedBy);
        turnStartedAt = System.currentTimeMillis();

        if (pendingTimeout != null) {
            pendingTimeout.cancel(false);
        }
        scheduleTimeoutCheck();
    }

    private void scheduleTimeoutCheck() {
        long remaining = currentTimeRemaining(turn);
        pendingTimeout = scheduler.schedule(() -> onTimeout.accept(turn), remaining, TimeUnit.MILLISECONDS);
    }

    public synchronized long getRemainingMillis(ChessGame.TeamColor color) {
        long base = currentTimeRemaining(color);
        if (turn == color) {
            base -= (System.currentTimeMillis() - turnStartedAt);
        }

        return Math.max(base, 0);
    }

    private ChessGame.TeamColor toggleTurn(ChessGame.TeamColor color) {
        return (color == ChessGame.TeamColor.WHITE) ? ChessGame.TeamColor.BLACK : ChessGame.TeamColor.WHITE;
    }

    private long currentTimeRemaining(ChessGame.TeamColor color) {
        return (color == ChessGame.TeamColor.WHITE) ? whiteRemainingMillis : blackRemainingMillis;
    }

}
