package com.wissensalt.test.sar;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: ResponseValidationDTO.java
 * Package: com.wissensalt.test.sar
 */


import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * Created on 5/8/19.
 *
 * @author <a href="mailto:fauzi.knightmaster.achmad@gmail.com">Achmad Fauzi</a>
 */
@Getter
@Setter
public class ResponseValidationDTO implements Serializable {
    /**
     *
     *
     */
    private static final long serialVersionUID = -5800369745118333312L;
    private Boolean isValid;
    private String message;
}
