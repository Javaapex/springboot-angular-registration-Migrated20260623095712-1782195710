package com.wissensalt.test.sar;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: ISingleKeyDATA.java
 * Package: com.wissensalt.test.sar
 */


import java.io.Serializable;

/**
 * Created on 2/27/19.
 *
 * @author <a href="mailto:fauzi.knightmaster.achmad@gmail.com">Achmad Fauzi</a>
 */
public interface ISingleKeyDATA<KEY extends Serializable> {

    public KEY getId();

}
