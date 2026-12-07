
package net.wiam.transferservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.wiam.transferservice.enums.TransferStatus;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class TransferStatusUpdatedEvent {

    private UUID id;
    private TransferStatus status;
}
