package com.wissensalt.test.sar;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: RequestRegistrationDTO.java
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
public class RequestRegistrationDTO implements Serializable {
    /**
     *
     *
     */
    private static final long serialVersionUID = 3198880434676247053L;
    private String mobileNumber;
    private String firstName;
    private String lastName;
    private String dob;
    private Integer gender;
    private String email;
}
