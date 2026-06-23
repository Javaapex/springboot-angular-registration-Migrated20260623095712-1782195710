package com.wissensalt.test.sar;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: ASimpleAuditTrail.java
 * Package: com.wissensalt.test.sar
 */


import com.wissensalt.test.sar.auditrail.AppAuditorAware;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;

/**
 * Created on 2/27/19.
 *
 * @author <a href="mailto:fauzi.knightmaster.achmad@gmail.com">Achmad Fauzi</a>
 */
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class ASimpleAuditTrail extends BaseMasterDATA<Long> {
    /**
     *
     *
     */
    private static final long serialVersionUID = -5338452813229316294L;

    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    @Transient
    private AppAuditorAware auditorAware;

    public ASimpleAuditTrail() {
        auditorAware = new AppAuditorAware();
    }
}
