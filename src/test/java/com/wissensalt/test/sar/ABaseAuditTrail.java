package com.wissensalt.test.sar;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: ABaseAuditTrail.java
 * Package: com.wissensalt.test.sar
 */


import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.Size;
import java.util.Date;

/**
 * Created on 2/27/19.
 *
 * @author <a href="mailto:fauzi.knightmaster.achmad@gmail.com">Achmad Fauzi</a>
 */
@Getter
@Setter
@MappedSuperclass
public abstract class ABaseAuditTrail extends BaseMasterDATA<Long> {
    /**
     *
     *
     */
    private static final long serialVersionUID = -4888747591156741211L;

    @CreatedBy
    @Column(name= "created_by", length=150)
    @Size(max = 150)
    protected String createdBy;

    @CreatedDate
    @Column(name = "created_on", nullable = false, updatable = false)
    protected Date createdOn;

    @LastModifiedBy
    @Column(name = "updated_by", length = 150)
    protected String modifiedBy;

    @LastModifiedDate
    @Column(name = "updated_on")
    protected Date modifiedOn;
}