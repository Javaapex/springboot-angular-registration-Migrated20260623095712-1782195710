package com.wissensalt.test.sar;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: IRequestValidator.java
 * Package: com.wissensalt.test.sar
 */


import com.wissensalt.test.sar.dto.ResponseValidationDTO;

/**
 * Created on 5/8/19.
 *
 * @author <a href="mailto:fauzi.knightmaster.achmad@gmail.com">Achmad Fauzi</a>
 * @param <REQUEST_DTO>
 */
public interface IRequestValidator<REQUEST_DTO> {

    ResponseValidationDTO validate(REQUEST_DTO p_Request);
}
