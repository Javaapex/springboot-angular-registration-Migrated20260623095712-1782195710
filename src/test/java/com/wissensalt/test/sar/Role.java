package com.wissensalt.test.sar;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: Role.java
 * Package: com.wissensalt.test.sar
 */


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.wissensalt.test.sar.auditrail.AAuditTrail;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Where;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

/**
 * Created on 5/8/19.
 *
 * @author <a href="mailto:fauzi.knightmaster.achmad@gmail.com">Achmad Fauzi</a>
 */
@Where(clause = "status=true")
@Getter
@Setter
@Entity
@Table(name = "sec_role")
public class Role extends AAuditTrail {
    /**
     *
     *
     */
    private static final long serialVersionUID = 5906359157470193026L;

    @JsonIgnore
    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, mappedBy = "roles")
    private Set<User> users = new HashSet<>();
}
