package com.wissensalt.test.sar;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: DashboardEndPointException.java
 * Package: com.wissensalt.test.sar
 */


import com.wissensalt.test.sar.dto.ResponseData;
import com.wissensalt.test.sar.endpoint.IDashboardEndPoint;
import com.wissensalt.test.sar.exception.EndPointException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

/**
 * Created on 5/9/19.
 *
 * @author <a href="mailto:fauzi.knightmaster.achmad@gmail.com">Achmad Fauzi</a>
 */
@RestController
public class DashboardEndPointException implements IDashboardEndPoint {
    @Override
    public ResponseEntity display(Principal p_Principal) throws EndPointException {
        return ResponseEntity.ok(new ResponseData("200", p_Principal.getName()));
    }
}
