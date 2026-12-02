package accounts;

import com.google.inject.Inject;
import com.google.inject.name.Named;

import java.util.Objects;

public class AccountNumberGeneratorFactory {
        private final AccountCreationLogger simpleLogger;
        private final AccountCreationLogger timestampedLogger;

        @Inject
        public AccountNumberGeneratorFactory(
                @Named("simple") AccountCreationLogger simpleLogger,
                @Named("timestamped") AccountCreationLogger timestampedLogger) {
            this.simpleLogger = Objects.requireNonNull(simpleLogger, "simpleLogger must not be null");
            this.timestampedLogger = Objects.requireNonNull(timestampedLogger, "timestampedLogger must not be null");
        }

        public AccountNumberGenerator createSimpleLogger() {
            return new AccountNumberGenerator(simpleLogger);
        }

        public AccountNumberGenerator createTimestampedLogger() {
            return new AccountNumberGenerator(timestampedLogger);
        }
}
