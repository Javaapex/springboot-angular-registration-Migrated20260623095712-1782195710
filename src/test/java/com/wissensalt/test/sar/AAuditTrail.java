package com.wissensalt.test.sar;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: AAuditTrail.java
 * Package: com.wissensalt.test.sar
 */


import com.wissensalt.test.sar.model.base.ABaseAuditTrail;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class AAuditTrail extends ABaseAuditTrail {
	/**
	 *
	 * 
	 */
	private static final long serialVersionUID = -5401587542468260575L;

	@Getter(AccessLevel.NONE)
	@Setter(AccessLevel.NONE)
	@Transient
	private AppAuditorAware auditorAware;

	public AAuditTrail() {
		auditorAware = new AppAuditorAware();
	}
}
