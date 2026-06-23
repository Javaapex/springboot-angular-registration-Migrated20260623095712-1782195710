package com.wissensalt.test.sar;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: IRegistrationService.java
 * Package: com.wissensalt.test.sar
 */


import com.wissensalt.test.sar.dto.RequestRegistrationDTO;
import com.wissensalt.test.sar.exception.ServiceException;
import org.springframework.http.ResponseEntity;

/**
 * Created on 5/8/19.
 *
 * @author <a href="mailto:fauzi.knightmaster.achmad@gmail.com">Achmad Fauzi</a>
 */
public interface IRegistrationService {

    ResponseEntity register(RequestRegistrationDTO p_Request) throws ServiceException;
}
