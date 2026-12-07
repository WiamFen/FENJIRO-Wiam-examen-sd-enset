
package net.wiam.transferservice.query.queries;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class GetTransferByIdQuery {
    private UUID id;
}
