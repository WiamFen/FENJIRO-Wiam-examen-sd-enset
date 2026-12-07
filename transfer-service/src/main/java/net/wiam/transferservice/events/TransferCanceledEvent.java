
package net.wiam.transferservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class TransferCanceledEvent {
    private UUID id;
}
