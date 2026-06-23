package com.wissensalt.test.sar;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: AppAuditorAware.java
 * Package: com.wissensalt.test.sar
 */


import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.Optional;

/**
 * Created on 2/27/19.
 *
 * @author <a href="mailto:fauzi.knightmaster.achmad@gmail.com">Achmad Fauzi</a>
 */
@Component
public class AppAuditorAware implements AuditorAware<String>, Serializable {
    /**
     *
     *
     */
    private static final long serialVersionUID = 3916619591736957909L;

    @Override
    public Optional<String> getCurrentAuditor() {
        String userName;
        try{
            userName = SecurityContextHolder.getContext().getAuthentication().getName();
        }catch (Exception e) { // TODO: Consider catching specific exception types
            userName = "PUBLIC_USER";
        }

        return Optional.of(userName);
    }

}
